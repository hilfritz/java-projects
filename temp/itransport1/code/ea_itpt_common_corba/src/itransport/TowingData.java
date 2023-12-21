package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::TowingData
 * <li> <b>Repository Id</b> IDL:itransport/TowingData:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct TowingData {
  ...
};
 * </pre>
 */
public final class TowingData implements org.omg.CORBA.portable.IDLEntity {
  
  public long notifyDateTime;
  
  public long arrivalDateTime;
  
  public long departDateTime;
  
  public java.lang.String officerName;
  
  public java.lang.String towedVehicleNo;
  
  public java.lang.String towingVehicleNo;
  
  public byte towedVehicleCat;
  
  public byte towingVehicleCat;
  
  public java.lang.String towingCompany;
  
  public java.lang.String reportNo;
  
  public java.lang.String carParkNo;
  
  public byte towingType;

  public TowingData () {
    officerName = "";
    towedVehicleNo = "";
    towingVehicleNo = "";
    towingCompany = "";
    reportNo = "";
    carParkNo = "";
  }

  public TowingData (final long notifyDateTime, 
                     final long arrivalDateTime, 
                     final long departDateTime, 
                     final java.lang.String officerName, 
                     final java.lang.String towedVehicleNo, 
                     final java.lang.String towingVehicleNo, 
                     final byte towedVehicleCat, 
                     final byte towingVehicleCat, 
                     final java.lang.String towingCompany, 
                     final java.lang.String reportNo, 
                     final java.lang.String carParkNo, 
                     final byte towingType) {
    this.notifyDateTime = notifyDateTime;
    this.arrivalDateTime = arrivalDateTime;
    this.departDateTime = departDateTime;
    this.officerName = officerName;
    this.towedVehicleNo = towedVehicleNo;
    this.towingVehicleNo = towingVehicleNo;
    this.towedVehicleCat = towedVehicleCat;
    this.towingVehicleCat = towingVehicleCat;
    this.towingCompany = towingCompany;
    this.reportNo = reportNo;
    this.carParkNo = carParkNo;
    this.towingType = towingType;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.TowingData {");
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
    _ret.append("java.lang.String towedVehicleNo=");
    _ret.append(towedVehicleNo != null?'\"' + towedVehicleNo + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String towingVehicleNo=");
    _ret.append(towingVehicleNo != null?'\"' + towingVehicleNo + '\"':null);
    _ret.append(",\n");
    _ret.append("byte towedVehicleCat=");
    _ret.append(towedVehicleCat);
    _ret.append(",\n");
    _ret.append("byte towingVehicleCat=");
    _ret.append(towingVehicleCat);
    _ret.append(",\n");
    _ret.append("java.lang.String towingCompany=");
    _ret.append(towingCompany != null?'\"' + towingCompany + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String reportNo=");
    _ret.append(reportNo != null?'\"' + reportNo + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String carParkNo=");
    _ret.append(carParkNo != null?'\"' + carParkNo + '\"':null);
    _ret.append(",\n");
    _ret.append("byte towingType=");
    _ret.append(towingType);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.TowingData) {
      final itransport.TowingData obj = (itransport.TowingData)o;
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
        res = this.towedVehicleNo == obj.towedVehicleNo ||
         (this.towedVehicleNo != null && obj.towedVehicleNo != null && this.towedVehicleNo.equals(obj.towedVehicleNo));
        if (!res) break;
        res = this.towingVehicleNo == obj.towingVehicleNo ||
         (this.towingVehicleNo != null && obj.towingVehicleNo != null && this.towingVehicleNo.equals(obj.towingVehicleNo));
        if (!res) break;
        res = this.towedVehicleCat == obj.towedVehicleCat;
        if (!res) break;
        res = this.towingVehicleCat == obj.towingVehicleCat;
        if (!res) break;
        res = this.towingCompany == obj.towingCompany ||
         (this.towingCompany != null && obj.towingCompany != null && this.towingCompany.equals(obj.towingCompany));
        if (!res) break;
        res = this.reportNo == obj.reportNo ||
         (this.reportNo != null && obj.reportNo != null && this.reportNo.equals(obj.reportNo));
        if (!res) break;
        res = this.carParkNo == obj.carParkNo ||
         (this.carParkNo != null && obj.carParkNo != null && this.carParkNo.equals(obj.carParkNo));
        if (!res) break;
        res = this.towingType == obj.towingType;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
