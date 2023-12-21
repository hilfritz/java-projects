package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas2_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::T_ELS_VehInfo
 * <li> <b>Repository Id</b> IDL:itransport/T_ELS_VehInfo:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct T_ELS_VehInfo {
  ...
};
 * </pre>
 */
public final class T_ELS_VehInfo implements org.omg.CORBA.portable.IDLEntity {
  
  public int ELSID;
  
  public long VehNotifyDT;
  
  public long VehArriveDT;
  
  public long VehDepartureDT;
  
  public java.lang.String VehOfficerName;
  
  public java.lang.String VehIDTowed;
  
  public java.lang.String VehIDTowing;
  
  public int VehCatTowed;
  
  public int VehCatTowing;
  
  public java.lang.String VehTowingCom;
  
  public java.lang.String VehEMASTCReport;
  
  public java.lang.String VehCPBLLOT;
  
  public int VehTowingType;

  public T_ELS_VehInfo () {
    VehOfficerName = "";
    VehIDTowed = "";
    VehIDTowing = "";
    VehTowingCom = "";
    VehEMASTCReport = "";
    VehCPBLLOT = "";
  }

  public T_ELS_VehInfo (final int ELSID, 
                        final long VehNotifyDT, 
                        final long VehArriveDT, 
                        final long VehDepartureDT, 
                        final java.lang.String VehOfficerName, 
                        final java.lang.String VehIDTowed, 
                        final java.lang.String VehIDTowing, 
                        final int VehCatTowed, 
                        final int VehCatTowing, 
                        final java.lang.String VehTowingCom, 
                        final java.lang.String VehEMASTCReport, 
                        final java.lang.String VehCPBLLOT, 
                        final int VehTowingType) {
    this.ELSID = ELSID;
    this.VehNotifyDT = VehNotifyDT;
    this.VehArriveDT = VehArriveDT;
    this.VehDepartureDT = VehDepartureDT;
    this.VehOfficerName = VehOfficerName;
    this.VehIDTowed = VehIDTowed;
    this.VehIDTowing = VehIDTowing;
    this.VehCatTowed = VehCatTowed;
    this.VehCatTowing = VehCatTowing;
    this.VehTowingCom = VehTowingCom;
    this.VehEMASTCReport = VehEMASTCReport;
    this.VehCPBLLOT = VehCPBLLOT;
    this.VehTowingType = VehTowingType;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.T_ELS_VehInfo {");
    _ret.append("\n");
    _ret.append("int ELSID=");
    _ret.append(ELSID);
    _ret.append(",\n");
    _ret.append("long VehNotifyDT=");
    _ret.append(VehNotifyDT);
    _ret.append(",\n");
    _ret.append("long VehArriveDT=");
    _ret.append(VehArriveDT);
    _ret.append(",\n");
    _ret.append("long VehDepartureDT=");
    _ret.append(VehDepartureDT);
    _ret.append(",\n");
    _ret.append("java.lang.String VehOfficerName=");
    _ret.append(VehOfficerName != null?'\"' + VehOfficerName + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String VehIDTowed=");
    _ret.append(VehIDTowed != null?'\"' + VehIDTowed + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String VehIDTowing=");
    _ret.append(VehIDTowing != null?'\"' + VehIDTowing + '\"':null);
    _ret.append(",\n");
    _ret.append("int VehCatTowed=");
    _ret.append(VehCatTowed);
    _ret.append(",\n");
    _ret.append("int VehCatTowing=");
    _ret.append(VehCatTowing);
    _ret.append(",\n");
    _ret.append("java.lang.String VehTowingCom=");
    _ret.append(VehTowingCom != null?'\"' + VehTowingCom + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String VehEMASTCReport=");
    _ret.append(VehEMASTCReport != null?'\"' + VehEMASTCReport + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String VehCPBLLOT=");
    _ret.append(VehCPBLLOT != null?'\"' + VehCPBLLOT + '\"':null);
    _ret.append(",\n");
    _ret.append("int VehTowingType=");
    _ret.append(VehTowingType);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.T_ELS_VehInfo) {
      final itransport.T_ELS_VehInfo obj = (itransport.T_ELS_VehInfo)o;
      boolean res = true;
      do {
        res = this.ELSID == obj.ELSID;
        if (!res) break;
        res = this.VehNotifyDT == obj.VehNotifyDT;
        if (!res) break;
        res = this.VehArriveDT == obj.VehArriveDT;
        if (!res) break;
        res = this.VehDepartureDT == obj.VehDepartureDT;
        if (!res) break;
        res = this.VehOfficerName == obj.VehOfficerName ||
         (this.VehOfficerName != null && obj.VehOfficerName != null && this.VehOfficerName.equals(obj.VehOfficerName));
        if (!res) break;
        res = this.VehIDTowed == obj.VehIDTowed ||
         (this.VehIDTowed != null && obj.VehIDTowed != null && this.VehIDTowed.equals(obj.VehIDTowed));
        if (!res) break;
        res = this.VehIDTowing == obj.VehIDTowing ||
         (this.VehIDTowing != null && obj.VehIDTowing != null && this.VehIDTowing.equals(obj.VehIDTowing));
        if (!res) break;
        res = this.VehCatTowed == obj.VehCatTowed;
        if (!res) break;
        res = this.VehCatTowing == obj.VehCatTowing;
        if (!res) break;
        res = this.VehTowingCom == obj.VehTowingCom ||
         (this.VehTowingCom != null && obj.VehTowingCom != null && this.VehTowingCom.equals(obj.VehTowingCom));
        if (!res) break;
        res = this.VehEMASTCReport == obj.VehEMASTCReport ||
         (this.VehEMASTCReport != null && obj.VehEMASTCReport != null && this.VehEMASTCReport.equals(obj.VehEMASTCReport));
        if (!res) break;
        res = this.VehCPBLLOT == obj.VehCPBLLOT ||
         (this.VehCPBLLOT != null && obj.VehCPBLLOT != null && this.VehCPBLLOT.equals(obj.VehCPBLLOT));
        if (!res) break;
        res = this.VehTowingType == obj.VehTowingType;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
