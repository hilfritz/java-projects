package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::TTDThresholdStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/TTDThresholdStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.TTDThresholdStruct&gt TTDThresholdStructSeq;
 * </pre>
 */
public final class TTDThresholdStructSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.TTDThresholdStruct[] value;

public TTDThresholdStructSeqHolder () {
}

public TTDThresholdStructSeqHolder (final itransport.TTDThresholdStruct[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.TTDThresholdStructSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.TTDThresholdStructSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.TTDThresholdStructSeqHelper.type();
}
}
