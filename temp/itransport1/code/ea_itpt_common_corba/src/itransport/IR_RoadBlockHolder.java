package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IR_RoadBlock
 * <li> <b>Repository Id</b> IDL:itransport/IR_RoadBlock:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IR_RoadBlock {
  ...
};
 * </pre>
 */
public final class IR_RoadBlockHolder implements org.omg.CORBA.portable.Streamable {
public itransport.IR_RoadBlock value;

public IR_RoadBlockHolder () {
}

public IR_RoadBlockHolder (final itransport.IR_RoadBlock _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.IR_RoadBlockHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.IR_RoadBlockHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.IR_RoadBlockHelper.type();
}
}
