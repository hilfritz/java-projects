package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::structKPEFusedData
 * <li> <b>Repository Id</b> IDL:itransport/structKPEFusedData:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct structKPEFusedData {
  ...
};
 * </pre>
 */
public final class structKPEFusedData implements org.omg.CORBA.portable.IDLEntity {
  
  public long data_time;
  
  public int link_id;
  
  public int speed;
  
  public int vol;
  
  public int occ;

  public structKPEFusedData () {
  }

  public structKPEFusedData (final long data_time, 
                             final int link_id, 
                             final int speed, 
                             final int vol, 
                             final int occ) {
    this.data_time = data_time;
    this.link_id = link_id;
    this.speed = speed;
    this.vol = vol;
    this.occ = occ;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.structKPEFusedData {");
    _ret.append("\n");
    _ret.append("long data_time=");
    _ret.append(data_time);
    _ret.append(",\n");
    _ret.append("int link_id=");
    _ret.append(link_id);
    _ret.append(",\n");
    _ret.append("int speed=");
    _ret.append(speed);
    _ret.append(",\n");
    _ret.append("int vol=");
    _ret.append(vol);
    _ret.append(",\n");
    _ret.append("int occ=");
    _ret.append(occ);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.structKPEFusedData) {
      final itransport.structKPEFusedData obj = (itransport.structKPEFusedData)o;
      boolean res = true;
      do {
        res = this.data_time == obj.data_time;
        if (!res) break;
        res = this.link_id == obj.link_id;
        if (!res) break;
        res = this.speed == obj.speed;
        if (!res) break;
        res = this.vol == obj.vol;
        if (!res) break;
        res = this.occ == obj.occ;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
