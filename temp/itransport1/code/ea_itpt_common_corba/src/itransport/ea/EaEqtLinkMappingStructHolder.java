package itransport.ea;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL_ea.idl"
 * <li> <b>IDL Name</b>      ::itransport::ea::EaEqtLinkMappingStruct
 * <li> <b>Repository Id</b> IDL:itransport/ea/EaEqtLinkMappingStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct EaEqtLinkMappingStruct {
  ...
};
 * </pre>
 */
public final class EaEqtLinkMappingStructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.ea.EaEqtLinkMappingStruct value;

public EaEqtLinkMappingStructHolder () {
}

public EaEqtLinkMappingStructHolder (final itransport.ea.EaEqtLinkMappingStruct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.ea.EaEqtLinkMappingStructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.ea.EaEqtLinkMappingStructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.ea.EaEqtLinkMappingStructHelper.type();
}
}
