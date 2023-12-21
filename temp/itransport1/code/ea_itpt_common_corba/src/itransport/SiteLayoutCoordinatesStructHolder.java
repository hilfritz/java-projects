package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SiteLayoutCoordinatesStruct
 * <li> <b>Repository Id</b> IDL:itransport/SiteLayoutCoordinatesStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SiteLayoutCoordinatesStruct {
  ...
};
 * </pre>
 */
public final class SiteLayoutCoordinatesStructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.SiteLayoutCoordinatesStruct value;

public SiteLayoutCoordinatesStructHolder () {
}

public SiteLayoutCoordinatesStructHolder (final itransport.SiteLayoutCoordinatesStruct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.SiteLayoutCoordinatesStructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.SiteLayoutCoordinatesStructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.SiteLayoutCoordinatesStructHelper.type();
}
}
