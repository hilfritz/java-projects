package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::Tech_Alarm_TTDThreshold
 * <li> <b>Repository Id</b> IDL:itransport/Tech_Alarm_TTDThreshold:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct Tech_Alarm_TTDThreshold {
  ...
};
 * </pre>
 */
public final class Tech_Alarm_TTDThresholdHolder implements org.omg.CORBA.portable.Streamable {
public itransport.Tech_Alarm_TTDThreshold value;

public Tech_Alarm_TTDThresholdHolder () {
}

public Tech_Alarm_TTDThresholdHolder (final itransport.Tech_Alarm_TTDThreshold _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.Tech_Alarm_TTDThresholdHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.Tech_Alarm_TTDThresholdHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.Tech_Alarm_TTDThresholdHelper.type();
}
}
