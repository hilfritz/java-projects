package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SitePlanStatusStruct
 * <li> <b>Repository Id</b> IDL:itransport/SitePlanStatusStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SitePlanStatusStruct {
  ...
};
 * </pre>
 */
public final class SitePlanStatusStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public short siteId;
  
  public byte planNos;
  
  public byte specialFacilities;
  
  public byte locks;

  public SitePlanStatusStruct () {
  }

  public SitePlanStatusStruct (final short siteId, 
                               final byte planNos, 
                               final byte specialFacilities, 
                               final byte locks) {
    this.siteId = siteId;
    this.planNos = planNos;
    this.specialFacilities = specialFacilities;
    this.locks = locks;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.SitePlanStatusStruct {");
    _ret.append("\n");
    _ret.append("short siteId=");
    _ret.append(siteId);
    _ret.append(",\n");
    _ret.append("byte planNos=");
    _ret.append(planNos);
    _ret.append(",\n");
    _ret.append("byte specialFacilities=");
    _ret.append(specialFacilities);
    _ret.append(",\n");
    _ret.append("byte locks=");
    _ret.append(locks);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.SitePlanStatusStruct) {
      final itransport.SitePlanStatusStruct obj = (itransport.SitePlanStatusStruct)o;
      boolean res = true;
      do {
          res = this.siteId == obj.siteId;
        if (!res) break;
        res = this.planNos == obj.planNos;
        if (!res) break;
        res = this.specialFacilities == obj.specialFacilities;
        if (!res) break;
        res = this.locks == obj.locks;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
