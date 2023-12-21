package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::GlideSaDetMappingStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/GlideSaDetMappingStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.GlideSaDetMappingStruct&gt GlideSaDetMappingStructSeq;
 * </pre>
 */
public final class GlideSaDetMappingStructSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.GlideSaDetMappingStruct[] value;

public GlideSaDetMappingStructSeqHolder () {
}

public GlideSaDetMappingStructSeqHolder (final itransport.GlideSaDetMappingStruct[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.GlideSaDetMappingStructSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.GlideSaDetMappingStructSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.GlideSaDetMappingStructSeqHelper.type();
}
}
