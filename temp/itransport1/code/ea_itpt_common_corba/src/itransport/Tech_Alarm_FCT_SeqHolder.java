package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_je3_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::Tech_Alarm_FCT_Seq
 * <li> <b>Repository Id</b> IDL:itransport/Tech_Alarm_FCT_Seq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.Tech_Alarm_FCT&gt Tech_Alarm_FCT_Seq;
 * </pre>
 */
public final class Tech_Alarm_FCT_SeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.Tech_Alarm_FCT[] value;

public Tech_Alarm_FCT_SeqHolder () {
}

public Tech_Alarm_FCT_SeqHolder (final itransport.Tech_Alarm_FCT[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.Tech_Alarm_FCT_SeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.Tech_Alarm_FCT_SeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.Tech_Alarm_FCT_SeqHelper.type();
}
}
