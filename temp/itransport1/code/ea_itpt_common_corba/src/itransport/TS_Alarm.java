package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/ts_oie_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::TS_Alarm
 * <li> <b>Repository Id</b> IDL:itransport/TS_Alarm:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct TS_Alarm {
  ...
};
 * </pre>
 */
public final class TS_Alarm implements org.omg.CORBA.portable.IDLEntity {
  
  public long sendingDate;
  
  public long triggeringDate;
  
  public java.lang.String classID;
  
  public java.lang.String instanceID;
  
  public java.lang.String attributeCode;
  
  public short attributeValue;

  public TS_Alarm () {
    classID = "";
    instanceID = "";
    attributeCode = "";
  }

  public TS_Alarm (final long sendingDate, 
                   final long triggeringDate, 
                   final java.lang.String classID, 
                   final java.lang.String instanceID, 
                   final java.lang.String attributeCode, 
                   final short attributeValue) {
    this.sendingDate = sendingDate;
    this.triggeringDate = triggeringDate;
    this.classID = classID;
    this.instanceID = instanceID;
    this.attributeCode = attributeCode;
    this.attributeValue = attributeValue;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.TS_Alarm {");
    _ret.append("\n");
    _ret.append("long sendingDate=");
    _ret.append(sendingDate);
    _ret.append(",\n");
    _ret.append("long triggeringDate=");
    _ret.append(triggeringDate);
    _ret.append(",\n");
    _ret.append("java.lang.String classID=");
    _ret.append(classID != null?'\"' + classID + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String instanceID=");
    _ret.append(instanceID != null?'\"' + instanceID + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String attributeCode=");
    _ret.append(attributeCode != null?'\"' + attributeCode + '\"':null);
    _ret.append(",\n");
    _ret.append("short attributeValue=");
    _ret.append(attributeValue);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.TS_Alarm) {
      final itransport.TS_Alarm obj = (itransport.TS_Alarm)o;
      boolean res = true;
      do {
        res = this.sendingDate == obj.sendingDate;
        if (!res) break;
        res = this.triggeringDate == obj.triggeringDate;
        if (!res) break;
        res = this.classID == obj.classID ||
         (this.classID != null && obj.classID != null && this.classID.equals(obj.classID));
        if (!res) break;
        res = this.instanceID == obj.instanceID ||
         (this.instanceID != null && obj.instanceID != null && this.instanceID.equals(obj.instanceID));
        if (!res) break;
        res = this.attributeCode == obj.attributeCode ||
         (this.attributeCode != null && obj.attributeCode != null && this.attributeCode.equals(obj.attributeCode));
        if (!res) break;
        res = this.attributeValue == obj.attributeValue;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
