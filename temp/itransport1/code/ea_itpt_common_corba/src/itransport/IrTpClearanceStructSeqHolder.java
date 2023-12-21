package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IrTpClearanceStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/IrTpClearanceStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.IrTpClearanceStruct&gt IrTpClearanceStructSeq;
 * </pre>
 */
public final class IrTpClearanceStructSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.IrTpClearanceStruct[] value;

public IrTpClearanceStructSeqHolder () {
}

public IrTpClearanceStructSeqHolder (final itransport.IrTpClearanceStruct[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.IrTpClearanceStructSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.IrTpClearanceStructSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.IrTpClearanceStructSeqHelper.type();
}
}
