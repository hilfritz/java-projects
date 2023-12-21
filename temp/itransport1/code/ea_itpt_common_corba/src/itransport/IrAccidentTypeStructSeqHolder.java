package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IrAccidentTypeStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/IrAccidentTypeStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.IrAccidentTypeStruct&gt IrAccidentTypeStructSeq;
 * </pre>
 */
public final class IrAccidentTypeStructSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.IrAccidentTypeStruct[] value;

public IrAccidentTypeStructSeqHolder () {
}

public IrAccidentTypeStructSeqHolder (final itransport.IrAccidentTypeStruct[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.IrAccidentTypeStructSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.IrAccidentTypeStructSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.IrAccidentTypeStructSeqHelper.type();
}
}
