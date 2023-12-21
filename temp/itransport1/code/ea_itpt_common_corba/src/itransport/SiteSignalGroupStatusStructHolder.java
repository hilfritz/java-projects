package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SiteSignalGroupStatusStruct
 * <li> <b>Repository Id</b> IDL:itransport/SiteSignalGroupStatusStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SiteSignalGroupStatusStruct {
  ...
};
 * </pre>
 */
public final class SiteSignalGroupStatusStructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.SiteSignalGroupStatusStruct value;

public SiteSignalGroupStatusStructHolder () {
}

public SiteSignalGroupStatusStructHolder (final itransport.SiteSignalGroupStatusStruct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.SiteSignalGroupStatusStructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.SiteSignalGroupStatusStructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.SiteSignalGroupStatusStructHelper.type();
}
}
