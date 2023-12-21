package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::RBBI_Status_ST
 * <li> <b>Repository Id</b> IDL:itransport/RBBI_Status_ST:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct RBBI_Status_ST {
  ...
};
 * </pre>
 */
public final class RBBI_Status_ST implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String alarm;
  
  public java.lang.String msg_id1;
  
  public java.lang.String msg_id2;
  
  public java.lang.String msg_id3;
  
  public java.lang.String msg_id4;
  
  public java.lang.String channel_id1;
  
  public java.lang.String channel_id2;
  
  public java.lang.String channel_id3;
  
  public java.lang.String channel_id4;
  
  public short tagging;
  
  public java.lang.String comments;

  public RBBI_Status_ST () {
    alarm = "";
    msg_id1 = "";
    msg_id2 = "";
    msg_id3 = "";
    msg_id4 = "";
    channel_id1 = "";
    channel_id2 = "";
    channel_id3 = "";
    channel_id4 = "";
    comments = "";
  }

  public RBBI_Status_ST (final java.lang.String alarm, 
                         final java.lang.String msg_id1, 
                         final java.lang.String msg_id2, 
                         final java.lang.String msg_id3, 
                         final java.lang.String msg_id4, 
                         final java.lang.String channel_id1, 
                         final java.lang.String channel_id2, 
                         final java.lang.String channel_id3, 
                         final java.lang.String channel_id4, 
                         final short tagging, 
                         final java.lang.String comments) {
    this.alarm = alarm;
    this.msg_id1 = msg_id1;
    this.msg_id2 = msg_id2;
    this.msg_id3 = msg_id3;
    this.msg_id4 = msg_id4;
    this.channel_id1 = channel_id1;
    this.channel_id2 = channel_id2;
    this.channel_id3 = channel_id3;
    this.channel_id4 = channel_id4;
    this.tagging = tagging;
    this.comments = comments;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.RBBI_Status_ST {");
    _ret.append("\n");
    _ret.append("java.lang.String alarm=");
    _ret.append(alarm != null?'\"' + alarm + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String msg_id1=");
    _ret.append(msg_id1 != null?'\"' + msg_id1 + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String msg_id2=");
    _ret.append(msg_id2 != null?'\"' + msg_id2 + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String msg_id3=");
    _ret.append(msg_id3 != null?'\"' + msg_id3 + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String msg_id4=");
    _ret.append(msg_id4 != null?'\"' + msg_id4 + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String channel_id1=");
    _ret.append(channel_id1 != null?'\"' + channel_id1 + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String channel_id2=");
    _ret.append(channel_id2 != null?'\"' + channel_id2 + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String channel_id3=");
    _ret.append(channel_id3 != null?'\"' + channel_id3 + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String channel_id4=");
    _ret.append(channel_id4 != null?'\"' + channel_id4 + '\"':null);
    _ret.append(",\n");
    _ret.append("short tagging=");
    _ret.append(tagging);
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

    if (o instanceof itransport.RBBI_Status_ST) {
      final itransport.RBBI_Status_ST obj = (itransport.RBBI_Status_ST)o;
      boolean res = true;
      do {
        res = this.alarm == obj.alarm ||
         (this.alarm != null && obj.alarm != null && this.alarm.equals(obj.alarm));
        if (!res) break;
        res = this.msg_id1 == obj.msg_id1 ||
         (this.msg_id1 != null && obj.msg_id1 != null && this.msg_id1.equals(obj.msg_id1));
        if (!res) break;
        res = this.msg_id2 == obj.msg_id2 ||
         (this.msg_id2 != null && obj.msg_id2 != null && this.msg_id2.equals(obj.msg_id2));
        if (!res) break;
        res = this.msg_id3 == obj.msg_id3 ||
         (this.msg_id3 != null && obj.msg_id3 != null && this.msg_id3.equals(obj.msg_id3));
        if (!res) break;
        res = this.msg_id4 == obj.msg_id4 ||
         (this.msg_id4 != null && obj.msg_id4 != null && this.msg_id4.equals(obj.msg_id4));
        if (!res) break;
        res = this.channel_id1 == obj.channel_id1 ||
         (this.channel_id1 != null && obj.channel_id1 != null && this.channel_id1.equals(obj.channel_id1));
        if (!res) break;
        res = this.channel_id2 == obj.channel_id2 ||
         (this.channel_id2 != null && obj.channel_id2 != null && this.channel_id2.equals(obj.channel_id2));
        if (!res) break;
        res = this.channel_id3 == obj.channel_id3 ||
         (this.channel_id3 != null && obj.channel_id3 != null && this.channel_id3.equals(obj.channel_id3));
        if (!res) break;
        res = this.channel_id4 == obj.channel_id4 ||
         (this.channel_id4 != null && obj.channel_id4 != null && this.channel_id4.equals(obj.channel_id4));
        if (!res) break;
        res = this.tagging == obj.tagging;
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
