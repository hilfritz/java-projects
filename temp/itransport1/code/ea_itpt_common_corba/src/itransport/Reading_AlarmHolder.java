package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::Reading_Alarm
 * <li> <b>Repository Id</b> IDL:itransport/Reading_Alarm:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct Reading_Alarm {
  ...
};
 * </pre>
 */
public final class Reading_AlarmHolder implements org.omg.CORBA.portable.Streamable {
public itransport.Reading_Alarm value;

public Reading_AlarmHolder () {
}

public Reading_AlarmHolder (final itransport.Reading_Alarm _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.Reading_AlarmHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.Reading_AlarmHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.Reading_AlarmHelper.type();
}
}
