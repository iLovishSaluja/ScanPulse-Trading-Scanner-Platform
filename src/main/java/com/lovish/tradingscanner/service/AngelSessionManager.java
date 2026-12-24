package com.lovish.tradingscanner.service;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import com.lovish.tradingscanner.dto.*;
import com.lovish.tradingscanner.client.AngelApiClient;
import com.lovish.tradingscanner.config.AngelProperties;
import com.lovish.tradingscanner.dto.AngeloneLoginRequest;

import javax.crypto.spec.SecretKeySpec;
import java.time.Instant;

import org.apache.commons.codec.binary.Base32;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.crypto.Mac;

@Service
public class AngelSessionManager {

	private static final Logger log = LoggerFactory.getLogger(AngelApiClient.class);
	@Autowired
	private AngelProperties angelProperties;

	@Autowired
	private RestTemplate restTemplate;

	private String jwtToken;
	private String refreshToken;
	private String feedToken;

	public void setJwtToken(String jwtToken) {
		this.jwtToken = jwtToken;
	}

	public void setRefreshToken(String refreshToken) {
		this.refreshToken = refreshToken;
	}

	public void setFeedToken(String feedToken) {
		this.feedToken = feedToken;
	}

	private static final String LOGIN_URL = "https://apiconnect.angelone.in/rest/auth/angelbroking/user/v1/loginByPassword";

	// Login Method
	public AngelSessionResponse login() {

		System.out.println(">>> login() called");
		String totp = generateTotp();

		AngeloneLoginRequest request = new AngeloneLoginRequest(angelProperties.getClientId(), angelProperties.getPin(),
				totp);

		HttpHeaders headers = new HttpHeaders();

		headers.setContentType(MediaType.APPLICATION_JSON);
		headers.set("Accept", "application/json");

		headers.set("X-PrivateKey", angelProperties.getApiKey());
		headers.set("X-SourceID", "WEB");

		headers.set("X-ClientLocalIP", "127.0.0.1");
		headers.set("X-ClientPublicIP", "127.0.0.1");
		headers.set("X-MACAddress", "00:00:00:00:00:00");

		headers.set("User-Agent", "Mozilla/5.0");

		HttpEntity<AngeloneLoginRequest> entity = new HttpEntity<>(request, headers);

		try {

			ResponseEntity<Map> response = restTemplate.postForEntity(LOGIN_URL, entity, Map.class);

			Map body = response.getBody();

			if (body != null && Boolean.TRUE.equals(body.get("status"))) {

				Map data = (Map) body.get("data");

				this.jwtToken = (String) data.get("jwtToken");
				this.refreshToken = (String) data.get("refreshToken");
				this.feedToken = (String) data.get("feedToken");

				System.out.println("========== LOGIN SUCCESS ==========");

				if (jwtToken != null) {
					System.out.println("JWT = " + jwtToken.substring(0, Math.min(20, jwtToken.length())));
				}

				if (refreshToken != null) {
					System.out.println("Refresh = " + refreshToken.substring(0, Math.min(20, refreshToken.length())));
				}

				if (feedToken != null) {
					System.out.println("Feed = " + feedToken.substring(0, Math.min(20, feedToken.length())));
				}

				log.info("===== LOGIN SUCCESS =====");
				log.info("JWT Token Length      : {}", jwtToken.length());
				log.info("Refresh Token Length : {}", refreshToken.length());
				log.info("Feed Token Length    : {}", feedToken.length());

				return new AngelSessionResponse(jwtToken, refreshToken, feedToken);

			} else {

				throw new RuntimeException("Angel Login Failed ❌ : " + body);
			}

		} catch (Exception e) {

			e.printStackTrace();

			throw e;
		}
	}

	private String generateTotp() {

		try {

			String secret = angelProperties.getTotpSecret().trim();

			Base32 base32 = new Base32();
			byte[] keyBytes = base32.decode(secret);

			long timeStep = Instant.now().getEpochSecond() / 30;

			byte[] data = new byte[8];

			long value = timeStep;

			for (int i = 7; value > 0; i--) {
				data[i] = (byte) (value & 0xFF);
				value >>= 8;
			}

			SecretKeySpec signKey = new SecretKeySpec(keyBytes, "HmacSHA1");

			Mac mac = Mac.getInstance("HmacSHA1");
			mac.init(signKey);

			byte[] hash = mac.doFinal(data);

			int offset = hash[hash.length - 1] & 0xF;

			int binary = ((hash[offset] & 0x7f) << 24) | ((hash[offset + 1] & 0xff) << 16)
					| ((hash[offset + 2] & 0xff) << 8) | (hash[offset + 3] & 0xff);

			int otp = binary % 1000000;

			return String.format("%06d", otp);

		} catch (Exception e) {
			throw new RuntimeException("TOTP generation failed", e);
		}
	}

	public String getJwtToken() {
		return jwtToken;
	}

	public String getRefreshToken() {
		return refreshToken;
	}

	public String getFeedToken() {
		return feedToken;
	}
}