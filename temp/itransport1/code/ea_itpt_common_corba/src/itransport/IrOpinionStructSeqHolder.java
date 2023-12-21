package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IrOpinionStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/IrOpinionStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.IrOpinionStruct&gt IrOpinionStructSeq;
 * </pre>
 */
public final class IrOpinionStructSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.IrOpinionStruct[] value;

public IrOpinionStructSeqHolder () {
}

public IrOpinionStructSeqHolder (final itransport.IrOpinionStruct[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.IrOpinionStructSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.IrOpinionStructSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.IrOpinionStructSeqHelper.type();
}
}
