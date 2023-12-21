package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::LSW_Status
 * <li> <b>Repository Id</b> IDL:itransport/LSW_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct LSW_Status {
  ...
};
 * </pre>
 */
public final class LSW_Status implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String stat;
  
  public int Dim_Enable;
  
  public int Dim_Level;
  
  public short Tagging;
  
  public java.lang.String comments;

  public LSW_Status () {
    stat = "";
    comments = "";
  }

  public LSW_Status (final java.lang.String stat, 
                     final int Dim_Enable, 
                     final int Dim_Level, 
                     final short Tagging, 
                     final java.lang.String comments) {
    this.stat = stat;
    this.Dim_Enable = Dim_Enable;
    this.Dim_Level = Dim_Level;
    this.Tagging = Tagging;
    this.comments = comments;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.LSW_Status {");
    _ret.append("\n");
    _ret.append("java.lang.String stat=");
    _ret.append(stat != null?'\"' + stat + '\"':null);
    _ret.append(",\n");
    _ret.append("int Dim_Enable=");
    _ret.append(Dim_Enable);
    _ret.append(",\n");
    _ret.append("int Dim_Level=");
    _ret.append(Dim_Level);
    _ret.append(",\n");
    _ret.append("short Tagging=");
    _ret.append(Tagging);
    _ret.append(",\n");
    _ret.append("java.lang.String comments=");
    _ret.append(comments != null?'\"' + comments + '\"':null);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.LSW_Status) {
      final itransport.LSW_Status obj = (itransport.LSW_Status)o;
      boolean res = true;
      do {
        res = this.stat == obj.stat ||
         (this.stat != null && obj.stat != null && this.stat.equals(obj.stat));
        if (!res) break;
        res = this.Dim_Enable == obj.Dim_Enable;
        if (!res) break;
        res = this.Dim_Level == obj.Dim_Level;
        if (!res) break;
        res = this.Tagging == obj.Tagging;
        if (!res) break;
        res = this.comments == obj.comments ||
         (this.comments != null && obj.comments != null && this.comments.equals(obj.comments));
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
