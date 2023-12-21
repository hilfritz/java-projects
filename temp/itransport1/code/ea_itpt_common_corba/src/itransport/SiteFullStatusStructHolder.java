package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SiteFullStatusStruct
 * <li> <b>Repository Id</b> IDL:itransport/SiteFullStatusStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SiteFullStatusStruct {
  ...
};
 * </pre>
 */
public final class SiteFullStatusStructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.SiteFullStatusStruct value;

public SiteFullStatusStructHolder () {
}

public SiteFullStatusStructHolder (final itransport.SiteFullStatusStruct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.SiteFullStatusStructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.SiteFullStatusStructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.SiteFullStatusStructHelper.type();
}
}
