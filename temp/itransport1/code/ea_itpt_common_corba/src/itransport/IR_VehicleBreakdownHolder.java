package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IR_VehicleBreakdown
 * <li> <b>Repository Id</b> IDL:itransport/IR_VehicleBreakdown:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IR_VehicleBreakdown {
  ...
};
 * </pre>
 */
public final class IR_VehicleBreakdownHolder implements org.omg.CORBA.portable.Streamable {
public itransport.IR_VehicleBreakdown value;

public IR_VehicleBreakdownHolder () {
}

public IR_VehicleBreakdownHolder (final itransport.IR_VehicleBreakdown _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.IR_VehicleBreakdownHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.IR_VehicleBreakdownHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.IR_VehicleBreakdownHelper.type();
}
}
