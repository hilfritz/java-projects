package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::UMH_LaborCode
 * <li> <b>Repository Id</b> IDL:itransport/UMH_LaborCode:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct UMH_LaborCode {
  ...
};
 * </pre>
 */
public final class UMH_LaborCode implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String Labor_Code;
  
  public java.lang.String Name;

  public UMH_LaborCode () {
    Labor_Code = "";
    Name = "";
  }

  public UMH_LaborCode (final java.lang.String Labor_Code, 
                        final java.lang.String Name) {
    this.Labor_Code = Labor_Code;
    this.Name = Name;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.UMH_LaborCode {");
    _ret.append("\n");
    _ret.append("java.lang.String Labor_Code=");
    _ret.append(Labor_Code != null?'\"' + Labor_Code + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String Name=");
    _ret.append(Name != null?'\"' + Name + '\"':null);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.UMH_LaborCode) {
      final itransport.UMH_LaborCode obj = (itransport.UMH_LaborCode)o;
      boolean res = true;
      do {
        res = this.Labor_Code == obj.Labor_Code ||
         (this.Labor_Code != null && obj.Labor_Code != null && this.Labor_Code.equals(obj.Labor_Code));
        if (!res) break;
        res = this.Name == obj.Name ||
         (this.Name != null && obj.Name != null && this.Name.equals(obj.Name));
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
