package itransport.oim.intf.umh.corba;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "itpt_umh.idl"
 * <li> <b>IDL Name</b>      ::UMH::ShutdownSignal
 * <li> <b>Repository Id</b> IDL:UMH/ShutdownSignal:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct ShutdownSignal {
  ...
};
 * </pre>
 */
public final class ShutdownSignal implements org.omg.CORBA.portable.IDLEntity {
  
  public long ShutdownDateTime;
  
  public short Status;

  public ShutdownSignal () {
  }

  public ShutdownSignal (final long ShutdownDateTime, 
                         final short Status) {
    this.ShutdownDateTime = ShutdownDateTime;
    this.Status = Status;
  }

  @Override
public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct UMH.ShutdownSignal {");
    _ret.append("\n");
    _ret.append("long ShutdownDateTime=");
    _ret.append(ShutdownDateTime);
    _ret.append(",\n");
    _ret.append("short Status=");
    _ret.append(Status);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  @Override
public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.oim.intf.umh.corba.ShutdownSignal) {
      final itransport.oim.intf.umh.corba.ShutdownSignal obj = (itransport.oim.intf.umh.corba.ShutdownSignal)o;
      boolean res = true;
      do {
        res = this.ShutdownDateTime == obj.ShutdownDateTime;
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
