package itransport.tim.diss.mysqlbean;

import itransport.structroadworkreal;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

public class RoadWorksRealTime {
	private String num;

	private String typ;

	private long sdt_time;

	private long edt_time;

	private String road_name;

	private String dir;

	private String state;

	private String subtyp;
	
	private String subtyp_desc;

	private String ld1;

	private String wpno;

	private String srvcdept;

	private String sprvsrname;

	private String sprvsrno;

	private List<RoadWorksRealTimeCoord> coords;

	private String coord_id;

	private String comm;

	public RoadWorksRealTime() {
		super();
		this.setNum("");
		this.setTyp("");
		this.setSdt_time(-1);
		this.setEdt_time(-1);
		this.setRoad_name("");
		this.setDir("");
		this.setState("");
		this.setSubtyp("");
		this.setSubtyp_desc("");
		this.setLd1("");
		this.setWpno("");
		this.setSrvcdept("");
		this.setSprvsrname("");
		this.setSprvsrno("");
		this.setCoords(new LinkedList<RoadWorksRealTimeCoord>());
		this.setCoord_id("");
		this.setComm("");
	}

	public RoadWorksRealTime(String num, String typ, long sdt_time,
			long edt_time, String road_name, String dir, String state,
			String subtyp, String subtyp_desc, String ld1, String wpno, String srvcdept,
			String sprvsrname, String sprvsrno,
			List<RoadWorksRealTimeCoord> coords, String coord_id, String comm) {
		super();
		this.setNum(num);
		this.setTyp(typ);
		this.setSdt_time(sdt_time);
		this.setEdt_time(edt_time);
		this.setRoad_name(road_name);
		this.setDir(dir);
		this.setState(state);
		this.setSubtyp(subtyp);
		this.setSubtyp_desc(subtyp_desc);
		this.setLd1(ld1);
		this.setWpno(wpno);
		this.setSrvcdept(srvcdept);
		this.setSprvsrname(sprvsrname);
		this.setSprvsrno(sprvsrno);
		this.setCoords(coords);
		this.setCoord_id(coord_id);
		this.setComm(comm);
	}

	public RoadWorksRealTime(structroadworkreal CORBA_RWRT) {
		this(
				CORBA_RWRT.num, 
				CORBA_RWRT.typ, 
				CORBA_RWRT.sdt_time,
				CORBA_RWRT.edt_time, 
				CORBA_RWRT.road_name, 
				CORBA_RWRT.dir,
				CORBA_RWRT.state, 
				CORBA_RWRT.subtyp,
				CORBA_RWRT.subtyp_desc,
				CORBA_RWRT.ld1,
				CORBA_RWRT.wpno, 
				CORBA_RWRT.srvcdept, 
				CORBA_RWRT.sprvsrname,
				CORBA_RWRT.sprvsrno, 
				new LinkedList<RoadWorksRealTimeCoord>(),
				CORBA_RWRT.coordid, 
				CORBA_RWRT.comm);

		for (int i = 0; i < CORBA_RWRT.coords.length; i++) {
			coords.add(new RoadWorksRealTimeCoord(CORBA_RWRT.coords[i]));
		}
	}

	public String getNum() {
		return num;
	}

	public void setNum(String num) {
		this.num = num;
	}

	public void setTyp(String typ) {
		this.typ = typ;
	}

	public String getTyp() {
		return typ;
	}

	public void setSdt_time(long sdt_time) {
		this.sdt_time = sdt_time;
	}

	public long getSdt_time() {
		return sdt_time;
	}

	public void setEdt_time(long edt_time) {
		this.edt_time = edt_time;
	}

	public long getEdt_time() {
		return edt_time;
	}

	public void setRoad_name(String road_name) {
		this.road_name = road_name;
	}

	public String getRoad_name() {
		return road_name;
	}

	public void setDir(String dir) {
		this.dir = dir;
	}

	public String getDir() {
		return dir;
	}

	public void setState(String state) {
		this.state = state;
	}

	public String getState() {
		return state;
	}

	public void setSubtyp(String subtyp) {
		this.subtyp = subtyp;
	}

	public String getSubtyp() {
		return subtyp;
	}
	
	public void setSubtyp_desc(String subtyp_desc) {
		this.subtyp_desc = subtyp_desc;
	}

	public String getSubtyp_desc() {
		return subtyp_desc;
	}

	public void setLd1(String ld1) {
		this.ld1 = ld1;
	}

	public String getLd1() {
		return ld1;
	}

	public void setWpno(String wpno) {
		this.wpno = wpno;
	}

	public String getWpno() {
		return wpno;
	}

	public void setSrvcdept(String srvcdept) {
		this.srvcdept = srvcdept;
	}

	public String getSrvcdept() {
		return srvcdept;
	}

	public void setSprvsrname(String sprvsrname) {
		this.sprvsrname = sprvsrname;
	}

	public String getSprvsrname() {
		return sprvsrname;
	}

	public void setSprvsrno(String sprvsrno) {
		this.sprvsrno = sprvsrno;
	}

	public String getSprvsrno() {
		return sprvsrno;
	}

	public List<RoadWorksRealTimeCoord> getCoords() {
		return coords;
	}

	public void setCoords(List<RoadWorksRealTimeCoord> coords) {
		this.coords = coords;
	}

	public void setCoord_id(String coord_id) {
		this.coord_id = coord_id;
	}

	public String getCoord_id() {
		return coord_id;
	}

	public void setComm(String comm) {
		this.comm = comm;
	}

	public String getComm() {
		return comm;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((num == null) ? 0 : num.hashCode());
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		RoadWorksRealTime other = (RoadWorksRealTime) obj;
		if (num == null) {
			if (other.num != null)
				return false;
		} else if (!num.equals(other.num))
			return false;
		return true;
	}

	public int getTotalLength() {
		int length = 0;

		Iterator<RoadWorksRealTimeCoord> iter = coords.iterator();
		while (iter.hasNext()) {
			RoadWorksRealTimeCoord coord = iter.next();
			try {
				length += Integer.valueOf(coord.getLength());
			} catch (NumberFormatException e) {
				// Invalid Number detected, ignore.
			}
		}

		return length;
	}
}
