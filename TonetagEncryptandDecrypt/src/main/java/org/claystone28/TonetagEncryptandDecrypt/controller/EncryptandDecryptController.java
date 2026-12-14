package org.claystone28.TonetagEncryptandDecrypt.controller;

import jakarta.validation.Valid;
import org.claystone28.TonetagEncryptandDecrypt.dto.*;
import org.claystone28.TonetagEncryptandDecrypt.service.AESCrypt;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.crypto.spec.SecretKeySpec;
import java.lang.reflect.Method;
import java.security.GeneralSecurityException;
import java.util.Base64;
import java.util.HexFormat;

@RestController
@RequestMapping("/api/v1/crypto")
public class EncryptandDecryptController {

    /**
     * Wraps: public static String encrypt(final String password, String message)
     */
    @PostMapping(
            value = "/encrypt",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public ResponseEntity<EncryptResponse> encrypt(@Valid @RequestBody EncryptRequest request) {
        try {
            String cipherText = AESCrypt.encrypt(request.getPassword(), request.getMessage());
            return ResponseEntity.ok(new EncryptResponse(true, cipherText, null));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new EncryptResponse(false, null, "Encryption failed: " + e.getMessage()));
        }
    }

    /**
     * Wraps: public static String decrypt(final String password, String base64EncodedCipherText)
     */
    @PostMapping(
            value = "/decrypt",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public ResponseEntity<DecryptResponse> decrypt(@Valid @RequestBody DecryptRequest request) {
        try {
            String plainText = AESCrypt.decrypt(request.getPassword(), request.getCipherText());
            return ResponseEntity.ok(new DecryptResponse(true, plainText, null));
        } catch (GeneralSecurityException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new DecryptResponse(false, null, "Decryption failed: " + e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new DecryptResponse(false, null, "Unexpected error: " + e.getMessage()));
        }
    }

    /**
     * Wraps: private static SecretKeySpec generateKey(final String password)
     */
    @PostMapping(
            value = "/generate-key",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public ResponseEntity<KeyGenerationResponse> generateKey(@Valid @RequestBody KeyGenerationRequest request) {
        try {
            SecretKeySpec secretKeySpec = invokeGenerateKey(request.getPassword());

            byte[] encodedBytes = secretKeySpec.getEncoded();
            String base64Key = Base64.getEncoder().encodeToString(encodedBytes);
            String hexKey = HexFormat.of().formatHex(encodedBytes);
            int keyLengthBits = encodedBytes.length * 8;

            return ResponseEntity.ok(new KeyGenerationResponse(
                    true,
                    secretKeySpec.getAlgorithm(),
                    secretKeySpec.getFormat(),
                    keyLengthBits,
                    base64Key,
                    hexKey,
                    null
            ));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new KeyGenerationResponse(
                            false, null, null, 0, null, null,
                            "Key generation failed: " + e.getMessage()
                    ));
        }
    }

    /**
     * Invokes AESCrypt.generateKey even while declared private.
     * Replace with `return AESCrypt.generateKey(password);` if you make generateKey public.
     */
    private SecretKeySpec invokeGenerateKey(String password) throws Exception {
        Method method = AESCrypt.class.getDeclaredMethod("generateKey", String.class);
        method.setAccessible(true);
        return (SecretKeySpec) method.invoke(null, password);
    }
}