package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "C:/ea_itpt_main_eRMS/itpt_common_corba/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::structroadworkreal
 * <li> <b>Repository Id</b> IDL:itransport/structroadworkreal:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct structroadworkreal {
  ...
};
 * </pre>
 */
public final class structroadworkreal implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String num;
  
  public java.lang.String typ;
  
  public long sdt_time;
  
  public long edt_time;
  
  public java.lang.String road_name;
  
  public java.lang.String dir;
  
  public java.lang.String state;
  
  public java.lang.String subtyp;
  
  public java.lang.String subtyp_desc;
  
  public java.lang.String ld1;
  
  public java.lang.String wpno;
  
  public java.lang.String srvcdept;
  
  public java.lang.String sprvsrname;
  
  public java.lang.String sprvsrno;
  
  public itransport.structroadworkrealcoord[] coords;
  
  public java.lang.String coordid;
  
  public java.lang.String comm;

  public structroadworkreal () {
    num = "";
    typ = "";
    road_name = "";
    dir = "";
    state = "";
    subtyp = "";
    subtyp_desc = "";
    ld1 = "";
    wpno = "";
    srvcdept = "";
    sprvsrname = "";
    sprvsrno = "";
    coordid = "";
    comm = "";
  }

  public structroadworkreal (final java.lang.String num, 
                             final java.lang.String typ, 
                             final long sdt_time, 
                             final long edt_time, 
                             final java.lang.String road_name, 
                             final java.lang.String dir, 
                             final java.lang.String state, 
                             final java.lang.String subtyp, 
                             final java.lang.String subtyp_desc, 
                             final java.lang.String ld1, 
                             final java.lang.String wpno, 
                             final java.lang.String srvcdept, 
                             final java.lang.String sprvsrname, 
                             final java.lang.String sprvsrno, 
                             final itransport.structroadworkrealcoord[] coords, 
                             final java.lang.String coordid, 
                             final java.lang.String comm) {
    this.num = num;
    this.typ = typ;
    this.sdt_time = sdt_time;
    this.edt_time = edt_time;
    this.road_name = road_name;
    this.dir = dir;
    this.state = state;
    this.subtyp = subtyp;
    this.subtyp_desc = subtyp_desc;
    this.ld1 = ld1;
    this.wpno = wpno;
    this.srvcdept = srvcdept;
    this.sprvsrname = sprvsrname;
    this.sprvsrno = sprvsrno;
    this.coords = coords;
    this.coordid = coordid;
    this.comm = comm;
  }

  private transient java.util.Hashtable _printMap = null;
  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.structroadworkreal {");
    final java.lang.Thread _currentThread = java.lang.Thread.currentThread();
    boolean justCreated = false;
    if (_printMap == null) {
      synchronized (this) {
        if (_printMap == null) {
          justCreated = true;
          _printMap = new java.util.Hashtable();
        }
      }
    }
    if (!justCreated) {
      if (_printMap.get(_currentThread) != null) {
        _ret.append("...}");
        return _ret.toString();
      }
    }
    _printMap.put(_currentThread, this);
    _ret.append("\n");
    _ret.append("java.lang.String num=");
    _ret.append(num != null?'\"' + num + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String typ=");
    _ret.append(typ != null?'\"' + typ + '\"':null);
    _ret.append(",\n");
    _ret.append("long sdt_time=");
    _ret.append(sdt_time);
    _ret.append(",\n");
    _ret.append("long edt_time=");
    _ret.append(edt_time);
    _ret.append(",\n");
    _ret.append("java.lang.String road_name=");
    _ret.append(road_name != null?'\"' + road_name + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String dir=");
    _ret.append(dir != null?'\"' + dir + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String state=");
    _ret.append(state != null?'\"' + state + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String subtyp=");
    _ret.append(subtyp != null?'\"' + subtyp + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String subtyp_desc=");
    _ret.append(subtyp_desc != null?'\"' + subtyp_desc + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String ld1=");
    _ret.append(ld1 != null?'\"' + ld1 + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String wpno=");
    _ret.append(wpno != null?'\"' + wpno + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String srvcdept=");
    _ret.append(srvcdept != null?'\"' + srvcdept + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String sprvsrname=");
    _ret.append(sprvsrname != null?'\"' + sprvsrname + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String sprvsrno=");
    _ret.append(sprvsrno != null?'\"' + sprvsrno + '\"':null);
    _ret.append(",\n");
    _ret.append("itransport.structroadworkrealcoord[] coords=");
    _ret.append("{");
    if (coords == null) {
      _ret.append(coords);
    } else {
      for (int $counter32 = 0; $counter32 < coords.length; $counter32++) {
        _ret.append(coords[$counter32]);
        if ($counter32 < coords.length - 1) {
          _ret.append(",");
        }
      }
    }
    _ret.append("}");
    _ret.append(",\n");
    _ret.append("java.lang.String coordid=");
    _ret.append(coordid != null?'\"' + coordid + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String comm=");
    _ret.append(comm != null?'\"' + comm + '\"':null);
    _ret.append("\n");
    _printMap.remove(_currentThread);
    _ret.append("}");
    return _ret.toString();
  }

  private transient java.util.Hashtable _cmpMap = null;
  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    final java.lang.Thread _currentThread = java.lang.Thread.currentThread();
    boolean justCreated = false;
    if (_cmpMap == null) {
      synchronized (this) {
        if (_cmpMap == null) {
          justCreated = true;
          _cmpMap = new java.util.Hashtable();
        }
      }
    }
    if (!justCreated) {
      final java.lang.Object _cmpObj;
      _cmpObj= _cmpMap.get(_currentThread);
      if (_cmpObj != null) return o == _cmpObj;
    }
    if (o instanceof itransport.structroadworkreal) {
      _cmpMap.put(_currentThread, o);
      final itransport.structroadworkreal obj = (itransport.structroadworkreal)o;
      boolean res = true;
      do {
        res = this.num == obj.num ||
         (this.num != null && obj.num != null && this.num.equals(obj.num));
        if (!res) break;
        res = this.typ == obj.typ ||
         (this.typ != null && obj.typ != null && this.typ.equals(obj.typ));
        if (!res) break;
        res = this.sdt_time == obj.sdt_time;
        if (!res) break;
        res = this.edt_time == obj.edt_time;
        if (!res) break;
        res = this.road_name == obj.road_name ||
         (this.road_name != null && obj.road_name != null && this.road_name.equals(obj.road_name));
        if (!res) break;
        res = this.dir == obj.dir ||
         (this.dir != null && obj.dir != null && this.dir.equals(obj.dir));
        if (!res) break;
        res = this.state == obj.state ||
         (this.state != null && obj.state != null && this.state.equals(obj.state));
        if (!res) break;
        res = this.subtyp == obj.subtyp ||
         (this.subtyp != null && obj.subtyp != null && this.subtyp.equals(obj.subtyp));
        if (!res) break;
        res = this.subtyp_desc == obj.subtyp_desc ||
         (this.subtyp_desc != null && obj.subtyp_desc != null && this.subtyp_desc.equals(obj.subtyp_desc));
        if (!res) break;
        res = this.ld1 == obj.ld1 ||
         (this.ld1 != null && obj.ld1 != null && this.ld1.equals(obj.ld1));
        if (!res) break;
        res = this.wpno == obj.wpno ||
         (this.wpno != null && obj.wpno != null && this.wpno.equals(obj.wpno));
        if (!res) break;
        res = this.srvcdept == obj.srvcdept ||
         (this.srvcdept != null && obj.srvcdept != null && this.srvcdept.equals(obj.srvcdept));
        if (!res) break;
        res = this.sprvsrname == obj.sprvsrname ||
         (this.sprvsrname != null && obj.sprvsrname != null && this.sprvsrname.equals(obj.sprvsrname));
        if (!res) break;
        res = this.sprvsrno == obj.sprvsrno ||
         (this.sprvsrno != null && obj.sprvsrno != null && this.sprvsrno.equals(obj.sprvsrno));
        if (!res) break;
          if (res = (this.coords.length == obj.coords.length)) {
            for (int $counter33 = 0; res && $counter33 < this.coords.length; $counter33++) {
              res = this.coords[$counter33] == obj.coords[$counter33] ||
               (this.coords[$counter33] != null && obj.coords[$counter33] != null && this.coords[$counter33].equals(obj.coords[$counter33]));
            }
          }
        if (!res) break;
        res = this.coordid == obj.coordid ||
         (this.coordid != null && obj.coordid != null && this.coordid.equals(obj.coordid));
        if (!res) break;
        res = this.comm == obj.comm ||
         (this.comm != null && obj.comm != null && this.comm.equals(obj.comm));
      } while (false);
      _cmpMap.remove(_currentThread);
      return res;
    }
    else {
      return false;
    }
  }
}
