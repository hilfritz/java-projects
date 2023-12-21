package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::EmasEqtLinkMappingStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/EmasEqtLinkMappingStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.EmasEqtLinkMappingStruct&gt EmasEqtLinkMappingStructSeq;
 * </pre>
 */
public final class EmasEqtLinkMappingStructSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.EmasEqtLinkMappingStruct[] value;

public EmasEqtLinkMappingStructSeqHolder () {
}

public EmasEqtLinkMappingStructSeqHolder (final itransport.EmasEqtLinkMappingStruct[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.EmasEqtLinkMappingStructSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.EmasEqtLinkMappingStructSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.EmasEqtLinkMappingStructSeqHelper.type();
}
}
