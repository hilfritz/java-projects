package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::EMASEqtInfoStruct
 * <li> <b>Repository Id</b> IDL:itransport/EMASEqtInfoStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct EMASEqtInfoStruct {
  ...
};
 * </pre>
 */
public final class EMASEqtInfoStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String EQT_ID;
  
  public java.lang.String EQT_NAME;
  
  public short Tagging;
  
  public java.lang.String comments;
  
  public byte EWAY_CODE;
  
  public byte DIR;
  
  public float KM_MARK;
  
  public byte ZONE_ID;

  public EMASEqtInfoStruct () {
    EQT_ID = "";
    EQT_NAME = "";
    comments = "";
  }

  public EMASEqtInfoStruct (final java.lang.String EQT_ID, 
                            final java.lang.String EQT_NAME, 
                            final short Tagging, 
                            final java.lang.String comments, 
                            final byte EWAY_CODE, 
                            final byte DIR, 
                            final float KM_MARK, 
                            final byte ZONE_ID) {
    this.EQT_ID = EQT_ID;
    this.EQT_NAME = EQT_NAME;
    this.Tagging = Tagging;
    this.comments = comments;
    this.EWAY_CODE = EWAY_CODE;
    this.DIR = DIR;
    this.KM_MARK = KM_MARK;
    this.ZONE_ID = ZONE_ID;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.EMASEqtInfoStruct {");
    _ret.append("\n");
    _ret.append("java.lang.String EQT_ID=");
    _ret.append(EQT_ID != null?'\"' + EQT_ID + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String EQT_NAME=");
    _ret.append(EQT_NAME != null?'\"' + EQT_NAME + '\"':null);
    _ret.append(",\n");
    _ret.append("short Tagging=");
    _ret.append(Tagging);
    _ret.append(",\n");
    _ret.append("java.lang.String comments=");
    _ret.append(comments != null?'\"' + comments + '\"':null);
    _ret.append(",\n");
    _ret.append("byte EWAY_CODE=");
    _ret.append(EWAY_CODE);
    _ret.append(",\n");
    _ret.append("byte DIR=");
    _ret.append(DIR);
    _ret.append(",\n");
    _ret.append("float KM_MARK=");
    _ret.append(KM_MARK);
    _ret.append(",\n");
    _ret.append("byte ZONE_ID=");
    _ret.append(ZONE_ID);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.EMASEqtInfoStruct) {
      final itransport.EMASEqtInfoStruct obj = (itransport.EMASEqtInfoStruct)o;
      boolean res = true;
      do {
        res = this.EQT_ID == obj.EQT_ID ||
         (this.EQT_ID != null && obj.EQT_ID != null && this.EQT_ID.equals(obj.EQT_ID));
        if (!res) break;
        res = this.EQT_NAME == obj.EQT_NAME ||
         (this.EQT_NAME != null && obj.EQT_NAME != null && this.EQT_NAME.equals(obj.EQT_NAME));
        if (!res) break;
        res = this.Tagging == obj.Tagging;
        if (!res) break;
        res = this.comments == obj.comments ||
         (this.comments != null && obj.comments != null && this.comments.equals(obj.comments));
        if (!res) break;
        res = this.EWAY_CODE == obj.EWAY_CODE;
        if (!res) break;
        res = this.DIR == obj.DIR;
        if (!res) break;
        res = this.KM_MARK == obj.KM_MARK;
        if (!res) break;
        res = this.ZONE_ID == obj.ZONE_ID;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
