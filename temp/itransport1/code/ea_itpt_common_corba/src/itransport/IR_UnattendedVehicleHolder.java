package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IR_UnattendedVehicle
 * <li> <b>Repository Id</b> IDL:itransport/IR_UnattendedVehicle:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IR_UnattendedVehicle {
  ...
};
 * </pre>
 */
public final class IR_UnattendedVehicleHolder implements org.omg.CORBA.portable.Streamable {
public itransport.IR_UnattendedVehicle value;

public IR_UnattendedVehicleHolder () {
}

public IR_UnattendedVehicleHolder (final itransport.IR_UnattendedVehicle _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.IR_UnattendedVehicleHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.IR_UnattendedVehicleHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.IR_UnattendedVehicleHelper.type();
}
}
