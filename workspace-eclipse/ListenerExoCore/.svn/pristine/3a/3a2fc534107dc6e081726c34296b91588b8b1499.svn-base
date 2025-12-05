/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.com.tigo.core.utils;

import java.security.MessageDigest;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;

/**
 *
 * @author htc
 */
public class EncryptDecrypt {
     public EncryptDecrypt(){};
     public String getEncrypt(final String secretKey, final String texto) throws Exception {
       String base64EncryptedString=null;
       try {

                MessageDigest md = MessageDigest.getInstance("MD5");
                byte[] digestOfPassword = md.digest(secretKey.getBytes("utf-8"));
                byte[] keyBytes = Arrays.copyOf(digestOfPassword, 24);

                SecretKey key = new SecretKeySpec(keyBytes, "DESede");
                Cipher cipher = Cipher.getInstance("DESede");
                cipher.init(Cipher.ENCRYPT_MODE, key);

                byte[] plainTextBytes = texto.getBytes("utf-8");
                byte[] buf = cipher.doFinal(plainTextBytes);
                byte[] base64Bytes = org.apache.commons.codec.binary.Base64.encodeBase64(buf);
                base64EncryptedString = new String(base64Bytes);
                

        } catch (Exception ex) {
            
        }
         return base64EncryptedString;
        
    }
     
    public String getDecrypt(final String secretKey, final String texto) throws Exception {
        String base64DecryptedString = "";

        try {
                byte[] message = org.apache.commons.codec.binary.Base64.decodeBase64(texto.getBytes("utf-8"));
                MessageDigest md = MessageDigest.getInstance("MD5");
                byte[] digestOfPassword = md.digest(secretKey.getBytes("utf-8"));
                byte[] keyBytes = Arrays.copyOf(digestOfPassword, 24);
                SecretKey key = new SecretKeySpec(keyBytes, "DESede");

                Cipher decipher = Cipher.getInstance("DESede");
                decipher.init(Cipher.DECRYPT_MODE, key);

                byte[] plainText = decipher.doFinal(message);

                base64DecryptedString = new String(plainText, "UTF-8");

        } catch (Exception ex) {
        }
        return base64DecryptedString;
    }
}
