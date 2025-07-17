package br.com.demarco.infra.rest.exception;

import java.util.List;

public class ErrorResponse {
    private String status;
    private int code;
    private List<String> errors;

    public ErrorResponse() {
    }

    public ErrorResponse(String status, int code, List<String> errors) {
        this.status = status;
        this.code = code;
        this.errors = errors;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public List<String> getErrors() {
        return errors;
    }

    public void setErrors(List<String> errors) {
        this.errors = errors;
    }
}