package com.fiducia.encryptionAndEncoding;

import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;

import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;


public class AESEncryptionTest {
	@Test
	public void aesEncryptionTest() throws Throwable {
		 String privateKey = "AcO3tEam@j!tu_#1";
		// String data = "vaishali";
		String data = "{\"name\" : \"vaishali\" , \"id\" : \"tp-02\" }";
		 
		 
		 EncryptAndDecryptUtility ed= new EncryptAndDecryptUtility();
		 System.out.println(ed.encrypt(data, privateKey));
		 
		 //System.out.println(ed.decrypt("TgMHPe+unWcd7jzwQ8TjSA==", privateKey));
		System.out.println(ed.decrypt("snVrJb9evbreYvKw8s9DGCWKqFgMKfV8OHvRhCKH1TCit+gd92X1MD2NokpEgWky", privateKey));
				 
	}
}
