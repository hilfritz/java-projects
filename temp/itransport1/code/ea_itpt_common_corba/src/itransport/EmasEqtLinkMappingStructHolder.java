package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::EmasEqtLinkMappingStruct
 * <li> <b>Repository Id</b> IDL:itransport/EmasEqtLinkMappingStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct EmasEqtLinkMappingStruct {
  ...
};
 * </pre>
 */
public final class EmasEqtLinkMappingStructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.EmasEqtLinkMappingStruct value;

public EmasEqtLinkMappingStructHolder () {
}

public EmasEqtLinkMappingStructHolder (final itransport.EmasEqtLinkMappingStruct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.EmasEqtLinkMappingStructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.EmasEqtLinkMappingStructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.EmasEqtLinkMappingStructHelper.type();
}
}
