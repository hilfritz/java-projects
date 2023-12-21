package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SiteSplitPlanStruct
 * <li> <b>Repository Id</b> IDL:itransport/SiteSplitPlanStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SiteSplitPlanStruct {
  ...
};
 * </pre>
 */
public final class SiteSplitPlanStructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.SiteSplitPlanStruct value;

public SiteSplitPlanStructHolder () {
}

public SiteSplitPlanStructHolder (final itransport.SiteSplitPlanStruct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.SiteSplitPlanStructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.SiteSplitPlanStructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.SiteSplitPlanStructHelper.type();
}
}
