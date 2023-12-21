package ste.sgt.app.equipment;

import java.rmi.RemoteException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

import psdi.app.equipment.Equipment;
import psdi.app.equipment.EquipmentRemote;
import psdi.mbo.HierarchicalMboRemote;
import psdi.mbo.LinkedMboRemote;
import psdi.mbo.MboRemote;
import psdi.mbo.MboSet;
import psdi.security.UserInfo;
import psdi.server.MXServer;
import psdi.util.MXAccessException;
import psdi.util.MXException;

public class STEEquipment extends Equipment implements EquipmentRemote, HierarchicalMboRemote, LinkedMboRemote {

	public STEEquipment(MboSet mboset) throws MXException, RemoteException {
		super(mboset);
	}

	public void appValidate() throws MXException, RemoteException {

		if (isNull("eqcode")) {
			throw new MXAccessException("ste_custom", "requiredeqcode");
		}

		if (isNull("EQPT_TYP")) {
			throw new MXAccessException("ste_custom", "requiredeqtype");
		}

		// if(isNull("FELCODE"))
		// {
		// throw new MXAccessException("ste_custom", "requiredeqfelscode");
		// }

		if (isNull("LOCATION")) {
			throw new MXAccessException("ste_custom", "requiredlocation");
		}
		else {
			super.appValidate();
		}

	}

	public void add() throws MXException, RemoteException {
		super.add();
	}

	public void save() throws MXException, RemoteException {
		super.save();

		MXServer mxServer = MXServer.getMXServer();

		try {
			UserInfo ui = mxServer.getSystemUserInfo();
			Connection conn = mxServer.getDBManager().getConnection(ui.getConnectionKey());
			int i = 1;
			ResultSet rset = null;
			String thequery = "select (count(eqnum)) as cnt from equipment where location='" + getString("location")
			        + "' and siteid='" + getString("siteid") + "' group by location";

			PreparedStatement sqlQuery = conn.prepareStatement(thequery);
			rset = sqlQuery.executeQuery();
			if (rset.next()) {
				i = rset.getInt("cnt");
			}
			String result = Integer.toString(i);
			System.out.println("loc_eq = " + result);
			Statement statement1 = conn.createStatement();
			statement1.executeUpdate("UPDATE locations SET loc_eq=" + result + " where location='"
			        + getString("location") + "' and siteid='" + getString("siteid") + "'");
			statement1.close();

			rset.close();
			rset = null;
			conn.commit();
			conn.close();
		}
		catch (Exception e) {
			e.printStackTrace();
			System.out.println(e.toString());
		}
	}

	public MboRemote duplicate() throws MXException, RemoteException {
		MboRemote mboremote = super.duplicate();

		mboremote.setValue("location", getString("location"));
		mboremote.setValue("serialnum", getString("serialnum"));
		mboremote.setValue("INSTALLDATE", getDate("INSTALLDATE"));

		return mboremote;
	}

}