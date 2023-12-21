package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SiteFlagsStatusStruct
 * <li> <b>Repository Id</b> IDL:itransport/SiteFlagsStatusStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SiteFlagsStatusStruct {
  ...
};
 * </pre>
 */
public final class SiteFlagsStatusStructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.SiteFlagsStatusStruct value;

public SiteFlagsStatusStructHolder () {
}

public SiteFlagsStatusStructHolder (final itransport.SiteFlagsStatusStruct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.SiteFlagsStatusStructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.SiteFlagsStatusStructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.SiteFlagsStatusStructHelper.type();
}
}
