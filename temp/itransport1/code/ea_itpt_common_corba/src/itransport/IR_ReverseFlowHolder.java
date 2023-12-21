package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IR_ReverseFlow
 * <li> <b>Repository Id</b> IDL:itransport/IR_ReverseFlow:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IR_ReverseFlow {
  ...
};
 * </pre>
 */
public final class IR_ReverseFlowHolder implements org.omg.CORBA.portable.Streamable {
public itransport.IR_ReverseFlow value;

public IR_ReverseFlowHolder () {
}

public IR_ReverseFlowHolder (final itransport.IR_ReverseFlow _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.IR_ReverseFlowHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.IR_ReverseFlowHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.IR_ReverseFlowHelper.type();
}
}
