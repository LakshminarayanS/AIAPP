package com.utils;

import java.net.URI;
import java.net.URL;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;

public class URLUtils {

	public static String getQueryParamValue(String urlString, String paramName) {
		try {
			URL url = URI.create(urlString).toURL();
			String query = url.getQuery();
			if (query == null) {
				return null;
			}

			String[] pairs = query.split("&");
			for (String pair : pairs) {
				String[] parts = pair.split("=");
				if (parts.length > 0 && parts[0].equalsIgnoreCase(paramName)) {
					return parts.length == 2 ? URLDecoder.decode(parts[1], StandardCharsets.UTF_8) : "";
				}
			}
		} catch (Exception e) {
			System.out.println("Failed to parse URL: " + e.getMessage());
		}
		return null;
	}
}
