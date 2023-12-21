package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IR_PlantFailure
 * <li> <b>Repository Id</b> IDL:itransport/IR_PlantFailure:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IR_PlantFailure {
  ...
};
 * </pre>
 */
public final class IR_PlantFailureHolder implements org.omg.CORBA.portable.Streamable {
public itransport.IR_PlantFailure value;

public IR_PlantFailureHolder () {
}

public IR_PlantFailureHolder (final itransport.IR_PlantFailure _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.IR_PlantFailureHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.IR_PlantFailureHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.IR_PlantFailureHelper.type();
}
}
