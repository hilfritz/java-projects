package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IrTemApStatusStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/IrTemApStatusStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.IrTemApStatusStruct&gt IrTemApStatusStructSeq;
 * </pre>
 */
public final class IrTemApStatusStructSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.IrTemApStatusStruct[] value;

public IrTemApStatusStructSeqHolder () {
}

public IrTemApStatusStructSeqHolder (final itransport.IrTemApStatusStruct[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.IrTemApStatusStructSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.IrTemApStatusStructSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.IrTemApStatusStructSeqHelper.type();
}
}
