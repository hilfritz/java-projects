package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SiteVolStruct
 * <li> <b>Repository Id</b> IDL:itransport/SiteVolStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SiteVolStruct {
  ...
};
 * </pre>
 */
public final class SiteVolStructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.SiteVolStruct value;

public SiteVolStructHolder () {
}

public SiteVolStructHolder (final itransport.SiteVolStruct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.SiteVolStructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.SiteVolStructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.SiteVolStructHelper.type();
}
}
