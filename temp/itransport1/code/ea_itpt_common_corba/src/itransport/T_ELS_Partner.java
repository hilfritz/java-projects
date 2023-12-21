package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas2_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::T_ELS_Partner
 * <li> <b>Repository Id</b> IDL:itransport/T_ELS_Partner:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct T_ELS_Partner {
  ...
};
 * </pre>
 */
public final class T_ELS_Partner implements org.omg.CORBA.portable.IDLEntity {
  
  public int ELSID;
  
  public int Type;
  
  public java.lang.String Vehicle;
  
  public java.lang.String Name;
  
  public long NotifyDT;
  
  public long ArriveDT;
  
  public long DepartDT;

  public T_ELS_Partner () {
    Vehicle = "";
    Name = "";
  }

  public T_ELS_Partner (final int ELSID, 
                        final int Type, 
                        final java.lang.String Vehicle, 
                        final java.lang.String Name, 
                        final long NotifyDT, 
                        final long ArriveDT, 
                        final long DepartDT) {
    this.ELSID = ELSID;
    this.Type = Type;
    this.Vehicle = Vehicle;
    this.Name = Name;
    this.NotifyDT = NotifyDT;
    this.ArriveDT = ArriveDT;
    this.DepartDT = DepartDT;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.T_ELS_Partner {");
    _ret.append("\n");
    _ret.append("int ELSID=");
    _ret.append(ELSID);
    _ret.append(",\n");
    _ret.append("int Type=");
    _ret.append(Type);
    _ret.append(",\n");
    _ret.append("java.lang.String Vehicle=");
    _ret.append(Vehicle != null?'\"' + Vehicle + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String Name=");
    _ret.append(Name != null?'\"' + Name + '\"':null);
    _ret.append(",\n");
    _ret.append("long NotifyDT=");
    _ret.append(NotifyDT);
    _ret.append(",\n");
    _ret.append("long ArriveDT=");
    _ret.append(ArriveDT);
    _ret.append(",\n");
    _ret.append("long DepartDT=");
    _ret.append(DepartDT);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.T_ELS_Partner) {
      final itransport.T_ELS_Partner obj = (itransport.T_ELS_Partner)o;
      boolean res = true;
      do {
        res = this.ELSID == obj.ELSID;
        if (!res) break;
        res = this.Type == obj.Type;
        if (!res) break;
        res = this.Vehicle == obj.Vehicle ||
         (this.Vehicle != null && obj.Vehicle != null && this.Vehicle.equals(obj.Vehicle));
        if (!res) break;
        res = this.Name == obj.Name ||
         (this.Name != null && obj.Name != null && this.Name.equals(obj.Name));
        if (!res) break;
        res = this.NotifyDT == obj.NotifyDT;
        if (!res) break;
        res = this.ArriveDT == obj.ArriveDT;
        if (!res) break;
        res = this.DepartDT == obj.DepartDT;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
