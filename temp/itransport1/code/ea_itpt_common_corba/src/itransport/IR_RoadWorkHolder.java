package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IR_RoadWork
 * <li> <b>Repository Id</b> IDL:itransport/IR_RoadWork:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IR_RoadWork {
  ...
};
 * </pre>
 */
public final class IR_RoadWorkHolder implements org.omg.CORBA.portable.Streamable {
public itransport.IR_RoadWork value;

public IR_RoadWorkHolder () {
}

public IR_RoadWorkHolder (final itransport.IR_RoadWork _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.IR_RoadWorkHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.IR_RoadWorkHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.IR_RoadWorkHelper.type();
}
}
