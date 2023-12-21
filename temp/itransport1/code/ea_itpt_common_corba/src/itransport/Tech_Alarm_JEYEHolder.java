package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_je3_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::Tech_Alarm_JEYE
 * <li> <b>Repository Id</b> IDL:itransport/Tech_Alarm_JEYE:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct Tech_Alarm_JEYE {
  ...
};
 * </pre>
 */
public final class Tech_Alarm_JEYEHolder implements org.omg.CORBA.portable.Streamable {
public itransport.Tech_Alarm_JEYE value;

public Tech_Alarm_JEYEHolder () {
}

public Tech_Alarm_JEYEHolder (final itransport.Tech_Alarm_JEYE _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.Tech_Alarm_JEYEHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.Tech_Alarm_JEYEHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.Tech_Alarm_JEYEHelper.type();
}
}
