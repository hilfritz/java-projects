package itransport.oim.intf.umh.corba;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "itpt_umh.idl"
 * <li> <b>IDL Name</b>      ::UMH::SMSRecv
 * <li> <b>Repository Id</b> IDL:UMH/SMSRecv:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SMSRecv {
  ...
};
 * </pre>
 */
public final class SMSRecv implements org.omg.CORBA.portable.IDLEntity {
  
  public long RecvDateTime;
  
  public java.lang.String Msg;

  public SMSRecv () {
    Msg = "";
  }

  public SMSRecv (final long RecvDateTime, 
                  final java.lang.String Msg) {
    this.RecvDateTime = RecvDateTime;
    this.Msg = Msg;
  }

  @Override
public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct UMH.SMSRecv {");
    _ret.append("\n");
    _ret.append("long RecvDateTime=");
    _ret.append(RecvDateTime);
    _ret.append(",\n");
    _ret.append("java.lang.String Msg=");
    _ret.append(Msg != null?'\"' + Msg + '\"':null);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  @Override
public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.oim.intf.umh.corba.SMSRecv) {
      final itransport.oim.intf.umh.corba.SMSRecv obj = (itransport.oim.intf.umh.corba.SMSRecv)o;
      boolean res = true;
      do {
        res = this.RecvDateTime == obj.RecvDateTime;
        if (!res) break;
        res = this.Msg == obj.Msg ||
         (this.Msg != null && obj.Msg != null && this.Msg.equals(obj.Msg));
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
