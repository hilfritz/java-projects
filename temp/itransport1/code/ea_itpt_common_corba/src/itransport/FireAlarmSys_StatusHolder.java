package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::FireAlarmSys_Status
 * <li> <b>Repository Id</b> IDL:itransport/FireAlarmSys_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct FireAlarmSys_Status {
  ...
};
 * </pre>
 */
public final class FireAlarmSys_StatusHolder implements org.omg.CORBA.portable.Streamable {
public itransport.FireAlarmSys_Status value;

public FireAlarmSys_StatusHolder () {
}

public FireAlarmSys_StatusHolder (final itransport.FireAlarmSys_Status _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.FireAlarmSys_StatusHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.FireAlarmSys_StatusHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.FireAlarmSys_StatusHelper.type();
}
}
