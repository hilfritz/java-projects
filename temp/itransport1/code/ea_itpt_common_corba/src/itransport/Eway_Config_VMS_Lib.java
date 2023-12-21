package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::Eway_Config_VMS_Lib
 * <li> <b>Repository Id</b> IDL:itransport/Eway_Config_VMS_Lib:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct Eway_Config_VMS_Lib {
  ...
};
 * </pre>
 */
public final class Eway_Config_VMS_Lib implements org.omg.CORBA.portable.IDLEntity {
  
  public int eway_code;
  
  public java.lang.String eway_lab;

  public Eway_Config_VMS_Lib () {
    eway_lab = "";
  }

  public Eway_Config_VMS_Lib (final int eway_code, 
                              final java.lang.String eway_lab) {
    this.eway_code = eway_code;
    this.eway_lab = eway_lab;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.Eway_Config_VMS_Lib {");
    _ret.append("\n");
    _ret.append("int eway_code=");
    _ret.append(eway_code);
    _ret.append(",\n");
    _ret.append("java.lang.String eway_lab=");
    _ret.append(eway_lab != null?'\"' + eway_lab + '\"':null);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.Eway_Config_VMS_Lib) {
      final itransport.Eway_Config_VMS_Lib obj = (itransport.Eway_Config_VMS_Lib)o;
      boolean res = true;
      do {
        res = this.eway_code == obj.eway_code;
        if (!res) break;
        res = this.eway_lab == obj.eway_lab ||
         (this.eway_lab != null && obj.eway_lab != null && this.eway_lab.equals(obj.eway_lab));
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
