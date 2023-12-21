package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::RGMappingStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/RGMappingStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.RGMappingStruct&gt RGMappingStructSeq;
 * </pre>
 */
public final class RGMappingStructSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.RGMappingStruct[] value;

public RGMappingStructSeqHolder () {
}

public RGMappingStructSeqHolder (final itransport.RGMappingStruct[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.RGMappingStructSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.RGMappingStructSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.RGMappingStructSeqHelper.type();
}
}
