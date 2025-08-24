package com.hospitalAppointment.globalException;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import com.hospitalAppointment.response.SuccessResponse;


@RestControllerAdvice
public class GlobalException {

	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<SuccessResponse> handleValidationErrors(MethodArgumentNotValidException ex) {
		List<String> errors = ex.getBindingResult().getFieldErrors().stream().map(FieldError::getDefaultMessage)
				.collect(Collectors.toList());

		Map<String, List<String>> errorsMap = getErrorsMap(errors);

		SuccessResponse response = new SuccessResponse();

		response.setMessage("Bad Request");
		response.setStatus(false);
		response.setResponse(errorsMap);

		return new ResponseEntity<>(response, new HttpHeaders(), HttpStatus.BAD_REQUEST);
	}

	private Map<String, List<String>> getErrorsMap(List<String> errors) {
		Map<String, List<String>> errorResponse = new HashMap<>();
		errorResponse.put("errors", errors);
		return errorResponse;
	}

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<SuccessResponse> handleTypeMismatch(MethodArgumentTypeMismatchException ex) {
        String error = String.format("Failed to convert value '%s' to required type '%s'.",
                ex.getValue(), ex.getRequiredType().getSimpleName());

        SuccessResponse response = new SuccessResponse();

        response.setMessage("Bad Request");
        response.setStatus(false);
        response.setResponse(Map.of("error", error));

        return new ResponseEntity<>(response, new HttpHeaders(), HttpStatus.BAD_REQUEST);
    }


}