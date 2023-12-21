package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::GLIDESiteArmData
 * <li> <b>Repository Id</b> IDL:itransport/GLIDESiteArmData:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct GLIDESiteArmData {
  ...
};
 * </pre>
 */
public final class GLIDESiteArmData implements org.omg.CORBA.portable.IDLEntity {
  
  public int siteID;
  
  public short armNo;

  public GLIDESiteArmData () {
  }

  public GLIDESiteArmData (final int siteID, 
                           final short armNo) {
    this.siteID = siteID;
    this.armNo = armNo;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.GLIDESiteArmData {");
    _ret.append("\n");
    _ret.append("int siteID=");
    _ret.append(siteID);
    _ret.append(",\n");
    _ret.append("short armNo=");
    _ret.append(armNo);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.GLIDESiteArmData) {
      final itransport.GLIDESiteArmData obj = (itransport.GLIDESiteArmData)o;
      boolean res = true;
      do {
        res = this.siteID == obj.siteID;
        if (!res) break;
        res = this.armNo == obj.armNo;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
