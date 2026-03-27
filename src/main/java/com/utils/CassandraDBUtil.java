package com.utils;

import java.net.InetSocketAddress;

import com.datastax.oss.driver.api.core.CqlSession;
import com.datastax.oss.driver.api.core.cql.ResultSet;

public class CassandraDBUtil {

	private static final String CONTACT_POINT = "192.168.191.200"; // update DB host / Contact point
	private static final int PORT = 9042;
	private static final String DATA_CENTER = "datacenter1"; // update Data Center name

	private static CqlSession session;

	public static CqlSession getSession() {
		if (session == null || session.isClosed()) {
			session = CqlSession.builder().addContactPoint(new InetSocketAddress(CONTACT_POINT, PORT))
					.withLocalDatacenter(DATA_CENTER).build();
			System.out.println("Cassandra session established.");
		}
		return session;
	}

	public static ResultSet executeQuery(String query) {
		try {
			return getSession().execute(query);
		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException("Failed to execute query: " + query, e);
		}
	}

	public static void closeSession() {
		if (session != null && !session.isClosed()) {
			session.close();
			System.out.println("Cassandra session closed.");
		}
	}

}
