package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::RecipientGroupStruct
 * <li> <b>Repository Id</b> IDL:itransport/RecipientGroupStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct RecipientGroupStruct {
  ...
};
 * </pre>
 */
public final class RecipientGroupStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String GROUP_ID;
  
  public java.lang.String GROUP_DESC;

  public RecipientGroupStruct () {
    GROUP_ID = "";
    GROUP_DESC = "";
  }

  public RecipientGroupStruct (final java.lang.String GROUP_ID, 
                               final java.lang.String GROUP_DESC) {
    this.GROUP_ID = GROUP_ID;
    this.GROUP_DESC = GROUP_DESC;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.RecipientGroupStruct {");
    _ret.append("\n");
    _ret.append("java.lang.String GROUP_ID=");
    _ret.append(GROUP_ID != null?'\"' + GROUP_ID + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String GROUP_DESC=");
    _ret.append(GROUP_DESC != null?'\"' + GROUP_DESC + '\"':null);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.RecipientGroupStruct) {
      final itransport.RecipientGroupStruct obj = (itransport.RecipientGroupStruct)o;
      boolean res = true;
      do {
        res = this.GROUP_ID == obj.GROUP_ID ||
         (this.GROUP_ID != null && obj.GROUP_ID != null && this.GROUP_ID.equals(obj.GROUP_ID));
        if (!res) break;
        res = this.GROUP_DESC == obj.GROUP_DESC ||
         (this.GROUP_DESC != null && obj.GROUP_DESC != null && this.GROUP_DESC.equals(obj.GROUP_DESC));
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
