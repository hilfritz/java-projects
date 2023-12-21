package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IR_Obstacle
 * <li> <b>Repository Id</b> IDL:itransport/IR_Obstacle:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IR_Obstacle {
  ...
};
 * </pre>
 */
public final class IR_ObstacleHolder implements org.omg.CORBA.portable.Streamable {
public itransport.IR_Obstacle value;

public IR_ObstacleHolder () {
}

public IR_ObstacleHolder (final itransport.IR_Obstacle _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.IR_ObstacleHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.IR_ObstacleHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.IR_ObstacleHelper.type();
}
}
