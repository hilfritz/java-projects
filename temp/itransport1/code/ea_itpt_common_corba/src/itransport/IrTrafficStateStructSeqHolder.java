package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IrTrafficStateStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/IrTrafficStateStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.IrTrafficStateStruct&gt IrTrafficStateStructSeq;
 * </pre>
 */
public final class IrTrafficStateStructSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.IrTrafficStateStruct[] value;

public IrTrafficStateStructSeqHolder () {
}

public IrTrafficStateStructSeqHolder (final itransport.IrTrafficStateStruct[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.IrTrafficStateStructSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.IrTrafficStateStructSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.IrTrafficStateStructSeqHelper.type();
}
}
