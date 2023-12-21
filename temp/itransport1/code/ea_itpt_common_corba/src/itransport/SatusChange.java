package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas2_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SatusChange
 * <li> <b>Repository Id</b> IDL:itransport/SatusChange:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SatusChange {
  ...
};
 * </pre>
 */
public final class SatusChange implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String equipmentId;
  
  public java.lang.String Attr;
  
  public long ChangeDT;
  
  public java.lang.String Description;

  public SatusChange () {
    equipmentId = "";
    Attr = "";
    Description = "";
  }

  public SatusChange (final java.lang.String equipmentId, 
                      final java.lang.String Attr, 
                      final long ChangeDT, 
                      final java.lang.String Description) {
    this.equipmentId = equipmentId;
    this.Attr = Attr;
    this.ChangeDT = ChangeDT;
    this.Description = Description;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.SatusChange {");
    _ret.append("\n");
    _ret.append("java.lang.String equipmentId=");
    _ret.append(equipmentId != null?'\"' + equipmentId + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String Attr=");
    _ret.append(Attr != null?'\"' + Attr + '\"':null);
    _ret.append(",\n");
    _ret.append("long ChangeDT=");
    _ret.append(ChangeDT);
    _ret.append(",\n");
    _ret.append("java.lang.String Description=");
    _ret.append(Description != null?'\"' + Description + '\"':null);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.SatusChange) {
      final itransport.SatusChange obj = (itransport.SatusChange)o;
      boolean res = true;
      do {
        res = this.equipmentId == obj.equipmentId ||
         (this.equipmentId != null && obj.equipmentId != null && this.equipmentId.equals(obj.equipmentId));
        if (!res) break;
        res = this.Attr == obj.Attr ||
         (this.Attr != null && obj.Attr != null && this.Attr.equals(obj.Attr));
        if (!res) break;
        res = this.ChangeDT == obj.ChangeDT;
        if (!res) break;
        res = this.Description == obj.Description ||
         (this.Description != null && obj.Description != null && this.Description.equals(obj.Description));
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
