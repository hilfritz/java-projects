package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::EaEqtLinkMappingStruct
 * <li> <b>Repository Id</b> IDL:itransport/EaEqtLinkMappingStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct EaEqtLinkMappingStruct {
  ...
};
 * </pre>
 */
public final class EaEqtLinkMappingStructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.EaEqtLinkMappingStruct value;

public EaEqtLinkMappingStructHolder () {
}

public EaEqtLinkMappingStructHolder (final itransport.EaEqtLinkMappingStruct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.EaEqtLinkMappingStructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.EaEqtLinkMappingStructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.EaEqtLinkMappingStructHelper.type();
}
}
