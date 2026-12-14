package org.claystone28.TonetagEncryptandDecrypt.dto;

import jakarta.validation.constraints.NotBlank;

public class EncryptRequest {

    @NotBlank(message = "password is required")
    private String password;

    @NotBlank(message = "message is required")
    private String message;

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
}