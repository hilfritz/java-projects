package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IrLocCodeStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/IrLocCodeStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.IrLocCodeStruct&gt IrLocCodeStructSeq;
 * </pre>
 */
public final class IrLocCodeStructSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.IrLocCodeStruct[] value;

public IrLocCodeStructSeqHolder () {
}

public IrLocCodeStructSeqHolder (final itransport.IrLocCodeStruct[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.IrLocCodeStructSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.IrLocCodeStructSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.IrLocCodeStructSeqHelper.type();
}
}
