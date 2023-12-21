package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SitePhaseStatusStruct
 * <li> <b>Repository Id</b> IDL:itransport/SitePhaseStatusStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SitePhaseStatusStruct {
  ...
};
 * </pre>
 */
public final class SitePhaseStatusStructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.SitePhaseStatusStruct value;

public SitePhaseStatusStructHolder () {
}

public SitePhaseStatusStructHolder (final itransport.SitePhaseStatusStruct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.SitePhaseStatusStructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.SitePhaseStatusStructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.SitePhaseStatusStructHelper.type();
}
}
