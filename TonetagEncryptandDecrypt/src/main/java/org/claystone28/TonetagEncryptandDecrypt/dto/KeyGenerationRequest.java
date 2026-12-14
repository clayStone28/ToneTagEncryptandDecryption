package org.claystone28.TonetagEncryptandDecrypt.dto;

import jakarta.validation.constraints.NotBlank;

public class KeyGenerationRequest {

    @NotBlank(message = "password is required")
    private String password;

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}