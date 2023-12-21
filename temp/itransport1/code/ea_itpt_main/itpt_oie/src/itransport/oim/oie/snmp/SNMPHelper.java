package itransport.oim.oie.snmp;

import java.io.IOException;

import org.apache.log4j.Logger;
import org.snmp4j.CommunityTarget;
import org.snmp4j.PDU;
import org.snmp4j.Snmp;
import org.snmp4j.event.ResponseEvent;
import org.snmp4j.smi.GenericAddress;
import org.snmp4j.smi.OID;
import org.snmp4j.smi.OctetString;
import org.snmp4j.smi.VariableBinding;
import org.snmp4j.transport.DefaultUdpTransportMapping;

public abstract class SNMPHelper {
	private Logger log = Logger.getLogger(this.getClass());
	protected Snmp snmp;
	protected CommunityTarget target;

	protected SNMPHelper(int retryTime, long timeout, int SNMPVersion) throws IOException {
		DefaultUdpTransportMapping tempUdp = new DefaultUdpTransportMapping();
		snmp = new Snmp(tempUdp);
		tempUdp.listen();

		target = new CommunityTarget();
		target.setVersion(SNMPVersion);
		target.setRetries(retryTime);
		target.setTimeout(timeout);
	}

	public String get(String targetIP, String OID, String Community) throws IOException {
		log.info("SNMP : IP = [" + targetIP + "]; OID=[" + OID + "]; Community=[" + Community + "]");

		target.setCommunity(new OctetString(Community)); // default:
		target.setAddress(GenericAddress.parse(targetIP));

		PDU request = new PDU();
		VariableBinding[] vb = { new VariableBinding(new OID(OID)) };
		request.addAll(vb);
		request.setType(PDU.GET);

		ResponseEvent response = snmp.send(request, target);

		if (response == null) {
			throw new IOException("SNMP failure to respond - please check if SNMP services are working properly");
		}

		PDU responseDetail = response.getResponse();
		log.info("SNMP : ResponseType = " + responseDetail.getType());
		VariableBinding[] vb2 = response.getResponse().toArray();
		String status = vb2[0].getVariable().toString();
		log.info("SNMP : Result = " + status);
		return status;
	}

	public void close() throws IOException {
		this.snmp.close();
	}
}
