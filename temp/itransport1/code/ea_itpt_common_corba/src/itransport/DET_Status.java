package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::DET_Status
 * <li> <b>Repository Id</b> IDL:itransport/DET_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct DET_Status {
  ...
};
 * </pre>
 */
public final class DET_Status implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String stat;
  
  public int Incident;
  
  public int Qlen_Exceed;

  public DET_Status () {
    stat = "";
  }

  public DET_Status (final java.lang.String stat, 
                     final int Incident, 
                     final int Qlen_Exceed) {
    this.stat = stat;
    this.Incident = Incident;
    this.Qlen_Exceed = Qlen_Exceed;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.DET_Status {");
    _ret.append("\n");
    _ret.append("java.lang.String stat=");
    _ret.append(stat != null?'\"' + stat + '\"':null);
    _ret.append(",\n");
    _ret.append("int Incident=");
    _ret.append(Incident);
    _ret.append(",\n");
    _ret.append("int Qlen_Exceed=");
    _ret.append(Qlen_Exceed);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.DET_Status) {
      final itransport.DET_Status obj = (itransport.DET_Status)o;
      boolean res = true;
      do {
        res = this.stat == obj.stat ||
         (this.stat != null && obj.stat != null && this.stat.equals(obj.stat));
        if (!res) break;
        res = this.Incident == obj.Incident;
        if (!res) break;
        res = this.Qlen_Exceed == obj.Qlen_Exceed;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
