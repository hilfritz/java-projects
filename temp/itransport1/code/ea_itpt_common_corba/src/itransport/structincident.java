package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::structincident
 * <li> <b>Repository Id</b> IDL:itransport/structincident:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct structincident {
  ...
};
 * </pre>
 */
public final class structincident implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String num;
  
  public java.lang.String typ;
  
  public int sdt_date;
  
  public int sdt_time;
  
  public int edt_date;
  
  public int edt_time;
  
  public java.lang.String ori;
  
  public java.lang.String ver;
  
  public java.lang.String road_name;
  
  public int upid1;
  
  public int dnid1;
  
  public int upid2;
  
  public int dnid2;
  
  public java.lang.String ptz;
  
  public java.lang.String ptzpos;
  
  public java.lang.String ld1;
  
  public java.lang.String ld2;
  
  public java.lang.String comm;
  
  public int cnum;
  
  public java.lang.String others;

  public structincident () {
    num = "";
    typ = "";
    ori = "";
    ver = "";
    road_name = "";
    ptz = "";
    ptzpos = "";
    ld1 = "";
    ld2 = "";
    comm = "";
    others = "";
  }

  public structincident (final java.lang.String num, 
                         final java.lang.String typ, 
                         final int sdt_date, 
                         final int sdt_time, 
                         final int edt_date, 
                         final int edt_time, 
                         final java.lang.String ori, 
                         final java.lang.String ver, 
                         final java.lang.String road_name, 
                         final int upid1, 
                         final int dnid1, 
                         final int upid2, 
                         final int dnid2, 
                         final java.lang.String ptz, 
                         final java.lang.String ptzpos, 
                         final java.lang.String ld1, 
                         final java.lang.String ld2, 
                         final java.lang.String comm, 
                         final int cnum, 
                         final java.lang.String others) {
    this.num = num;
    this.typ = typ;
    this.sdt_date = sdt_date;
    this.sdt_time = sdt_time;
    this.edt_date = edt_date;
    this.edt_time = edt_time;
    this.ori = ori;
    this.ver = ver;
    this.road_name = road_name;
    this.upid1 = upid1;
    this.dnid1 = dnid1;
    this.upid2 = upid2;
    this.dnid2 = dnid2;
    this.ptz = ptz;
    this.ptzpos = ptzpos;
    this.ld1 = ld1;
    this.ld2 = ld2;
    this.comm = comm;
    this.cnum = cnum;
    this.others = others;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.structincident {");
    _ret.append("\n");
    _ret.append("java.lang.String num=");
    _ret.append(num != null?'\"' + num + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String typ=");
    _ret.append(typ != null?'\"' + typ + '\"':null);
    _ret.append(",\n");
    _ret.append("int sdt_date=");
    _ret.append(sdt_date);
    _ret.append(",\n");
    _ret.append("int sdt_time=");
    _ret.append(sdt_time);
    _ret.append(",\n");
    _ret.append("int edt_date=");
    _ret.append(edt_date);
    _ret.append(",\n");
    _ret.append("int edt_time=");
    _ret.append(edt_time);
    _ret.append(",\n");
    _ret.append("java.lang.String ori=");
    _ret.append(ori != null?'\"' + ori + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String ver=");
    _ret.append(ver != null?'\"' + ver + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String road_name=");
    _ret.append(road_name != null?'\"' + road_name + '\"':null);
    _ret.append(",\n");
    _ret.append("int upid1=");
    _ret.append(upid1);
    _ret.append(",\n");
    _ret.append("int dnid1=");
    _ret.append(dnid1);
    _ret.append(",\n");
    _ret.append("int upid2=");
    _ret.append(upid2);
    _ret.append(",\n");
    _ret.append("int dnid2=");
    _ret.append(dnid2);
    _ret.append(",\n");
    _ret.append("java.lang.String ptz=");
    _ret.append(ptz != null?'\"' + ptz + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String ptzpos=");
    _ret.append(ptzpos != null?'\"' + ptzpos + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String ld1=");
    _ret.append(ld1 != null?'\"' + ld1 + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String ld2=");
    _ret.append(ld2 != null?'\"' + ld2 + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String comm=");
    _ret.append(comm != null?'\"' + comm + '\"':null);
    _ret.append(",\n");
    _ret.append("int cnum=");
    _ret.append(cnum);
    _ret.append(",\n");
    _ret.append("java.lang.String others=");
    _ret.append(others != null?'\"' + others + '\"':null);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.structincident) {
      final itransport.structincident obj = (itransport.structincident)o;
      boolean res = true;
      do {
        res = this.num == obj.num ||
         (this.num != null && obj.num != null && this.num.equals(obj.num));
        if (!res) break;
        res = this.typ == obj.typ ||
         (this.typ != null && obj.typ != null && this.typ.equals(obj.typ));
        if (!res) break;
        res = this.sdt_date == obj.sdt_date;
        if (!res) break;
        res = this.sdt_time == obj.sdt_time;
        if (!res) break;
        res = this.edt_date == obj.edt_date;
        if (!res) break;
        res = this.edt_time == obj.edt_time;
        if (!res) break;
        res = this.ori == obj.ori ||
         (this.ori != null && obj.ori != null && this.ori.equals(obj.ori));
        if (!res) break;
        res = this.ver == obj.ver ||
         (this.ver != null && obj.ver != null && this.ver.equals(obj.ver));
        if (!res) break;
        res = this.road_name == obj.road_name ||
         (this.road_name != null && obj.road_name != null && this.road_name.equals(obj.road_name));
        if (!res) break;
        res = this.upid1 == obj.upid1;
        if (!res) break;
        res = this.dnid1 == obj.dnid1;
        if (!res) break;
        res = this.upid2 == obj.upid2;
        if (!res) break;
        res = this.dnid2 == obj.dnid2;
        if (!res) break;
        res = this.ptz == obj.ptz ||
         (this.ptz != null && obj.ptz != null && this.ptz.equals(obj.ptz));
        if (!res) break;
        res = this.ptzpos == obj.ptzpos ||
         (this.ptzpos != null && obj.ptzpos != null && this.ptzpos.equals(obj.ptzpos));
        if (!res) break;
        res = this.ld1 == obj.ld1 ||
         (this.ld1 != null && obj.ld1 != null && this.ld1.equals(obj.ld1));
        if (!res) break;
        res = this.ld2 == obj.ld2 ||
         (this.ld2 != null && obj.ld2 != null && this.ld2.equals(obj.ld2));
        if (!res) break;
        res = this.comm == obj.comm ||
         (this.comm != null && obj.comm != null && this.comm.equals(obj.comm));
        if (!res) break;
        res = this.cnum == obj.cnum;
        if (!res) break;
        res = this.others == obj.others ||
         (this.others != null && obj.others != null && this.others.equals(obj.others));
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
