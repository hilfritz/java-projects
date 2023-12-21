package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::PartnerData
 * <li> <b>Repository Id</b> IDL:itransport/PartnerData:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct PartnerData {
  ...
};
 * </pre>
 */
public final class PartnerData implements org.omg.CORBA.portable.IDLEntity {
  
  public long notifyDateTime;
  
  public long arrivalDateTime;
  
  public long departDateTime;
  
  public java.lang.String officerName;
  
  public java.lang.String vehicleNo;
  
  public byte partnerType;

  public PartnerData () {
    officerName = "";
    vehicleNo = "";
  }

  public PartnerData (final long notifyDateTime, 
                      final long arrivalDateTime, 
                      final long departDateTime, 
                      final java.lang.String officerName, 
                      final java.lang.String vehicleNo, 
                      final byte partnerType) {
    this.notifyDateTime = notifyDateTime;
    this.arrivalDateTime = arrivalDateTime;
    this.departDateTime = departDateTime;
    this.officerName = officerName;
    this.vehicleNo = vehicleNo;
    this.partnerType = partnerType;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.PartnerData {");
    _ret.append("\n");
    _ret.append("long notifyDateTime=");
    _ret.append(notifyDateTime);
    _ret.append(",\n");
    _ret.append("long arrivalDateTime=");
    _ret.append(arrivalDateTime);
    _ret.append(",\n");
    _ret.append("long departDateTime=");
    _ret.append(departDateTime);
    _ret.append(",\n");
    _ret.append("java.lang.String officerName=");
    _ret.append(officerName != null?'\"' + officerName + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String vehicleNo=");
    _ret.append(vehicleNo != null?'\"' + vehicleNo + '\"':null);
    _ret.append(",\n");
    _ret.append("byte partnerType=");
    _ret.append(partnerType);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.PartnerData) {
      final itransport.PartnerData obj = (itransport.PartnerData)o;
      boolean res = true;
      do {
        res = this.notifyDateTime == obj.notifyDateTime;
        if (!res) break;
        res = this.arrivalDateTime == obj.arrivalDateTime;
        if (!res) break;
        res = this.departDateTime == obj.departDateTime;
        if (!res) break;
        res = this.officerName == obj.officerName ||
         (this.officerName != null && obj.officerName != null && this.officerName.equals(obj.officerName));
        if (!res) break;
        res = this.vehicleNo == obj.vehicleNo ||
         (this.vehicleNo != null && obj.vehicleNo != null && this.vehicleNo.equals(obj.vehicleNo));
        if (!res) break;
        res = this.partnerType == obj.partnerType;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
