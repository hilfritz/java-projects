package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IrPlantFailureStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/IrPlantFailureStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.IrPlantFailureStruct&gt IrPlantFailureStructSeq;
 * </pre>
 */
public final class IrPlantFailureStructSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.IrPlantFailureStruct[] value;

public IrPlantFailureStructSeqHolder () {
}

public IrPlantFailureStructSeqHolder (final itransport.IrPlantFailureStruct[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.IrPlantFailureStructSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.IrPlantFailureStructSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.IrPlantFailureStructSeqHelper.type();
}
}
