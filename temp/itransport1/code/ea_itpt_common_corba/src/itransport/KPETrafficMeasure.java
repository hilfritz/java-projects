package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_kpe_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::KPETrafficMeasure
 * <li> <b>Repository Id</b> IDL:itransport/KPETrafficMeasure:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct KPETrafficMeasure {
  ...
};
 * </pre>
 */
public final class KPETrafficMeasure implements org.omg.CORBA.portable.IDLEntity {
  
  public long dateTime;
  
  public int linkID;
  
  public int speed;
  
  public int occ;
  
  public int headway;
  
  public int vol;
  
  public int vol1;
  
  public int vol2;
  
  public int vol3;
  
  public int vol4;
  
  public int vol5;

  public KPETrafficMeasure () {
  }

  public KPETrafficMeasure (final long dateTime, 
                            final int linkID, 
                            final int speed, 
                            final int occ, 
                            final int headway, 
                            final int vol, 
                            final int vol1, 
                            final int vol2, 
                            final int vol3, 
                            final int vol4, 
                            final int vol5) {
    this.dateTime = dateTime;
    this.linkID = linkID;
    this.speed = speed;
    this.occ = occ;
    this.headway = headway;
    this.vol = vol;
    this.vol1 = vol1;
    this.vol2 = vol2;
    this.vol3 = vol3;
    this.vol4 = vol4;
    this.vol5 = vol5;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.KPETrafficMeasure {");
    _ret.append("\n");
    _ret.append("long dateTime=");
    _ret.append(dateTime);
    _ret.append(",\n");
    _ret.append("int linkID=");
    _ret.append(linkID);
    _ret.append(",\n");
    _ret.append("int speed=");
    _ret.append(speed);
    _ret.append(",\n");
    _ret.append("int occ=");
    _ret.append(occ);
    _ret.append(",\n");
    _ret.append("int headway=");
    _ret.append(headway);
    _ret.append(",\n");
    _ret.append("int vol=");
    _ret.append(vol);
    _ret.append(",\n");
    _ret.append("int vol1=");
    _ret.append(vol1);
    _ret.append(",\n");
    _ret.append("int vol2=");
    _ret.append(vol2);
    _ret.append(",\n");
    _ret.append("int vol3=");
    _ret.append(vol3);
    _ret.append(",\n");
    _ret.append("int vol4=");
    _ret.append(vol4);
    _ret.append(",\n");
    _ret.append("int vol5=");
    _ret.append(vol5);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.KPETrafficMeasure) {
      final itransport.KPETrafficMeasure obj = (itransport.KPETrafficMeasure)o;
      boolean res = true;
      do {
        res = this.dateTime == obj.dateTime;
        if (!res) break;
        res = this.linkID == obj.linkID;
        if (!res) break;
        res = this.speed == obj.speed;
        if (!res) break;
        res = this.occ == obj.occ;
        if (!res) break;
        res = this.headway == obj.headway;
        if (!res) break;
        res = this.vol == obj.vol;
        if (!res) break;
        res = this.vol1 == obj.vol1;
        if (!res) break;
        res = this.vol2 == obj.vol2;
        if (!res) break;
        res = this.vol3 == obj.vol3;
        if (!res) break;
        res = this.vol4 == obj.vol4;
        if (!res) break;
        res = this.vol5 == obj.vol5;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
