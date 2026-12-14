package org.claystone28.TonetagEncryptandDecrypt.dto;

public class DecryptResponse {

    private boolean success;
    private String plainText;
    private String error;

    public DecryptResponse(boolean success, String plainText, String error) {
        this.success = success;
        this.plainText = plainText;
        this.error = error;
    }

    public boolean isSuccess() { return success; }
    public String getPlainText() { return plainText; }
    public String getError() { return error; }
}