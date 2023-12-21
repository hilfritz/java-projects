package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IrObstacleTypeStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/IrObstacleTypeStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.IrObstacleTypeStruct&gt IrObstacleTypeStructSeq;
 * </pre>
 */
public final class IrObstacleTypeStructSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.IrObstacleTypeStruct[] value;

public IrObstacleTypeStructSeqHolder () {
}

public IrObstacleTypeStructSeqHolder (final itransport.IrObstacleTypeStruct[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.IrObstacleTypeStructSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.IrObstacleTypeStructSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.IrObstacleTypeStructSeqHelper.type();
}
}
