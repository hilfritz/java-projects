package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IrRoadStateStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/IrRoadStateStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.IrRoadStateStruct&gt IrRoadStateStructSeq;
 * </pre>
 */
public final class IrRoadStateStructSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.IrRoadStateStruct[] value;

public IrRoadStateStructSeqHolder () {
}

public IrRoadStateStructSeqHolder (final itransport.IrRoadStateStruct[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.IrRoadStateStructSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.IrRoadStateStructSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.IrRoadStateStructSeqHelper.type();
}
}
