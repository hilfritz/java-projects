package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IrObstacleTypeStruct
 * <li> <b>Repository Id</b> IDL:itransport/IrObstacleTypeStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IrObstacleTypeStruct {
  ...
};
 * </pre>
 */
public final class IrObstacleTypeStructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.IrObstacleTypeStruct value;

public IrObstacleTypeStructHolder () {
}

public IrObstacleTypeStructHolder (final itransport.IrObstacleTypeStruct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.IrObstacleTypeStructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.IrObstacleTypeStructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.IrObstacleTypeStructHelper.type();
}
}
