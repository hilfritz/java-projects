package itransport.oim.oie.snmp;

import java.io.IOException;

import org.snmp4j.mp.SnmpConstants;

public class SNMPHelper_UPS extends SNMPHelper {
	private static final int CONST_RETRY_TIMES = 2;
	private static final long CONST_TIMEOUT = 1500;

	public SNMPHelper_UPS() throws IOException {
		super(CONST_RETRY_TIMES, CONST_TIMEOUT, SnmpConstants.version1);
	}
}
