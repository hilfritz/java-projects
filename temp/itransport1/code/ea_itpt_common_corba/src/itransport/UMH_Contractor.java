package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::UMH_Contractor
 * <li> <b>Repository Id</b> IDL:itransport/UMH_Contractor:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct UMH_Contractor {
  ...
};
 * </pre>
 */
public final class UMH_Contractor implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String Contractor_ID;
  
  public java.lang.String Company_Name;
  
  public java.lang.String Tel_No;
  
  public java.lang.String Fax_No;

  public UMH_Contractor () {
    Contractor_ID = "";
    Company_Name = "";
    Tel_No = "";
    Fax_No = "";
  }

  public UMH_Contractor (final java.lang.String Contractor_ID, 
                         final java.lang.String Company_Name, 
                         final java.lang.String Tel_No, 
                         final java.lang.String Fax_No) {
    this.Contractor_ID = Contractor_ID;
    this.Company_Name = Company_Name;
    this.Tel_No = Tel_No;
    this.Fax_No = Fax_No;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.UMH_Contractor {");
    _ret.append("\n");
    _ret.append("java.lang.String Contractor_ID=");
    _ret.append(Contractor_ID != null?'\"' + Contractor_ID + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String Company_Name=");
    _ret.append(Company_Name != null?'\"' + Company_Name + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String Tel_No=");
    _ret.append(Tel_No != null?'\"' + Tel_No + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String Fax_No=");
    _ret.append(Fax_No != null?'\"' + Fax_No + '\"':null);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.UMH_Contractor) {
      final itransport.UMH_Contractor obj = (itransport.UMH_Contractor)o;
      boolean res = true;
      do {
        res = this.Contractor_ID == obj.Contractor_ID ||
         (this.Contractor_ID != null && obj.Contractor_ID != null && this.Contractor_ID.equals(obj.Contractor_ID));
        if (!res) break;
        res = this.Company_Name == obj.Company_Name ||
         (this.Company_Name != null && obj.Company_Name != null && this.Company_Name.equals(obj.Company_Name));
        if (!res) break;
        res = this.Tel_No == obj.Tel_No ||
         (this.Tel_No != null && obj.Tel_No != null && this.Tel_No.equals(obj.Tel_No));
        if (!res) break;
        res = this.Fax_No == obj.Fax_No ||
         (this.Fax_No != null && obj.Fax_No != null && this.Fax_No.equals(obj.Fax_No));
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
