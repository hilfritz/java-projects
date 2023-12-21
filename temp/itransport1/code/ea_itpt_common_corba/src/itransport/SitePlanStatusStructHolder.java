package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SitePlanStatusStruct
 * <li> <b>Repository Id</b> IDL:itransport/SitePlanStatusStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SitePlanStatusStruct {
  ...
};
 * </pre>
 */
public final class SitePlanStatusStructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.SitePlanStatusStruct value;

public SitePlanStatusStructHolder () {
}

public SitePlanStatusStructHolder (final itransport.SitePlanStatusStruct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.SitePlanStatusStructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.SitePlanStatusStructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.SitePlanStatusStructHelper.type();
}
}
