package itransport.tem.test;

import java.sql.SQLException;
import java.util.Collection;
import java.util.Iterator;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import itransport.tem.businessobject.HistActivatedIPCmd;
import itransport.tem.businessobject.IpTem;
import itransport.tem.dao.HistActivatedIPDAO;
import itransport.tem.dao.IpTemDAO;
import itransport.tem.exception.DAORuntimeException;
import itransport.tem.exception.ObjectNotFoundException;
import itransport.tem.ime.TEMException;
import itransport.tem.utils.TEMPpty;

public class TemIfmCompare {
	private static final Log LOG = LogFactory.getLog(TemIfmCompare.class);

	/**
	 * @param args
	 *            1st arg = path of tem.properties file; 2nd arg (search method)= byDate or byIr; 3rd arg (param value)
	 *            = the date if 2nd arg = byDate (in dd/mm/yyyy format) or the IR_ID if 2nd arg = byIr
	 * @throws SQLException
	 */
	public static void main(String[] args) {

		// Parameters:
		// either by date
		// either by IR

		try {

			// Load the properties
			TEMPpty temPpty = new TEMPpty(args[0]);
			LOG.trace("Properties loaded. " + temPpty.toString());

			String param1 = args[2];
			int irId;
			Collection ipTemList = null;

			if (args[1].equalsIgnoreCase("byDate")) {

				ipTemList = IpTemDAO.findByDate(param1);

			} else {
				ipTemList = IpTemDAO.findByIR(Integer.parseInt(param1));
			}

			// 3- For each IP found in ip_tem, get the corresponding IP from HIST_ACTIVATED_ID
			IpTem ipTem = null;
			HistActivatedIPCmd histIp = null;
			Iterator iterIpTem = ipTemList.iterator();

			while (iterIpTem.hasNext()) {
				ipTem = (IpTem) iterIpTem.next();
				histIp = HistActivatedIPDAO.findByIP(ipTem.getIRID(), ipTem.getIPID());
				// 4- compare and generate reports
				TemFileWriter.generatePlanReport(ipTem, histIp);
			}

		} catch (TEMException e) {
			LOG.error("TEMException in TemIfmCompare: " + e.getMessage(), e);
		} catch (DAORuntimeException e) {
			LOG.error("DAORuntimeException in TemIfmCompare: " + e.getMessage(), e);
		} catch (ObjectNotFoundException e) {
			LOG.error("ObjectNotFoundException in TemIfmCompare: " + e.getMessage(), e);
		}
	}

}
