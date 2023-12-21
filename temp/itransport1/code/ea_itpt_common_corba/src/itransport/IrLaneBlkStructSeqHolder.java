package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IrLaneBlkStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/IrLaneBlkStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.IrLaneBlkStruct&gt IrLaneBlkStructSeq;
 * </pre>
 */
public final class IrLaneBlkStructSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.IrLaneBlkStruct[] value;

public IrLaneBlkStructSeqHolder () {
}

public IrLaneBlkStructSeqHolder (final itransport.IrLaneBlkStruct[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.IrLaneBlkStructSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.IrLaneBlkStructSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.IrLaneBlkStructSeqHelper.type();
}
}
