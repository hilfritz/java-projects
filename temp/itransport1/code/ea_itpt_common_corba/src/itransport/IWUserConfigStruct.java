package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IWUserConfigStruct
 * <li> <b>Repository Id</b> IDL:itransport/IWUserConfigStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IWUserConfigStruct {
  ...
};
 * </pre>
 */
public final class IWUserConfigStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String USER_ID;
  
  public java.lang.String USER_NAME;
  
  public java.lang.String PASSWORD;
  
  public java.lang.String USER_DESC;
  
  public java.lang.String PROFILE_ID;
  
  public long LAST_PWD_DATE;
  
  public short blocked;

  public IWUserConfigStruct () {
    USER_ID = "";
    USER_NAME = "";
    PASSWORD = "";
    USER_DESC = "";
    PROFILE_ID = "";
  }

  public IWUserConfigStruct (final java.lang.String USER_ID, 
                             final java.lang.String USER_NAME, 
                             final java.lang.String PASSWORD, 
                             final java.lang.String USER_DESC, 
                             final java.lang.String PROFILE_ID, 
                             final long LAST_PWD_DATE, 
                             final short blocked) {
    this.USER_ID = USER_ID;
    this.USER_NAME = USER_NAME;
    this.PASSWORD = PASSWORD;
    this.USER_DESC = USER_DESC;
    this.PROFILE_ID = PROFILE_ID;
    this.LAST_PWD_DATE = LAST_PWD_DATE;
    this.blocked = blocked;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.IWUserConfigStruct {");
    _ret.append("\n");
    _ret.append("java.lang.String USER_ID=");
    _ret.append(USER_ID != null?'\"' + USER_ID + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String USER_NAME=");
    _ret.append(USER_NAME != null?'\"' + USER_NAME + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String PASSWORD=");
    _ret.append(PASSWORD != null?'\"' + PASSWORD + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String USER_DESC=");
    _ret.append(USER_DESC != null?'\"' + USER_DESC + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String PROFILE_ID=");
    _ret.append(PROFILE_ID != null?'\"' + PROFILE_ID + '\"':null);
    _ret.append(",\n");
    _ret.append("long LAST_PWD_DATE=");
    _ret.append(LAST_PWD_DATE);
    _ret.append(",\n");
    _ret.append("short blocked=");
    _ret.append(blocked);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.IWUserConfigStruct) {
      final itransport.IWUserConfigStruct obj = (itransport.IWUserConfigStruct)o;
      boolean res = true;
      do {
        res = this.USER_ID == obj.USER_ID ||
         (this.USER_ID != null && obj.USER_ID != null && this.USER_ID.equals(obj.USER_ID));
        if (!res) break;
        res = this.USER_NAME == obj.USER_NAME ||
         (this.USER_NAME != null && obj.USER_NAME != null && this.USER_NAME.equals(obj.USER_NAME));
        if (!res) break;
        res = this.PASSWORD == obj.PASSWORD ||
         (this.PASSWORD != null && obj.PASSWORD != null && this.PASSWORD.equals(obj.PASSWORD));
        if (!res) break;
        res = this.USER_DESC == obj.USER_DESC ||
         (this.USER_DESC != null && obj.USER_DESC != null && this.USER_DESC.equals(obj.USER_DESC));
        if (!res) break;
        res = this.PROFILE_ID == obj.PROFILE_ID ||
         (this.PROFILE_ID != null && obj.PROFILE_ID != null && this.PROFILE_ID.equals(obj.PROFILE_ID));
        if (!res) break;
        res = this.LAST_PWD_DATE == obj.LAST_PWD_DATE;
        if (!res) break;
        res = this.blocked == obj.blocked;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
