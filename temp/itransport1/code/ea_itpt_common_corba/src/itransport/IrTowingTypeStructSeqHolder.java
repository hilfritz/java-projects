package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IrTowingTypeStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/IrTowingTypeStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.IrTowingTypeStruct&gt IrTowingTypeStructSeq;
 * </pre>
 */
public final class IrTowingTypeStructSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.IrTowingTypeStruct[] value;

public IrTowingTypeStructSeqHolder () {
}

public IrTowingTypeStructSeqHolder (final itransport.IrTowingTypeStruct[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.IrTowingTypeStructSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.IrTowingTypeStructSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.IrTowingTypeStructSeqHelper.type();
}
}
