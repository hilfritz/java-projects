package itransport.tim;

import java.io.BufferedReader;
import java.io.FileReader;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.StringTokenizer;

/**
 * <p>
 * Title: TI-Hub Application
 * </p>
 * <p>
 * Description: This class is used to generate EAC_LINK_MAPPING and EAC_KM_LINK_MAPPING tables. It will based on the
 * EMAS_LINK_MAPPING.txt. This class will be only run when there is a new roads added.
 * </p>
 */

public class EALinkMapping {
	//private static final Logger log = Logger.getLogger(EALinkMapping.class);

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
	private float nodePoint = -1.0f;
	
	private static String EAC_KM_LINK_MAPPING_TABLENAME = "dbo.EAC_KM_LINK_MAPPING_59";
	private static String EAC_LINK_MAPPING_TABLENAME = "dbo.EAC_LINK_MAPPING_59";
	private static String EAC_EQUIP_MAPPING_TABLENAME = "dbo.EAC_EQUIP_MAPPING_59";

	public EALinkMapping() {
	}

	private void getConnection() {
		PreparedStatement ps = null;
		String cxString = "jdbc:oracle:thin:@10.180.8.54:1521:itrdev";
		String user = "dbo";
		String pwd = "dbo";

		try {
			DriverManager.registerDriver(new oracle.jdbc.OracleDriver());
			Class.forName("oracle.jdbc.driver.OracleDriver");

			this._conn = DriverManager.getConnection(cxString, user, pwd);

			// ps = this._conn.prepareStatement("truncate table dbo.EAC_LINK_MAPPING");
			// ps.executeUpdate();
			// ps = this._conn.prepareStatement("truncate table dbo.EAC_KM_LINK_MAPPING");
			// ps.executeUpdate();
			// this._conn.commit();
		} catch (final Exception e) {
			try {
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
			System.out.println(e);
			System.exit(0);
		} finally {

			this._conn = null;
			this._linkList = null;
			this._kmList = null;
		}
	}

	// First parameter=location of EAC_LINK_MAPPING.txt file
	// Second parameter=run mode: 0=EAC_LINK_MAPPING; 1=EAC_KM_MAPPING; 2=Entracnce/Exit
	public static void main(String[] args) {
		
		if (args.length != 2) {
			System.out.println("Please provide with EAC_LINK_MAPPING.txt and run mode !");
			System.exit(0);
		} else {
			final EALinkMapping em = new EALinkMapping();
			System.out.println("Connect to Database...");
			em.getConnection();
			
			HashMap parameters = new HashMap();
			for(String para: args[1].split(",")) {
				parameters.put(para, para);
			}
			
			if (parameters.containsKey("0")) {
				System.out.println("Processing Main Road...");
				em.doMainRoad(args[0]);
			}

			if (parameters.containsKey("1")) {
				System.out.println("Processing Entrance/Exit...");
				em.doEntExit();
			}
			
			if (parameters.containsKey("2")) {
				System.out.println("Processing KM-LINK Mapping...");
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
				if (input.startsWith("#") && (input.trim().length() == 6)) {// start one direction of the EAC
					if (input.indexOf("1,") != -1) {
						this._dir = 1;
						System.out.println("Direction 1");
					} else {
						this._dir = 2;
						System.out.println("Direction 2");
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
			System.exit(1);
		} finally {
			input = null;
			br = null;
		}
	}

	private void processInput(final BufferedReader br) throws Exception {
		String input = null;
		StringTokenizer st = null;
		float point = 0.0f;
		String tokenValue = "";

		String previousBrk = "";
		String currentBrk = "";

		try {
			while ((input = br.readLine()) != null) {
				if (input.trim().equals("#")) {
					break;
				} else {
					st = new StringTokenizer(input, ",");
					if (st.countTokens() == 3) {
						tokenValue = st.nextToken();
						if (tokenValue.startsWith("$")) {
							point = Float.parseFloat(st.nextToken());
							currentBrk = "jct";
						} else {
							this._linkList.add(new Integer(tokenValue));
							point = Float.parseFloat(st.nextToken());
							this._kmList.add(new Float(point));
							currentBrk = "link";
						}

						if (previousBrk.equals("jct")) {
							if (currentBrk.equals("link")) {
								// previous breakpoint was a junction
								// oldStartKm = this._startPoint;
								// endStartKm = this._endPoint;
								this._dnlink = Integer.parseInt(st.nextToken());
								this._startPoint = point;
								this._endPoint = point;
								this._endMark = getMidPoint();
								// this._startPoint = oldStartKm;
								// this._endPoint = endStartKm;

								this._uplink = this._dnlink;

							} else {
								this._endPoint = point;
								this._endMark = this._linkList.size();
								writeToDBSingle();
								this._startMark = this._endMark;
								this._startPoint = this._endPoint;
							}

						} else if (previousBrk.equals("link")) {
							// propagation from equip link id to another equip link id
							if (currentBrk.equals("link")) {
								this._dnlink = Integer.parseInt(st.nextToken());
								this._endPoint = point;
								this._endMark = getMidPoint();
								writeToDB();
								this._uplink = this._dnlink;
								this._startMark = this._endMark;
								this._startPoint = this._endPoint;
							}
							// end propagation from equip link id to another equip link id

							else {
								this._endPoint = point;
								this._endMark = this._linkList.size();
								writeToDB();
								this._startMark = this._endMark;
								this._startPoint = this._endPoint;

							}
						} else if (previousBrk.isEmpty()) {
							if (currentBrk.equals("jct")) {
								this._endPoint = point;
								this._endMark = this._linkList.size();
								writeToDBSingle();
								this._startMark = this._endMark;
								this._startPoint = this._endPoint;
							}

							if (currentBrk.equals("link")) {
								this._uplink = Integer.parseInt(st.nextToken());
								this._startPoint = point;
							}

						}

					} else {
						this._linkList.add(new Integer(st.nextToken()));
						this._kmList.add(new Float(st.nextToken()));
					}
				}

				previousBrk = currentBrk;
			}

			// coming to the end of the file
			if (previousBrk.equals("jct")) {

				this._startPoint = point;
				this._endPoint = point;
				this._endMark = this._linkList.size();
				writeToDBSingle();

			} else {
				this._endMark = this._kmList.size();
				writeToDB();
			}

		} catch (final Exception e) {
			e.printStackTrace();
			System.out.println(e);
			throw e;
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
		String insertQ = "insert into " + EAC_LINK_MAPPING_TABLENAME + " (EQUIP_LINK_ID,EA_LINK) values (";
		PreparedStatement ps = null;

		try {
			insertQ += this._uplink + ",LINK_TBL(";
			
			for (int i = this._startMark; i < this._endMark; i++) {
				insertQ += ((Integer) this._linkList.get(i)).intValue() + ",";
			}
			insertQ = insertQ.substring(0, insertQ.length() - 1);
			insertQ += "))";
			ps = this._conn.prepareStatement(insertQ);
			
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
				System.out.println(ss);
			}
		} finally {
			insertQ = null;
			ps = null;
		}
	}

	private void writeToDBSingle() {
		String insertBase = "insert into " + EAC_LINK_MAPPING_TABLENAME + " (EQUIP_LINK_ID,EA_LINK) values (";
		String insertQ = "";
		PreparedStatement ps = null;

		try {
			for (int i = this._startMark; i < this._endMark; i++) {
				insertQ = insertBase + this._linkList.get(i) + ",LINK_TBL(";

				insertQ += ((Integer) this._linkList.get(i)).intValue() + ",";

				insertQ = insertQ.substring(0, insertQ.length() - 1);
				insertQ += "))";
				ps = this._conn.prepareStatement(insertQ);
				ps.executeUpdate();
				ps.close();
			}

			if (this._startMark == this._endMark) {
				insertQ = insertBase + this._linkList.get(this._startMark - 1) + ",LINK_TBL(";

				insertQ += ((Integer) this._linkList.get(this._startMark - 1)).intValue() + ",";

				insertQ = insertQ.substring(0, insertQ.length() - 1);
				insertQ += "))";
				ps = this._conn.prepareStatement(insertQ);
				ps.executeUpdate();
				ps.close();
			}
			this._conn.commit();
		} catch (final SQLException se) {
			se.printStackTrace();
			System.out.println(se);
			try {
				this._conn.rollback();
				ps.close();
				this._conn.close();
				System.exit(0);
			} catch (final Exception ss) {
				System.out.println(ss);
			}
		} finally {
			insertQ = null;
			ps = null;
		}
	}

	private void doEntExit() {
		String qi = "insert into " + EAC_LINK_MAPPING_TABLENAME + " (EQUIP_LINK_ID,EA_LINK) values (";
		String q = "select distinct LINK_ID from " + EAC_EQUIP_MAPPING_TABLENAME + " where LINK_ID not in (select EQUIP_LINK_ID from " + EAC_LINK_MAPPING_TABLENAME + " )";
		PreparedStatement ps = null;
		PreparedStatement ps1 = null;
		ResultSet rs = null;
		int mID = 0;
		String str = null;

		try {
			ps = this._conn.prepareStatement(q);
			rs = ps.executeQuery();
			while (rs.next()) {
				mID = rs.getInt(1);
				str = qi + mID + ",dbo.LINK_TBL(" + mID + "))";
				ps1 = this._conn.prepareStatement(str);
				ps1.executeUpdate();
				ps1.close();
			}

			this._conn.commit();
			rs.close();
			if (ps1 != null)
				ps1.close();
			ps.close();
		} catch (final SQLException se) {
			se.printStackTrace();
			System.out.println(se);
			try {
				this._conn.rollback();
				rs.close();
				if (ps1 != null)
					ps1.close();
				ps.close();
				this._conn.close();
				System.exit(0);
			} catch (final Exception ss) {
				System.out.println(ss);
			}
			System.exit(1);
		} finally {
			qi = null;
			q = null;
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
				if (input.startsWith("#") && (input.trim().length() == 6)) {// start one direction of expresswa
					this._eway_name = input.substring(4);
					if (input.indexOf("1,") != -1) {
						this._dir = 1;
						System.out.println("Direction 1");
					} else {
						this._dir = 2;
						System.out.println("Direction 2");
					}
					writeKMMapping(br);
				}
			}
			br.close();
		} catch (final Exception e) {
			e.printStackTrace();
			System.out.println(e);
			System.exit(1);
		} finally {
			input = null;
			br = null;
		}
	}

	private void writeKMMapping(final BufferedReader br) throws Exception {
		String input = null;
		StringTokenizer st = null;
		PreparedStatement ps = null, ps1 = null;
		ResultSet rs = null;
		float km = 0.0f;
		int id = 0, no_lane = 0;
		try {
			ps = this._conn
					.prepareStatement("insert into " + EAC_KM_LINK_MAPPING_TABLENAME + " (EAC_ID,DIR,KM_MARK,LINK_ID,NO_OF_LANE) values (?,?,?,?,?)");
			ps1 = this._conn.prepareStatement("select NO_OF_LANE from gisdbo.GIS_CARRIAGEWAY where LINK_ID=?");

			while ((input = br.readLine()) != null) {
				if (input.trim().equals("#")) {
					break;
				} else if (!input.startsWith("$")) {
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

					if (rs != null)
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
			ps1.close();
		} catch (final SQLException se) {
			se.printStackTrace();
			System.out.println("id:" + id + se);
			throw se;
		} catch (final Exception e) {
			e.printStackTrace();
			System.out.println(e);
			throw e;
		} finally {
			input = null;
			st = null;
			rs = null;
			ps1 = null;
			ps = null;
		}
	}
}