package itransport.ea;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL_ea.idl"
 * <li> <b>IDL Name</b>      ::itransport::ea::EaEqtLinkMappingStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/ea/EaEqtLinkMappingStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.ea.EaEqtLinkMappingStruct&gt EaEqtLinkMappingStructSeq;
 * </pre>
 */
public final class EaEqtLinkMappingStructSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.ea.EaEqtLinkMappingStruct[] value;

public EaEqtLinkMappingStructSeqHolder () {
}

public EaEqtLinkMappingStructSeqHolder (final itransport.ea.EaEqtLinkMappingStruct[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.ea.EaEqtLinkMappingStructSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.ea.EaEqtLinkMappingStructSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.ea.EaEqtLinkMappingStructSeqHelper.type();
}
}
