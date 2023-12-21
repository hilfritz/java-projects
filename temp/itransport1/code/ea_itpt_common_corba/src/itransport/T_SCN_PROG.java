package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas2_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::T_SCN_PROG
 * <li> <b>Repository Id</b> IDL:itransport/T_SCN_PROG:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct T_SCN_PROG {
  ...
};
 * </pre>
 */
public final class T_SCN_PROG implements org.omg.CORBA.portable.IDLEntity {
  
  public short PROGID;
  
  public short SCNID;
  
  public long ScheduleDT;
  
  public short FreqType;
  
  public short Freq;

  public T_SCN_PROG () {
  }

  public T_SCN_PROG (final short PROGID, 
                     final short SCNID, 
                     final long ScheduleDT, 
                     final short FreqType, 
                     final short Freq) {
    this.PROGID = PROGID;
    this.SCNID = SCNID;
    this.ScheduleDT = ScheduleDT;
    this.FreqType = FreqType;
    this.Freq = Freq;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.T_SCN_PROG {");
    _ret.append("\n");
    _ret.append("short PROGID=");
    _ret.append(PROGID);
    _ret.append(",\n");
    _ret.append("short SCNID=");
    _ret.append(SCNID);
    _ret.append(",\n");
    _ret.append("long ScheduleDT=");
    _ret.append(ScheduleDT);
    _ret.append(",\n");
    _ret.append("short FreqType=");
    _ret.append(FreqType);
    _ret.append(",\n");
    _ret.append("short Freq=");
    _ret.append(Freq);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.T_SCN_PROG) {
      final itransport.T_SCN_PROG obj = (itransport.T_SCN_PROG)o;
      boolean res = true;
      do {
        res = this.PROGID == obj.PROGID;
        if (!res) break;
        res = this.SCNID == obj.SCNID;
        if (!res) break;
        res = this.ScheduleDT == obj.ScheduleDT;
        if (!res) break;
        res = this.FreqType == obj.FreqType;
        if (!res) break;
        res = this.Freq == obj.Freq;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
