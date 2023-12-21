package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IR_Accident
 * <li> <b>Repository Id</b> IDL:itransport/IR_Accident:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IR_Accident {
  ...
};
 * </pre>
 */
public final class IR_AccidentHolder implements org.omg.CORBA.portable.Streamable {
public itransport.IR_Accident value;

public IR_AccidentHolder () {
}

public IR_AccidentHolder (final itransport.IR_Accident _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.IR_AccidentHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.IR_AccidentHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.IR_AccidentHelper.type();
}
}
