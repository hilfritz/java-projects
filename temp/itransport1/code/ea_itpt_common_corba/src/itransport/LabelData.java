package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::LabelData
 * <li> <b>Repository Id</b> IDL:itransport/LabelData:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct LabelData {
  ...
};
 * </pre>
 */
public final class LabelData implements org.omg.CORBA.portable.IDLEntity {
  
  public short labeID;
  
  public java.lang.String labelDesc;
  
  public short displaySeq;

  public LabelData () {
    labelDesc = "";
  }

  public LabelData (final short labeID, 
                    final java.lang.String labelDesc, 
                    final short displaySeq) {
    this.labeID = labeID;
    this.labelDesc = labelDesc;
    this.displaySeq = displaySeq;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.LabelData {");
    _ret.append("\n");
    _ret.append("short labeID=");
    _ret.append(labeID);
    _ret.append(",\n");
    _ret.append("java.lang.String labelDesc=");
    _ret.append(labelDesc != null?'\"' + labelDesc + '\"':null);
    _ret.append(",\n");
    _ret.append("short displaySeq=");
    _ret.append(displaySeq);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.LabelData) {
      final itransport.LabelData obj = (itransport.LabelData)o;
      boolean res = true;
      do {
        res = this.labeID == obj.labeID;
        if (!res) break;
        res = this.labelDesc == obj.labelDesc ||
         (this.labelDesc != null && obj.labelDesc != null && this.labelDesc.equals(obj.labelDesc));
        if (!res) break;
        res = this.displaySeq == obj.displaySeq;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
