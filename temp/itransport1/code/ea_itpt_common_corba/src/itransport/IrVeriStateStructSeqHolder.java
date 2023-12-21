package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IrVeriStateStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/IrVeriStateStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.IrVeriStateStruct&gt IrVeriStateStructSeq;
 * </pre>
 */
public final class IrVeriStateStructSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.IrVeriStateStruct[] value;

public IrVeriStateStructSeqHolder () {
}

public IrVeriStateStructSeqHolder (final itransport.IrVeriStateStruct[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.IrVeriStateStructSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.IrVeriStateStructSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.IrVeriStateStructSeqHelper.type();
}
}
