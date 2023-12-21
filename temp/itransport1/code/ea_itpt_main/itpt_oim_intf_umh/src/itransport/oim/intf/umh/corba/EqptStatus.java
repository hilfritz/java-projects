package itransport.oim.intf.umh.corba;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "itpt_umh.idl"
 * <li> <b>IDL Name</b>      ::UMH::EqptStatus
 * <li> <b>Repository Id</b> IDL:UMH/EqptStatus:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct EqptStatus {
  ...
};
 * </pre>
 */
public final class EqptStatus implements org.omg.CORBA.portable.IDLEntity {
  
  public long DetDateTime;
  
  public java.lang.String EqptCode;
  
  public boolean Status;

  public EqptStatus () {
    EqptCode = "";
  }

  public EqptStatus (final long DetDateTime, 
                     final java.lang.String EqptCode, 
                     final boolean Status) {
    this.DetDateTime = DetDateTime;
    this.EqptCode = EqptCode;
    this.Status = Status;
  }

  @Override
public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct UMH.EqptStatus {");
    _ret.append("\n");
    _ret.append("long DetDateTime=");
    _ret.append(DetDateTime);
    _ret.append(",\n");
    _ret.append("java.lang.String EqptCode=");
    _ret.append(EqptCode != null?'\"' + EqptCode + '\"':null);
    _ret.append(",\n");
    _ret.append("boolean Status=");
    _ret.append(Status);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  @Override
public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.oim.intf.umh.corba.EqptStatus) {
      final itransport.oim.intf.umh.corba.EqptStatus obj = (itransport.oim.intf.umh.corba.EqptStatus)o;
      boolean res = true;
      do {
        res = this.DetDateTime == obj.DetDateTime;
        if (!res) break;
        res = this.EqptCode == obj.EqptCode ||
         (this.EqptCode != null && obj.EqptCode != null && this.EqptCode.equals(obj.EqptCode));
        if (!res) break;
        res = this.Status == obj.Status;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
