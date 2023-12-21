package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/ts_oie_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::TS_Alarm
 * <li> <b>Repository Id</b> IDL:itransport/TS_Alarm:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct TS_Alarm {
  ...
};
 * </pre>
 */
public final class TS_AlarmHolder implements org.omg.CORBA.portable.Streamable {
public itransport.TS_Alarm value;

public TS_AlarmHolder () {
}

public TS_AlarmHolder (final itransport.TS_Alarm _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.TS_AlarmHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.TS_AlarmHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.TS_AlarmHelper.type();
}
}
