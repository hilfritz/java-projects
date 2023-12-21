package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SiteSummaryStatusStruct
 * <li> <b>Repository Id</b> IDL:itransport/SiteSummaryStatusStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SiteSummaryStatusStruct {
  ...
};
 * </pre>
 */
public final class SiteSummaryStatusStructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.SiteSummaryStatusStruct value;

public SiteSummaryStatusStructHolder () {
}

public SiteSummaryStatusStructHolder (final itransport.SiteSummaryStatusStruct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.SiteSummaryStatusStructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.SiteSummaryStatusStructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.SiteSummaryStatusStructHelper.type();
}
}
