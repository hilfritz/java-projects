package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "C:/Users/tphang/Documents/itpt_workspace/OIM_main/ea_itpt_main/itpt_common_corba/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::structroadworkrealcoord
 * <li> <b>Repository Id</b> IDL:itransport/structroadworkrealcoord:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct structroadworkrealcoord {
  ...
};
 * </pre>
 */
public final class structroadworkrealcoord implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String id;
  
  public java.lang.String event_log_sheet;
  
  public java.lang.String seq;
  
  public java.lang.String xcoord;
  
  public java.lang.String ycoord;
  
  public java.lang.String length;

  public structroadworkrealcoord () {
    id = "";
    event_log_sheet = "";
    seq = "";
    xcoord = "";
    ycoord = "";
    length = "";
  }

  public structroadworkrealcoord (final java.lang.String id, 
                                  final java.lang.String event_log_sheet, 
                                  final java.lang.String seq, 
                                  final java.lang.String xcoord, 
                                  final java.lang.String ycoord, 
                                  final java.lang.String length) {
    this.id = id;
    this.event_log_sheet = event_log_sheet;
    this.seq = seq;
    this.xcoord = xcoord;
    this.ycoord = ycoord;
    this.length = length;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.structroadworkrealcoord {");
    _ret.append("\n");
    _ret.append("java.lang.String id=");
    _ret.append(id != null?'\"' + id + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String event_log_sheet=");
    _ret.append(event_log_sheet != null?'\"' + event_log_sheet + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String seq=");
    _ret.append(seq != null?'\"' + seq + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String xcoord=");
    _ret.append(xcoord != null?'\"' + xcoord + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String ycoord=");
    _ret.append(ycoord != null?'\"' + ycoord + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String length=");
    _ret.append(length != null?'\"' + length + '\"':null);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.structroadworkrealcoord) {
      final itransport.structroadworkrealcoord obj = (itransport.structroadworkrealcoord)o;
      boolean res = true;
      do {
        res = this.id == obj.id ||
         (this.id != null && obj.id != null && this.id.equals(obj.id));
        if (!res) break;
        res = this.event_log_sheet == obj.event_log_sheet ||
         (this.event_log_sheet != null && obj.event_log_sheet != null && this.event_log_sheet.equals(obj.event_log_sheet));
        if (!res) break;
        res = this.seq == obj.seq ||
         (this.seq != null && obj.seq != null && this.seq.equals(obj.seq));
        if (!res) break;
        res = this.xcoord == obj.xcoord ||
         (this.xcoord != null && obj.xcoord != null && this.xcoord.equals(obj.xcoord));
        if (!res) break;
        res = this.ycoord == obj.ycoord ||
         (this.ycoord != null && obj.ycoord != null && this.ycoord.equals(obj.ycoord));
        if (!res) break;
        res = this.length == obj.length ||
         (this.length != null && obj.length != null && this.length.equals(obj.length));
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
