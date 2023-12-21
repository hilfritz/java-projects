package com.tim.simulator.db;

import oracle.jdbc.pool.OracleConnectionCacheImpl;

public class DBConnection {
	private static OracleConnectionCacheImpl opeCxPool = null;
	private static OracleConnectionCacheImpl histCxPool = null;

	public static OracleConnectionCacheImpl getOpeCxPool() {
		return opeCxPool;
	}

	public static OracleConnectionCacheImpl getHistCxPool() {
		return histCxPool;
	}

	public static void setOpeCxPool(final OracleConnectionCacheImpl opeCpool) {
		opeCxPool = opeCpool;
	}

	public static void setHistCxPool(final OracleConnectionCacheImpl histCpool) {
		histCxPool = histCpool;
	}

}
