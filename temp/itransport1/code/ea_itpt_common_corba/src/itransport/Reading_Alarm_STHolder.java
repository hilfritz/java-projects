package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_st_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::Reading_Alarm_ST
 * <li> <b>Repository Id</b> IDL:itransport/Reading_Alarm_ST:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct Reading_Alarm_ST {
  ...
};
 * </pre>
 */
public final class Reading_Alarm_STHolder implements org.omg.CORBA.portable.Streamable {
public itransport.Reading_Alarm_ST value;

public Reading_Alarm_STHolder () {
}

public Reading_Alarm_STHolder (final itransport.Reading_Alarm_ST _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.Reading_Alarm_STHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.Reading_Alarm_STHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.Reading_Alarm_STHelper.type();
}
}
