package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_st_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::Tech_Alarm_ST
 * <li> <b>Repository Id</b> IDL:itransport/Tech_Alarm_ST:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct Tech_Alarm_ST {
  ...
};
 * </pre>
 */
public final class Tech_Alarm_STHolder implements org.omg.CORBA.portable.Streamable {
public itransport.Tech_Alarm_ST value;

public Tech_Alarm_STHolder () {
}

public Tech_Alarm_STHolder (final itransport.Tech_Alarm_ST _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.Tech_Alarm_STHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.Tech_Alarm_STHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.Tech_Alarm_STHelper.type();
}
}
