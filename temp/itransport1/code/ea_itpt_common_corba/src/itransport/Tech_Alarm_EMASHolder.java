package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas2_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::Tech_Alarm_EMAS
 * <li> <b>Repository Id</b> IDL:itransport/Tech_Alarm_EMAS:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct Tech_Alarm_EMAS {
  ...
};
 * </pre>
 */
public final class Tech_Alarm_EMASHolder implements org.omg.CORBA.portable.Streamable {
public itransport.Tech_Alarm_EMAS value;

public Tech_Alarm_EMASHolder () {
}

public Tech_Alarm_EMASHolder (final itransport.Tech_Alarm_EMAS _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.Tech_Alarm_EMASHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.Tech_Alarm_EMASHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.Tech_Alarm_EMASHelper.type();
}
}
