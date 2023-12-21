package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SiteLayoutDetectorStruct
 * <li> <b>Repository Id</b> IDL:itransport/SiteLayoutDetectorStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SiteLayoutDetectorStruct {
  ...
};
 * </pre>
 */
public final class SiteLayoutDetectorStructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.SiteLayoutDetectorStruct value;

public SiteLayoutDetectorStructHolder () {
}

public SiteLayoutDetectorStructHolder (final itransport.SiteLayoutDetectorStruct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.SiteLayoutDetectorStructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.SiteLayoutDetectorStructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.SiteLayoutDetectorStructHelper.type();
}
}
