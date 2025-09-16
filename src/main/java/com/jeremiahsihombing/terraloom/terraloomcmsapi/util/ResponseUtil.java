package com.jeremiahsihombing.terraloom.terraloomcmsapi.util;

import com.jeremiahsihombing.terraloom.terraloomcmsapi.constant.ResponseConstant;
import com.jeremiahsihombing.terraloom.terraloomcmsapi.model.request.GeneralResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

@Component
public class ResponseUtil {

    public <T> ResponseEntity<GeneralResponse<T>> sendSuccessResponse(T data, int httpCode) {

        GeneralResponse<T> response = new GeneralResponse<>();
        response.setResponseCode(ResponseConstant.SUCCESS_RESPONSE_CODE);
        response.setResponseMessage(ResponseConstant.SUCCESS_RESPONSE_MESSAGE);
        response.setData(data);

        return ResponseEntity
                .status(httpCode)
                .body(response);

    }

    public ResponseEntity<GeneralResponse<String>> sendErrorResponse(String caseCode, String message, int httpCode) {

        GeneralResponse<String> response = new GeneralResponse<>();
        response.setResponseCode(caseCode);
        response.setResponseMessage(message);
        response.setData("");

        return ResponseEntity
                .status(httpCode)
                .body(response);

    }
}
