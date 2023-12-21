package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::UMH_SignalInv
 * <li> <b>Repository Id</b> IDL:itransport/UMH_SignalInv:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct UMH_SignalInv {
  ...
};
 * </pre>
 */
public final class UMH_SignalInv implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String Traffic_Signal_ID;
  
  public java.lang.String Temp_Road_Name;
  
  public java.lang.String Signalization_Type;
  
  public java.lang.String System_Type;

  public UMH_SignalInv () {
    Traffic_Signal_ID = "";
    Temp_Road_Name = "";
    Signalization_Type = "";
    System_Type = "";
  }

  public UMH_SignalInv (final java.lang.String Traffic_Signal_ID, 
                        final java.lang.String Temp_Road_Name, 
                        final java.lang.String Signalization_Type, 
                        final java.lang.String System_Type) {
    this.Traffic_Signal_ID = Traffic_Signal_ID;
    this.Temp_Road_Name = Temp_Road_Name;
    this.Signalization_Type = Signalization_Type;
    this.System_Type = System_Type;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.UMH_SignalInv {");
    _ret.append("\n");
    _ret.append("java.lang.String Traffic_Signal_ID=");
    _ret.append(Traffic_Signal_ID != null?'\"' + Traffic_Signal_ID + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String Temp_Road_Name=");
    _ret.append(Temp_Road_Name != null?'\"' + Temp_Road_Name + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String Signalization_Type=");
    _ret.append(Signalization_Type != null?'\"' + Signalization_Type + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String System_Type=");
    _ret.append(System_Type != null?'\"' + System_Type + '\"':null);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.UMH_SignalInv) {
      final itransport.UMH_SignalInv obj = (itransport.UMH_SignalInv)o;
      boolean res = true;
      do {
        res = this.Traffic_Signal_ID == obj.Traffic_Signal_ID ||
         (this.Traffic_Signal_ID != null && obj.Traffic_Signal_ID != null && this.Traffic_Signal_ID.equals(obj.Traffic_Signal_ID));
        if (!res) break;
        res = this.Temp_Road_Name == obj.Temp_Road_Name ||
         (this.Temp_Road_Name != null && obj.Temp_Road_Name != null && this.Temp_Road_Name.equals(obj.Temp_Road_Name));
        if (!res) break;
        res = this.Signalization_Type == obj.Signalization_Type ||
         (this.Signalization_Type != null && obj.Signalization_Type != null && this.Signalization_Type.equals(obj.Signalization_Type));
        if (!res) break;
        res = this.System_Type == obj.System_Type ||
         (this.System_Type != null && obj.System_Type != null && this.System_Type.equals(obj.System_Type));
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
