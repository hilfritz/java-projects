package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SiteInventStruct
 * <li> <b>Repository Id</b> IDL:itransport/SiteInventStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SiteInventStruct {
  ...
};
 * </pre>
 */
public final class SiteInventStructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.SiteInventStruct value;

public SiteInventStructHolder () {
}

public SiteInventStructHolder (final itransport.SiteInventStruct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.SiteInventStructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.SiteInventStructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.SiteInventStructHelper.type();
}
}
