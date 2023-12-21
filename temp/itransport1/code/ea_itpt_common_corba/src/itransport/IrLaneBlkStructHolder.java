package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IrLaneBlkStruct
 * <li> <b>Repository Id</b> IDL:itransport/IrLaneBlkStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IrLaneBlkStruct {
  ...
};
 * </pre>
 */
public final class IrLaneBlkStructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.IrLaneBlkStruct value;

public IrLaneBlkStructHolder () {
}

public IrLaneBlkStructHolder (final itransport.IrLaneBlkStruct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.IrLaneBlkStructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.IrLaneBlkStructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.IrLaneBlkStructHelper.type();
}
}
