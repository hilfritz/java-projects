package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::KPECamInfoStruct
 * <li> <b>Repository Id</b> IDL:itransport/KPECamInfoStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct KPECamInfoStruct {
  ...
};
 * </pre>
 */
public final class KPECamInfoStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String EQT_ID;
  
  public java.lang.String LOC_DESC;
  
  public java.lang.String ADDRESS;

  public KPECamInfoStruct () {
    EQT_ID = "";
    LOC_DESC = "";
    ADDRESS = "";
  }

  public KPECamInfoStruct (final java.lang.String EQT_ID, 
                           final java.lang.String LOC_DESC, 
                           final java.lang.String ADDRESS) {
    this.EQT_ID = EQT_ID;
    this.LOC_DESC = LOC_DESC;
    this.ADDRESS = ADDRESS;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.KPECamInfoStruct {");
    _ret.append("\n");
    _ret.append("java.lang.String EQT_ID=");
    _ret.append(EQT_ID != null?'\"' + EQT_ID + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String LOC_DESC=");
    _ret.append(LOC_DESC != null?'\"' + LOC_DESC + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String ADDRESS=");
    _ret.append(ADDRESS != null?'\"' + ADDRESS + '\"':null);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.KPECamInfoStruct) {
      final itransport.KPECamInfoStruct obj = (itransport.KPECamInfoStruct)o;
      boolean res = true;
      do {
        res = this.EQT_ID == obj.EQT_ID ||
         (this.EQT_ID != null && obj.EQT_ID != null && this.EQT_ID.equals(obj.EQT_ID));
        if (!res) break;
        res = this.LOC_DESC == obj.LOC_DESC ||
         (this.LOC_DESC != null && obj.LOC_DESC != null && this.LOC_DESC.equals(obj.LOC_DESC));
        if (!res) break;
        res = this.ADDRESS == obj.ADDRESS ||
         (this.ADDRESS != null && obj.ADDRESS != null && this.ADDRESS.equals(obj.ADDRESS));
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
