package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IrExitStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/IrExitStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.IrExitStruct&gt IrExitStructSeq;
 * </pre>
 */
public final class IrExitStructSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.IrExitStruct[] value;

public IrExitStructSeqHolder () {
}

public IrExitStructSeqHolder (final itransport.IrExitStruct[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.IrExitStructSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.IrExitStructSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.IrExitStructSeqHelper.type();
}
}
