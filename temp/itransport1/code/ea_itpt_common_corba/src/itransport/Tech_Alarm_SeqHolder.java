package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::Tech_Alarm_Seq
 * <li> <b>Repository Id</b> IDL:itransport/Tech_Alarm_Seq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.Tech_Alarm&gt Tech_Alarm_Seq;
 * </pre>
 */
public final class Tech_Alarm_SeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.Tech_Alarm[] value;

public Tech_Alarm_SeqHolder () {
}

public Tech_Alarm_SeqHolder (final itransport.Tech_Alarm[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.Tech_Alarm_SeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.Tech_Alarm_SeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.Tech_Alarm_SeqHelper.type();
}
}
