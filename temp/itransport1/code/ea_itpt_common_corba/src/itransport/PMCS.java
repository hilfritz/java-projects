package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas2_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::PMCS
 * <li> <b>Repository Id</b> IDL:itransport/PMCS:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct PMCS {
  ...
};
 * </pre>
 */
public final class PMCS implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String equipmentId;
  
  public long PMCSDT;
  
  public short PMCSType;
  
  public float PMCSValue;

  public PMCS () {
    equipmentId = "";
  }

  public PMCS (final java.lang.String equipmentId, 
               final long PMCSDT, 
               final short PMCSType, 
               final float PMCSValue) {
    this.equipmentId = equipmentId;
    this.PMCSDT = PMCSDT;
    this.PMCSType = PMCSType;
    this.PMCSValue = PMCSValue;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.PMCS {");
    _ret.append("\n");
    _ret.append("java.lang.String equipmentId=");
    _ret.append(equipmentId != null?'\"' + equipmentId + '\"':null);
    _ret.append(",\n");
    _ret.append("long PMCSDT=");
    _ret.append(PMCSDT);
    _ret.append(",\n");
    _ret.append("short PMCSType=");
    _ret.append(PMCSType);
    _ret.append(",\n");
    _ret.append("float PMCSValue=");
    _ret.append(PMCSValue);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.PMCS) {
      final itransport.PMCS obj = (itransport.PMCS)o;
      boolean res = true;
      do {
        res = this.equipmentId == obj.equipmentId ||
         (this.equipmentId != null && obj.equipmentId != null && this.equipmentId.equals(obj.equipmentId));
        if (!res) break;
        res = this.PMCSDT == obj.PMCSDT;
        if (!res) break;
        res = this.PMCSType == obj.PMCSType;
        if (!res) break;
        res = this.PMCSValue == obj.PMCSValue;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
