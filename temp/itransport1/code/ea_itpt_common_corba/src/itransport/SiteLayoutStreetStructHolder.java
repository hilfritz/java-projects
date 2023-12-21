package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SiteLayoutStreetStruct
 * <li> <b>Repository Id</b> IDL:itransport/SiteLayoutStreetStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SiteLayoutStreetStruct {
  ...
};
 * </pre>
 */
public final class SiteLayoutStreetStructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.SiteLayoutStreetStruct value;

public SiteLayoutStreetStructHolder () {
}

public SiteLayoutStreetStructHolder (final itransport.SiteLayoutStreetStruct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.SiteLayoutStreetStructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.SiteLayoutStreetStructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.SiteLayoutStreetStructHelper.type();
}
}
