package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas2_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::T_ELS_Obstacle
 * <li> <b>Repository Id</b> IDL:itransport/T_ELS_Obstacle:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct T_ELS_Obstacle {
  ...
};
 * </pre>
 */
public final class T_ELS_Obstacle implements org.omg.CORBA.portable.IDLEntity {
  
  public int ELSID;
  
  public int ObjectType;
  
  public long RemovalDT;
  
  public java.lang.String Other;

  public T_ELS_Obstacle () {
    Other = "";
  }

  public T_ELS_Obstacle (final int ELSID, 
                         final int ObjectType, 
                         final long RemovalDT, 
                         final java.lang.String Other) {
    this.ELSID = ELSID;
    this.ObjectType = ObjectType;
    this.RemovalDT = RemovalDT;
    this.Other = Other;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.T_ELS_Obstacle {");
    _ret.append("\n");
    _ret.append("int ELSID=");
    _ret.append(ELSID);
    _ret.append(",\n");
    _ret.append("int ObjectType=");
    _ret.append(ObjectType);
    _ret.append(",\n");
    _ret.append("long RemovalDT=");
    _ret.append(RemovalDT);
    _ret.append(",\n");
    _ret.append("java.lang.String Other=");
    _ret.append(Other != null?'\"' + Other + '\"':null);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.T_ELS_Obstacle) {
      final itransport.T_ELS_Obstacle obj = (itransport.T_ELS_Obstacle)o;
      boolean res = true;
      do {
        res = this.ELSID == obj.ELSID;
        if (!res) break;
        res = this.ObjectType == obj.ObjectType;
        if (!res) break;
        res = this.RemovalDT == obj.RemovalDT;
        if (!res) break;
        res = this.Other == obj.Other ||
         (this.Other != null && obj.Other != null && this.Other.equals(obj.Other));
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
