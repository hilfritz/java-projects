package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "C:/RP147_WORKSPACE/ea_main_CR/itpt_common_corba/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::structUMHSMSInData
 * <li> <b>Repository Id</b> IDL:itransport/structUMHSMSInData:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct structUMHSMSInData {
  ...
};
 * </pre>
 */
public final class structUMHSMSInData implements org.omg.CORBA.portable.IDLEntity {
  
  public long received_time;
  
  public java.lang.String message;

  public structUMHSMSInData () {
    message = "";
  }

  public structUMHSMSInData (final long received_time, 
                             final java.lang.String message) {
    this.received_time = received_time;
    this.message = message;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.structUMHSMSInData {");
    _ret.append("\n");
    _ret.append("long received_time=");
    _ret.append(received_time);
    _ret.append(",\n");
    _ret.append("java.lang.String message=");
    _ret.append(message != null?'\"' + message + '\"':null);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.structUMHSMSInData) {
      final itransport.structUMHSMSInData obj = (itransport.structUMHSMSInData)o;
      boolean res = true;
      do {
        res = this.received_time == obj.received_time;
        if (!res) break;
        res = this.message == obj.message ||
         (this.message != null && obj.message != null && this.message.equals(obj.message));
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
