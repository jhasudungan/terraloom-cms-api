package com.jeremiahsihombing.terraloom.terraloomcmsapi.service.implementation;

import com.jeremiahsihombing.terraloom.terraloomcmsapi.entity.Account;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.dto.AccountDTO;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.dto.MetadataDTO;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.request.GetAccountListRequest;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.request.UpdateAccountRequest;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.response.GetAccountDetailResponseData;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.response.GetAccountListResponseData;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.repository.AccountRepository;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.repository.specification.AccountSpecification;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.service.AccountService;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.service.AuthenticationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
public class AccountServiceImplementation implements AccountService {

    @Autowired
    private AccountRepository accountRepository;

    @Autowired
    private AccountSpecification accountSpecification;

    @Autowired
    private AuthenticationService authenticationService;

    @Override
    public GetAccountListResponseData getAccountList(GetAccountListRequest request) {

        Specification<Account> spec = accountSpecification.filter(request);
        GetAccountListResponseData responseData = new GetAccountListResponseData();

        if (request.getIsPaginate()) {

            int realPage = request.getPage()-1;

            if (realPage < 0) {
                realPage = 0;
            }

            Pageable pageable = PageRequest
                    .of(
                            realPage,
                            request.getPerPage()
                    );

            Page<Account> accounts = accountRepository.findAll(spec, pageable);

            List<AccountDTO> accountsDTO = accounts
                    .stream()
                    .map(AccountDTO::new)
                    .toList();

            MetadataDTO metadataDTO = new MetadataDTO();
            metadataDTO.setPage(accounts.getNumber()+1);
            metadataDTO.setPerPage(request.getPerPage());
            metadataDTO.setTotalData(accounts.getTotalElements());
            metadataDTO.setTotalPage(accounts.getTotalPages());

            responseData.setAccounts(accountsDTO);
            responseData.setMetadata(metadataDTO);

        } else {

            List<Account> accounts = accountRepository.findAll(spec);

            List<AccountDTO> accountsDTO = accounts
                    .stream()
                    .map(AccountDTO::new)
                    .toList();

            MetadataDTO metadataDTO = new MetadataDTO();
            metadataDTO.setPage(1);
            metadataDTO.setPerPage(accounts.size());
            metadataDTO.setTotalData(accounts.size());
            metadataDTO.setTotalPage(1);

            responseData.setAccounts(accountsDTO);
            responseData.setMetadata(metadataDTO);
        }

        return responseData;

    }

    @Override
    public GetAccountDetailResponseData getAccountDetail(Long id) {

        Account account = accountRepository
                .findById(id)
                .orElseThrow();

        AccountDTO accountDTO = new AccountDTO(account);

        GetAccountDetailResponseData responseData = new GetAccountDetailResponseData();
        responseData.setAccount(accountDTO);

        return responseData;

    }

    @Override
    public GetAccountDetailResponseData updateAccount(UpdateAccountRequest request, Long id) {

        Account account = accountRepository
                .findById(id)
                .orElseThrow();

        String currentUser = authenticationService
                .getLoggedInUsername();

        account.setIsActive(request.getIsActive());
        account.setUpdatedAt(Instant.now());
        account.setUpdatedBy(currentUser);

        account = accountRepository.save(account);

        AccountDTO accountDTO = new AccountDTO(account);

        GetAccountDetailResponseData responseData = new GetAccountDetailResponseData();
        responseData.setAccount(accountDTO);

        return responseData;

    }
}
