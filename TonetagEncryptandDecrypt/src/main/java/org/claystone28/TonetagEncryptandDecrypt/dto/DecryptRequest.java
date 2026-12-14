package org.claystone28.TonetagEncryptandDecrypt.dto;

import jakarta.validation.constraints.NotBlank;

public class DecryptRequest {
    @NotBlank(message = "password is required")
private String password;

    @NotBlank(message = "cipherText is required")
    private String cipherText;

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getCipherText() { return cipherText; }
    public void setCipherText(String cipherText) { this.cipherText = cipherText; }
}