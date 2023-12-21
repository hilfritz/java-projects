package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::LineTextData
 * <li> <b>Repository Id</b> IDL:itransport/LineTextData:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct LineTextData {
  ...
};
 * </pre>
 */
public final class LineTextData implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String colorMsg;
  
  public java.lang.String textMsg;

  public LineTextData () {
    colorMsg = "";
    textMsg = "";
  }

  public LineTextData (final java.lang.String colorMsg, 
                       final java.lang.String textMsg) {
    this.colorMsg = colorMsg;
    this.textMsg = textMsg;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.LineTextData {");
    _ret.append("\n");
    _ret.append("java.lang.String colorMsg=");
    _ret.append(colorMsg != null?'\"' + colorMsg + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String textMsg=");
    _ret.append(textMsg != null?'\"' + textMsg + '\"':null);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.LineTextData) {
      final itransport.LineTextData obj = (itransport.LineTextData)o;
      boolean res = true;
      do {
        res = this.colorMsg == obj.colorMsg ||
         (this.colorMsg != null && obj.colorMsg != null && this.colorMsg.equals(obj.colorMsg));
        if (!res) break;
        res = this.textMsg == obj.textMsg ||
         (this.textMsg != null && obj.textMsg != null && this.textMsg.equals(obj.textMsg));
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
