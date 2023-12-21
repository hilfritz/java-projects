package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::Tech_Alarm_GLIDE
 * <li> <b>Repository Id</b> IDL:itransport/Tech_Alarm_GLIDE:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct Tech_Alarm_GLIDE {
  ...
};
 * </pre>
 */
public final class Tech_Alarm_GLIDEHolder implements org.omg.CORBA.portable.Streamable {
public itransport.Tech_Alarm_GLIDE value;

public Tech_Alarm_GLIDEHolder () {
}

public Tech_Alarm_GLIDEHolder (final itransport.Tech_Alarm_GLIDE _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.Tech_Alarm_GLIDEHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.Tech_Alarm_GLIDEHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.Tech_Alarm_GLIDEHelper.type();
}
}
