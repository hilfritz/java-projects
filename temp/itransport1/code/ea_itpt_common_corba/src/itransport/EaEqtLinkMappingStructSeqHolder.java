package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::EaEqtLinkMappingStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/EaEqtLinkMappingStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.EaEqtLinkMappingStruct&gt EaEqtLinkMappingStructSeq;
 * </pre>
 */
public final class EaEqtLinkMappingStructSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.EaEqtLinkMappingStruct[] value;

public EaEqtLinkMappingStructSeqHolder () {
}

public EaEqtLinkMappingStructSeqHolder (final itransport.EaEqtLinkMappingStruct[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.EaEqtLinkMappingStructSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.EaEqtLinkMappingStructSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.EaEqtLinkMappingStructSeqHelper.type();
}
}
