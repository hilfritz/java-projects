package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::Equip_Tagging
 * <li> <b>Repository Id</b> IDL:itransport/Equip_Tagging:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct Equip_Tagging {
  ...
};
 * </pre>
 */
public final class Equip_Tagging implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String equipID;
  
  public short tagging;
  
  public java.lang.String comments;
  
  public java.lang.String userID;

  public Equip_Tagging () {
    equipID = "";
    comments = "";
    userID = "";
  }

  public Equip_Tagging (final java.lang.String equipID, 
                        final short tagging, 
                        final java.lang.String comments, 
                        final java.lang.String userID) {
    this.equipID = equipID;
    this.tagging = tagging;
    this.comments = comments;
    this.userID = userID;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.Equip_Tagging {");
    _ret.append("\n");
    _ret.append("java.lang.String equipID=");
    _ret.append(equipID != null?'\"' + equipID + '\"':null);
    _ret.append(",\n");
    _ret.append("short tagging=");
    _ret.append(tagging);
    _ret.append(",\n");
    _ret.append("java.lang.String comments=");
    _ret.append(comments != null?'\"' + comments + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String userID=");
    _ret.append(userID != null?'\"' + userID + '\"':null);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.Equip_Tagging) {
      final itransport.Equip_Tagging obj = (itransport.Equip_Tagging)o;
      boolean res = true;
      do {
        res = this.equipID == obj.equipID ||
         (this.equipID != null && obj.equipID != null && this.equipID.equals(obj.equipID));
        if (!res) break;
        res = this.tagging == obj.tagging;
        if (!res) break;
        res = this.comments == obj.comments ||
         (this.comments != null && obj.comments != null && this.comments.equals(obj.comments));
        if (!res) break;
        res = this.userID == obj.userID ||
         (this.userID != null && obj.userID != null && this.userID.equals(obj.userID));
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
