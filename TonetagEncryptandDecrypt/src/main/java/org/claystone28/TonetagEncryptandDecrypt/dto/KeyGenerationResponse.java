package org.claystone28.TonetagEncryptandDecrypt.dto;

public class KeyGenerationResponse {

    private boolean success;
    private String algorithm;
    private String format;
    private int keyLengthBits;
    private String base64Key;
    private String hexKey;
    private String error;

    public KeyGenerationResponse(
            boolean success,
            String algorithm,
            String format,
            int keyLengthBits,
            String base64Key,
            String hexKey,
            String error) {
        this.success = success;
        this.algorithm = algorithm;
        this.format = format;
        this.keyLengthBits = keyLengthBits;
        this.base64Key = base64Key;
        this.hexKey = hexKey;
        this.error = error;
    }

    public boolean isSuccess() { return success; }
    public String getAlgorithm() { return algorithm; }
    public String getFormat() { return format; }
    public int getKeyLengthBits() { return keyLengthBits; }
    public String getBase64Key() { return base64Key; }
    public String getHexKey() { return hexKey; }
    public String getError() { return error; }
}