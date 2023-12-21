package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IR_Partner
 * <li> <b>Repository Id</b> IDL:itransport/IR_Partner:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IR_Partner {
  ...
};
 * </pre>
 */
public final class IR_Partner implements org.omg.CORBA.portable.IDLEntity {
  
  public int IR_ID;
  
  public long NOTIFY_DATE;
  
  public long ARRI_DATE;
  
  public long DEPART_DATE;
  
  public java.lang.String OFFICER_NAME;
  
  public java.lang.String VEH_NUM;
  
  public byte TYPE;

  public IR_Partner () {
    OFFICER_NAME = "";
    VEH_NUM = "";
  }

  public IR_Partner (final int IR_ID, 
                     final long NOTIFY_DATE, 
                     final long ARRI_DATE, 
                     final long DEPART_DATE, 
                     final java.lang.String OFFICER_NAME, 
                     final java.lang.String VEH_NUM, 
                     final byte TYPE) {
    this.IR_ID = IR_ID;
    this.NOTIFY_DATE = NOTIFY_DATE;
    this.ARRI_DATE = ARRI_DATE;
    this.DEPART_DATE = DEPART_DATE;
    this.OFFICER_NAME = OFFICER_NAME;
    this.VEH_NUM = VEH_NUM;
    this.TYPE = TYPE;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.IR_Partner {");
    _ret.append("\n");
    _ret.append("int IR_ID=");
    _ret.append(IR_ID);
    _ret.append(",\n");
    _ret.append("long NOTIFY_DATE=");
    _ret.append(NOTIFY_DATE);
    _ret.append(",\n");
    _ret.append("long ARRI_DATE=");
    _ret.append(ARRI_DATE);
    _ret.append(",\n");
    _ret.append("long DEPART_DATE=");
    _ret.append(DEPART_DATE);
    _ret.append(",\n");
    _ret.append("java.lang.String OFFICER_NAME=");
    _ret.append(OFFICER_NAME != null?'\"' + OFFICER_NAME + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String VEH_NUM=");
    _ret.append(VEH_NUM != null?'\"' + VEH_NUM + '\"':null);
    _ret.append(",\n");
    _ret.append("byte TYPE=");
    _ret.append(TYPE);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.IR_Partner) {
      final itransport.IR_Partner obj = (itransport.IR_Partner)o;
      boolean res = true;
      do {
        res = this.IR_ID == obj.IR_ID;
        if (!res) break;
        res = this.NOTIFY_DATE == obj.NOTIFY_DATE;
        if (!res) break;
        res = this.ARRI_DATE == obj.ARRI_DATE;
        if (!res) break;
        res = this.DEPART_DATE == obj.DEPART_DATE;
        if (!res) break;
        res = this.OFFICER_NAME == obj.OFFICER_NAME ||
         (this.OFFICER_NAME != null && obj.OFFICER_NAME != null && this.OFFICER_NAME.equals(obj.OFFICER_NAME));
        if (!res) break;
        res = this.VEH_NUM == obj.VEH_NUM ||
         (this.VEH_NUM != null && obj.VEH_NUM != null && this.VEH_NUM.equals(obj.VEH_NUM));
        if (!res) break;
        res = this.TYPE == obj.TYPE;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
