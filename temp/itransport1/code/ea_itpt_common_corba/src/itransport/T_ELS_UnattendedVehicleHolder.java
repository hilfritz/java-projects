package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas2_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::T_ELS_UnattendedVehicle
 * <li> <b>Repository Id</b> IDL:itransport/T_ELS_UnattendedVehicle:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct T_ELS_UnattendedVehicle {
  ...
};
 * </pre>
 */
public final class T_ELS_UnattendedVehicleHolder implements org.omg.CORBA.portable.Streamable {
public itransport.T_ELS_UnattendedVehicle value;

public T_ELS_UnattendedVehicleHolder () {
}

public T_ELS_UnattendedVehicleHolder (final itransport.T_ELS_UnattendedVehicle _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.T_ELS_UnattendedVehicleHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.T_ELS_UnattendedVehicleHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.T_ELS_UnattendedVehicleHelper.type();
}
}
