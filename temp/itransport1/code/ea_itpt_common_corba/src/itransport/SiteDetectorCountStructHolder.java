package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SiteDetectorCountStruct
 * <li> <b>Repository Id</b> IDL:itransport/SiteDetectorCountStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SiteDetectorCountStruct {
  ...
};
 * </pre>
 */
public final class SiteDetectorCountStructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.SiteDetectorCountStruct value;

public SiteDetectorCountStructHolder () {
}

public SiteDetectorCountStructHolder (final itransport.SiteDetectorCountStruct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.SiteDetectorCountStructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.SiteDetectorCountStructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.SiteDetectorCountStructHelper.type();
}
}
