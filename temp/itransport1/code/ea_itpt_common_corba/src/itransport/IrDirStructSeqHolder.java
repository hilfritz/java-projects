package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IrDirStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/IrDirStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.IrDirStruct&gt IrDirStructSeq;
 * </pre>
 */
public final class IrDirStructSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.IrDirStruct[] value;

public IrDirStructSeqHolder () {
}

public IrDirStructSeqHolder (final itransport.IrDirStruct[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.IrDirStructSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.IrDirStructSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.IrDirStructSeqHelper.type();
}
}
