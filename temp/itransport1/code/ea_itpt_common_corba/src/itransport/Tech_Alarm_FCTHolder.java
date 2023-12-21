package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_je3_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::Tech_Alarm_FCT
 * <li> <b>Repository Id</b> IDL:itransport/Tech_Alarm_FCT:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct Tech_Alarm_FCT {
  ...
};
 * </pre>
 */
public final class Tech_Alarm_FCTHolder implements org.omg.CORBA.portable.Streamable {
public itransport.Tech_Alarm_FCT value;

public Tech_Alarm_FCTHolder () {
}

public Tech_Alarm_FCTHolder (final itransport.Tech_Alarm_FCT _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.Tech_Alarm_FCTHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.Tech_Alarm_FCTHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.Tech_Alarm_FCTHelper.type();
}
}
