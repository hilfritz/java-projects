package itransport.tim;

import java.io.BufferedReader;
import java.io.FileReader;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.StringTokenizer;

/**
 * <p>
 * Title: TI-Hub Application
 * </p>
 * <p>
 * Description: This class is used to generate EMAS_LINK_MAPPING table. It will based on the EMAS_LINK_MAPPING.txt. This
 * class will be only run when there is a new expreessway added.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET Technologies Pte Ltd
 * </p>
 * 
 * @author: Wang Dong Yun
 * @version 1.0
 */

public class EmasLinkMapping {
	
	private String _Service_ID = null;
	private String _user_Name = null;
	private String _pass_Word = null;
	private Connection _conn = null;
	private ArrayList _linkList = new ArrayList();
	private ArrayList _kmList = new ArrayList();
	private int _uplink = 0;
	private int _dnlink = 0;
	private int _startMark = 0;
	private int _endMark = 0;
	private float _startPoint = 0.0f;
	private float _endPoint = 0.0f;
	private int _dir = 1;
	private String _eway_name = null;
	
	private String EWAY_KM_LINK_MAPPING_TABLENAME = "dbo.EWAY_KM_LINK_MAPPING_ECP";
	private String EMAS_EQUIP_MAPPING_TABLENAME = "dbo.EMAS_EQUIP_MAPPING_ECP";
	private String EMAS_LINK_MAPPING_TABLENAME = "dbo.EMAS_LINK_MAPPING_ECP";

	public EmasLinkMapping() {
	}

	private void getConnection() {
		PreparedStatement ps = null;
		try {
			DriverManager.registerDriver(new oracle.jdbc.OracleDriver());
			// conn_ = DriverManager.getConnection("jdbc:oracle:oci:@tt0103","dbo","dbo");
			this._conn = DriverManager.getConnection("jdbc:oracle:thin:@//10.180.8.54:1521/ITRDEV", "dbo", "dbo");
			//this._conn = DriverManager.getConnection("jdbc:oracle:oci:@" + args[0], args[1], args[2]);
			//ps = this._conn.prepareStatement("truncate table dbo.EMAS_LINK_MAPPING");
			//ps.executeUpdate();
			//ps = this._conn.prepareStatement("truncate table dbo.EWAY_KM_LINK_MAPPING");
			//ps.executeUpdate();
			//this._conn.commit();
		} catch (final Exception e) {
			try {
				e.printStackTrace();
				System.out.println(e);
				this._conn.rollback();
				ps.close();
				this._conn.close();
				System.exit(0);
			} catch (final Exception ss) {
			}
		} finally {
			ps = null;
		}
	}

	private void closeConnection() {
		try {
			this._conn.close();
		} catch (final Exception e) {
			e.printStackTrace();
			System.out.println(e);
			System.exit(0);
		} finally {
			this._Service_ID = null;
			this._user_Name = null;
			this._pass_Word = null;
			this._conn = null;
			this._linkList = null;
			this._kmList = null;
		}
	}

	public static void main(final String[] args) {
		if (args.length != 2) {
			System.out
					.println("Please provide with EMAS_LINK_MAPPING.txt and mode!");
			System.exit(0);
		} else {
			final EmasLinkMapping em = new EmasLinkMapping();
			
			System.out.println("Connect to Database...");
			em.getConnection();
			
			if("0".equals(args[1])) {
				System.out.println("Processing Main Road...");
				em.doMainRoad(args[0]);
			}
			
			if("1".equals(args[1])) {
				System.out.println("Processing Entrance/Exit...");
				em.doEntExit();
			}
			
			if("2".equals(args[1])) {
				System.out.println("Processing KM-LINK Maping...");
				em.doMapping(args[0]);
			}
			
			System.out.println("Disconnect from database...");
			em.closeConnection();
		}
	}

	private void doMainRoad(final String filename) {
		String input = null;
		BufferedReader br = null;
		try {
			br = new BufferedReader(new FileReader(filename));
			while ((input = br.readLine()) != null) {
				if (input.startsWith("#") && (input.trim().length() == 7)) {// start one direction of expresswa
					if (input.indexOf("1") != -1) {
						this._dir = 1;
					} else {
						this._dir = 2;
					}
					this._linkList = new ArrayList();
					this._kmList = new ArrayList();
					this._uplink = 0;
					this._dnlink = 0;
					this._startMark = 0;
					this._endMark = 0;
					this._startPoint = 0.0f;
					this._endPoint = 0.0f;
					processInput(br);
				}
			}
			br.close();
		} catch (final Exception e) {
			e.printStackTrace();
			System.out.println(e);
		} finally {
			input = null;
			br = null;
		}
	}

	private void processInput(final BufferedReader br) {
		String input = null;
		StringTokenizer st = null;
		float point = 0.0f;

		try {
			while ((input = br.readLine()) != null) {
				if (input.trim().equals("#")) {
					break;
				} else {
					st = new StringTokenizer(input, ",");
					if (st.countTokens() == 3) {
						this._linkList.add(new Integer(st.nextToken()));
						point = Float.parseFloat(st.nextToken());
						this._kmList.add(new Float(point));
						if (this._uplink == 0) {
							this._uplink = Integer.parseInt(st.nextToken());
							this._startPoint = point;
						} else {
							this._dnlink = Integer.parseInt(st.nextToken());
							this._endPoint = point;
							this._endMark = getMidPoint();
							writeToDB();
							this._uplink = this._dnlink;
							this._startMark = this._endMark;
							this._startPoint = this._endPoint;
						}
					} else {
						this._linkList.add(new Integer(st.nextToken()));
						this._kmList.add(new Float(st.nextToken()));
					}
				}
			}
			this._endMark = this._kmList.size();
			writeToDB();
		} catch (final Exception e) {
			e.printStackTrace();
			System.out.println(e);
		} finally {
			input = null;
			st = null;
		}
	}

	private int getMidPoint() {
		float x = 0.0f;
		int i = 0;
		final float p = (this._startPoint + this._endPoint) / 2.0f;
		for (i = this._startMark; i < this._kmList.size(); i++) {
			x = ((Float) this._kmList.get(i)).floatValue();
			if (this._dir == 1) {
				if (x > p) {
					break;
				}
			} else {
				if (x < p) {
					break;
				}
			}
		}
		return i;
	}

	private void writeToDB() {
		String insertQ = "insert into " + EMAS_LINK_MAPPING_TABLENAME + " (EQUIP_LINK_ID,EMAS_LINK) values (";
		PreparedStatement ps = null;

		try {
			insertQ += this._uplink + ",LINK_TBL(";
			for (int i = this._startMark; i < this._endMark; i++) {
				insertQ += ((Integer) this._linkList.get(i)).intValue() + ",";
			}
			insertQ = insertQ.substring(0, insertQ.length() - 1);
			insertQ += "))";
			ps = this._conn.prepareStatement(insertQ);
			System.out.println(insertQ);
			ps.executeUpdate();
			this._conn.commit();
			ps.close();
		} catch (final SQLException se) {
			se.printStackTrace();
			System.out.println(se);
			try {
				this._conn.rollback();
				ps.close();
				this._conn.close();
				System.exit(0);
			} catch (final Exception ss) {
				ss.printStackTrace();
				System.out.println(ss);
			}
		} finally {
			insertQ = null;
			ps = null;
		}
	}

	private void doEntExit() {
		String qi = "insert into " + EMAS_LINK_MAPPING_TABLENAME + " (EQUIP_LINK_ID,EMAS_LINK) values (";
		String q = "select distinct LINK_ID from " + EMAS_EQUIP_MAPPING_TABLENAME + " where LINK_ID not in (select EQUIP_LINK_ID from " + EMAS_LINK_MAPPING_TABLENAME + " )";
		//String q1 = "select distinct LINK_ID from dbo.KPE_EQUIP_MAPPING where LINK_ID not in (select EQUIP_LINK_ID from dbo.EMAS_LINK_MAPPING)";
		//String q2 = "select distinct LINK_ID from dbo.WSV_EQUIP_MAPPING where LINK_ID not in (select EQUIP_LINK_ID from dbo.EMAS_LINK_MAPPING)";
		//String q3 = "select distinct LINK_ID from dbo.MCE_EQUIP_MAPPING where LINK_ID not in (select EQUIP_LINK_ID from dbo.EMAS_LINK_MAPPING_MCE)";
		PreparedStatement ps = null;
		PreparedStatement ps1 = null;
		ResultSet rs = null;
		int mID = 0;
		String str = null;

		try {
//			ps = this._conn.prepareStatement(q);
//			rs = ps.executeQuery();
//			while (rs.next()) {
//				mID = rs.getInt(1);
//				str = qi + mID + ",dbo.LINK_TBL(" + mID + "))";
//				ps1 = this._conn.prepareStatement(str);
//				ps1.executeUpdate();
//				ps1.close();
//			}
//			
//			ps = this._conn.prepareStatement(q1);
//			rs = ps.executeQuery();
//			while (rs.next()) {
//				mID = rs.getInt(1);
//				str = qi + mID + ",dbo.LINK_TBL(" + mID + "))";
//				ps1 = this._conn.prepareStatement(str);
//				ps1.executeUpdate();
//				ps1.close();
//			}
//			
//			ps = this._conn.prepareStatement(q2);
//			rs = ps.executeQuery();
//			while (rs.next()) {
//				mID = rs.getInt(1);
//				str = qi + mID + ",dbo.LINK_TBL(" + mID + "))";
//				ps1 = this._conn.prepareStatement(str);
//				ps1.executeUpdate();
//				ps1.close();
//			}
			
			ps = this._conn.prepareStatement(q);
			rs = ps.executeQuery();
			while (rs.next()) {
				mID = rs.getInt(1);
				str = qi + mID + ",dbo.LINK_TBL(" + mID + "))";
				System.out.println(str);
				ps1 = this._conn.prepareStatement(str);
				ps1.executeUpdate();
				ps1.close();
			}
			
			this._conn.commit();
			rs.close();
			ps1.close();
			ps.close();
		} catch (final SQLException se) {
			se.printStackTrace();
			System.out.println(se);

			try {
				this._conn.rollback();
				rs.close();
				ps1.close();
				ps.close();
				this._conn.close();
				System.exit(0);
			} catch (final Exception ss) {
				ss.printStackTrace();
				System.out.println(ss);
			}
		} finally {
			qi = null;
			//q = null;
			ps = null;
			ps1 = null;
			rs = null;
			str = null;
		}
	}

	private void doMapping(final String filename) {
		String input = null;
		BufferedReader br = null;
		try {
			br = new BufferedReader(new FileReader(filename));
			while ((input = br.readLine()) != null) {
				if (input.startsWith("#") && (input.trim().length() == 7)) {// start one direction of expresswa
					this._eway_name = input.substring(1, 4);
					if (input.indexOf("1") != -1) {
						this._dir = 1;
					} else {
						this._dir = 2;
					}
					writeKMMapping(br);
				}
			}
			br.close();
		} catch (final Exception e) {
			e.printStackTrace();
			System.out.println(e);
		} finally {
			input = null;
			br = null;
		}
	}

	private void writeKMMapping(final BufferedReader br) {
		String input = null;
		StringTokenizer st = null;
		PreparedStatement ps = null, ps1 = null;
		ResultSet rs = null;
		float km = 0.0f;
		int id = 0, no_lane = 0;
		try {
			ps = this._conn
					.prepareStatement("insert into " + EWAY_KM_LINK_MAPPING_TABLENAME + " (EWAY_NAME,DIR,KM_MARK,LINK_ID,NO_OF_LANE) values (?,?,?,?,?)");
			ps1 = this._conn.prepareStatement("select NO_OF_LANE from gisdbo.GIS_CARRIAGEWAY where LINK_ID=?");
			while ((input = br.readLine()) != null) {
				if (input.trim().equals("#")) {
					break;
				} else {
					st = new StringTokenizer(input, ",");
					id = Integer.parseInt(st.nextToken());
					km = Float.parseFloat(st.nextToken());
					ps1.setInt(1, id);
					rs = ps1.executeQuery();
					
					if(rs.next()) {
						no_lane = rs.getInt(1);
					} else {
						no_lane = -1;
					}
					rs.close();
					
					ps.setString(1, this._eway_name);
					ps.setInt(2, this._dir);
					ps.setFloat(3, km);
					ps.setInt(4, id);
					ps.setInt(5, no_lane);
					ps.execute();
				}
			}
			this._conn.commit();
			ps.close();
		} catch (final SQLException se) {
			se.printStackTrace();
			System.out.println(se);
		} catch (final Exception e) {
			e.printStackTrace();
			System.out.println(e);
		} finally {
			input = null;
			st = null;
			rs = null;
			ps1 = null;
			ps = null;
		}
	}
}