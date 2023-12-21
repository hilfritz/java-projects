package itransport.sms.staging.client.security;

import java.security.Key;
import itransport.sms.staging.common.security.AsymmetricCryptography;

public class ClientKey {
	private static final String SECRET = "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAhwDjhWQVRaNXbI+XxTHlz9HHjubthnmIaA+j8cZA5BF9kNCuidq2RC6smvFoS91+zweDG0qAf1yeyIVlABtK2NRiy27ZYYzReo50jhB9Uu6x8azrCnewFwene8KvKaf6g77H09z3LWz1/wOi4Ahi2VwkAmk/sYHM2Hs4OwOFcxrWCoqdW9N5mhB6mC3IaN9YPc8LpyiNagj77rH9PqN6udQj0VkG5CI10rDEpzwokn2zM3Wf5HVQOVHE5fvdFRWtPwN0jo6BTceOYiuQnN8Hx0eXUeN9QL8F82zjej5rbwJuL7P7LxnO6xyMmdaSjjgZhDigH0BiLYKv9HooPn7yZwIDAQAB";

	private static final AsymmetricCryptography ac = new AsymmetricCryptography();

	public static Key getClientKey() {
		try {
			return ac.getClientKey(SECRET);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}
}
