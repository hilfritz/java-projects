package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_st_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::T_SVMS
 * <li> <b>Repository Id</b> IDL:itransport/T_SVMS:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct T_SVMS {
  ...
};
 * </pre>
 */
public final class T_SVMS implements org.omg.CORBA.portable.IDLEntity {
  
  public int Expway_Code;
  
  public int Category_Label;
  
  public int Inhibition;
  
  public int Seq_No;
  
  public java.lang.String Page_Flag;
  
  public java.lang.String Page_Msg;
  
  public java.lang.String Flash_Mode;

  public T_SVMS () {
    Page_Flag = "";
    Page_Msg = "";
    Flash_Mode = "";
  }

  public T_SVMS (final int Expway_Code, 
                 final int Category_Label, 
                 final int Inhibition, 
                 final int Seq_No, 
                 final java.lang.String Page_Flag, 
                 final java.lang.String Page_Msg, 
                 final java.lang.String Flash_Mode) {
    this.Expway_Code = Expway_Code;
    this.Category_Label = Category_Label;
    this.Inhibition = Inhibition;
    this.Seq_No = Seq_No;
    this.Page_Flag = Page_Flag;
    this.Page_Msg = Page_Msg;
    this.Flash_Mode = Flash_Mode;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.T_SVMS {");
    _ret.append("\n");
    _ret.append("int Expway_Code=");
    _ret.append(Expway_Code);
    _ret.append(",\n");
    _ret.append("int Category_Label=");
    _ret.append(Category_Label);
    _ret.append(",\n");
    _ret.append("int Inhibition=");
    _ret.append(Inhibition);
    _ret.append(",\n");
    _ret.append("int Seq_No=");
    _ret.append(Seq_No);
    _ret.append(",\n");
    _ret.append("java.lang.String Page_Flag=");
    _ret.append(Page_Flag != null?'\"' + Page_Flag + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String Page_Msg=");
    _ret.append(Page_Msg != null?'\"' + Page_Msg + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String Flash_Mode=");
    _ret.append(Flash_Mode != null?'\"' + Flash_Mode + '\"':null);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.T_SVMS) {
      final itransport.T_SVMS obj = (itransport.T_SVMS)o;
      boolean res = true;
      do {
        res = this.Expway_Code == obj.Expway_Code;
        if (!res) break;
        res = this.Category_Label == obj.Category_Label;
        if (!res) break;
        res = this.Inhibition == obj.Inhibition;
        if (!res) break;
        res = this.Seq_No == obj.Seq_No;
        if (!res) break;
        res = this.Page_Flag == obj.Page_Flag ||
         (this.Page_Flag != null && obj.Page_Flag != null && this.Page_Flag.equals(obj.Page_Flag));
        if (!res) break;
        res = this.Page_Msg == obj.Page_Msg ||
         (this.Page_Msg != null && obj.Page_Msg != null && this.Page_Msg.equals(obj.Page_Msg));
        if (!res) break;
        res = this.Flash_Mode == obj.Flash_Mode ||
         (this.Flash_Mode != null && obj.Flash_Mode != null && this.Flash_Mode.equals(obj.Flash_Mode));
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
