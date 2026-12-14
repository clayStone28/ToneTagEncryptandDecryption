package org.claystone28.TonetagEncryptandDecrypt.dto;

public class EncryptResponse {

    private boolean success;
    private String cipherText;
    private String error;

    public EncryptResponse(boolean success, String cipherText, String error) {
        this.success = success;
        this.cipherText = cipherText;
        this.error = error;
    }

    public boolean isSuccess() { return success; }
    public String getCipherText() { return cipherText; }
    public String getError() { return error; }
}