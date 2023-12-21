package unit;

import java.rmi.RemoteException;

import psdi.app.workorder.WOSetRemote;
import psdi.util.MXException;
import psdi.util.MXSession;

public class Test {

	/**
	 * TODO : Que fait la methode ?.
	 * 
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// System.out.println(replaceSpecialChars("test " + (char) 0x1D));

		MXSession mxsession = MXSession.getSession();
		try {
			mxsession.setHost("10.180.8.70");
			mxsession.setUserName("TL_ATSC");
			mxsession.setPassword("password4");
			// mxsession.setUserName("usr_int");
			// mxsession.setPassword("maxintfusr");
			mxsession.setSite("TLS");

			mxsession.connect();
			// (WONUM='TL/11/10021167') AND (ASS_CONTRACTOR LIKE 'ATSC' AND WFACTIVE = 'Y') AND (siteid = 'TLS')
			WOSetRemote wosetremote = (WOSetRemote) mxsession.getMboSet("WORKORDER");
			final StringBuffer sqlWhere = new StringBuffer("WONUM='TL/11/10021167' ");
			// sqlWhere.append("AND WORKTYPE='PM' ");
			wosetremote.setWhere(sqlWhere.toString());
			System.out.println(wosetremote.getCompleteWhere());

			if (wosetremote.count() <= 0) {
				System.out.println("zero");
			}
		} catch (RemoteException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (MXException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		// final TransformerFactory transformerFactory = TransformerFactory.newInstance();
		//
		// final StringWriter outWriter = new StringWriter();
		// final StreamResult result = new StreamResult(outWriter);
		//
		// try {
		// final Transformer trasform = transformerFactory.newTransformer(new StreamSource(
		// "C:/workspace2/umh_motion/config/workorder.xsl"));
		// trasform.transform(new StreamSource("C:/workspace2/umh_motion/test.xml"), result);
		// } catch (TransformerException e) {
		// // TODO Auto-generated catch block
		// e.printStackTrace();
		// }
		// StringBuffer sb = outWriter.getBuffer();
		// System.out.println("transform=" + sb);

	}

	private static String replaceSpecialChars(String s) {
		// Control characters
		s = s.replace((char) 0x1, ' ');
		s = s.replace((char) 0x2, ' ');
		s = s.replace((char) 0x3, ' ');
		s = s.replace((char) 0x4, ' ');
		s = s.replace((char) 0x5, ' ');
		s = s.replace((char) 0x6, ' ');
		s = s.replace((char) 0x7, ' ');
		s = s.replace((char) 0x8, ' ');
		s = s.replace((char) 0x9, ' ');
		s = s.replace((char) 0xa, ' ');
		s = s.replace((char) 0xb, ' ');
		s = s.replace((char) 0xc, ' ');
		s = s.replace((char) 0xd, ' ');
		s = s.replace((char) 0xe, ' ');
		s = s.replace((char) 0xf, ' ');
		s = s.replace((char) 0x10, ' ');
		s = s.replace((char) 0x11, ' ');
		s = s.replace((char) 0x12, ' ');
		s = s.replace((char) 0x13, ' ');
		s = s.replace((char) 0x14, ' ');
		s = s.replace((char) 0x15, ' ');
		s = s.replace((char) 0x16, ' ');
		s = s.replace((char) 0x17, ' ');
		s = s.replace((char) 0x18, ' ');
		s = s.replace((char) 0x19, ' ');
		s = s.replace((char) 0x1a, ' ');
		s = s.replace((char) 0x1b, ' ');
		s = s.replace((char) 0x1c, ' ');
		s = s.replace((char) 0x1d, ' ');
		s = s.replace((char) 0x1e, ' ');
		s = s.replace((char) 0x1f, ' ');

		return s;
	}
}
