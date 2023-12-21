package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IR_Tow
 * <li> <b>Repository Id</b> IDL:itransport/IR_Tow:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IR_Tow {
  ...
};
 * </pre>
 */
public final class IR_Tow implements org.omg.CORBA.portable.IDLEntity {
  
  public int IR_ID;
  
  public long NOTIFY_DATE;
  
  public long ARRI_DATE;
  
  public long DEPART_DATE;
  
  public java.lang.String OFFICER_NAME;
  
  public java.lang.String TOWED_VEH_NO;
  
  public java.lang.String TOWING_VEH_NO;
  
  public byte TOWED_VEH_CAT;
  
  public byte TOWING_VEH_CAT;
  
  public java.lang.String TOWING_COMPANY;
  
  public java.lang.String TC_REPORT_NO;
  
  public java.lang.String CAR_PARK_NO;
  
  public byte TOWING_TYPE;

  public IR_Tow () {
    OFFICER_NAME = "";
    TOWED_VEH_NO = "";
    TOWING_VEH_NO = "";
    TOWING_COMPANY = "";
    TC_REPORT_NO = "";
    CAR_PARK_NO = "";
  }

  public IR_Tow (final int IR_ID, 
                 final long NOTIFY_DATE, 
                 final long ARRI_DATE, 
                 final long DEPART_DATE, 
                 final java.lang.String OFFICER_NAME, 
                 final java.lang.String TOWED_VEH_NO, 
                 final java.lang.String TOWING_VEH_NO, 
                 final byte TOWED_VEH_CAT, 
                 final byte TOWING_VEH_CAT, 
                 final java.lang.String TOWING_COMPANY, 
                 final java.lang.String TC_REPORT_NO, 
                 final java.lang.String CAR_PARK_NO, 
                 final byte TOWING_TYPE) {
    this.IR_ID = IR_ID;
    this.NOTIFY_DATE = NOTIFY_DATE;
    this.ARRI_DATE = ARRI_DATE;
    this.DEPART_DATE = DEPART_DATE;
    this.OFFICER_NAME = OFFICER_NAME;
    this.TOWED_VEH_NO = TOWED_VEH_NO;
    this.TOWING_VEH_NO = TOWING_VEH_NO;
    this.TOWED_VEH_CAT = TOWED_VEH_CAT;
    this.TOWING_VEH_CAT = TOWING_VEH_CAT;
    this.TOWING_COMPANY = TOWING_COMPANY;
    this.TC_REPORT_NO = TC_REPORT_NO;
    this.CAR_PARK_NO = CAR_PARK_NO;
    this.TOWING_TYPE = TOWING_TYPE;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.IR_Tow {");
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
    _ret.append("java.lang.String TOWED_VEH_NO=");
    _ret.append(TOWED_VEH_NO != null?'\"' + TOWED_VEH_NO + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String TOWING_VEH_NO=");
    _ret.append(TOWING_VEH_NO != null?'\"' + TOWING_VEH_NO + '\"':null);
    _ret.append(",\n");
    _ret.append("byte TOWED_VEH_CAT=");
    _ret.append(TOWED_VEH_CAT);
    _ret.append(",\n");
    _ret.append("byte TOWING_VEH_CAT=");
    _ret.append(TOWING_VEH_CAT);
    _ret.append(",\n");
    _ret.append("java.lang.String TOWING_COMPANY=");
    _ret.append(TOWING_COMPANY != null?'\"' + TOWING_COMPANY + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String TC_REPORT_NO=");
    _ret.append(TC_REPORT_NO != null?'\"' + TC_REPORT_NO + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String CAR_PARK_NO=");
    _ret.append(CAR_PARK_NO != null?'\"' + CAR_PARK_NO + '\"':null);
    _ret.append(",\n");
    _ret.append("byte TOWING_TYPE=");
    _ret.append(TOWING_TYPE);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.IR_Tow) {
      final itransport.IR_Tow obj = (itransport.IR_Tow)o;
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
        res = this.TOWED_VEH_NO == obj.TOWED_VEH_NO ||
         (this.TOWED_VEH_NO != null && obj.TOWED_VEH_NO != null && this.TOWED_VEH_NO.equals(obj.TOWED_VEH_NO));
        if (!res) break;
        res = this.TOWING_VEH_NO == obj.TOWING_VEH_NO ||
         (this.TOWING_VEH_NO != null && obj.TOWING_VEH_NO != null && this.TOWING_VEH_NO.equals(obj.TOWING_VEH_NO));
        if (!res) break;
        res = this.TOWED_VEH_CAT == obj.TOWED_VEH_CAT;
        if (!res) break;
        res = this.TOWING_VEH_CAT == obj.TOWING_VEH_CAT;
        if (!res) break;
        res = this.TOWING_COMPANY == obj.TOWING_COMPANY ||
         (this.TOWING_COMPANY != null && obj.TOWING_COMPANY != null && this.TOWING_COMPANY.equals(obj.TOWING_COMPANY));
        if (!res) break;
        res = this.TC_REPORT_NO == obj.TC_REPORT_NO ||
         (this.TC_REPORT_NO != null && obj.TC_REPORT_NO != null && this.TC_REPORT_NO.equals(obj.TC_REPORT_NO));
        if (!res) break;
        res = this.CAR_PARK_NO == obj.CAR_PARK_NO ||
         (this.CAR_PARK_NO != null && obj.CAR_PARK_NO != null && this.CAR_PARK_NO.equals(obj.CAR_PARK_NO));
        if (!res) break;
        res = this.TOWING_TYPE == obj.TOWING_TYPE;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
