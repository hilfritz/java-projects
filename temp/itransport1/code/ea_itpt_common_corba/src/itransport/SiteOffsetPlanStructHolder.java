package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SiteOffsetPlanStruct
 * <li> <b>Repository Id</b> IDL:itransport/SiteOffsetPlanStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SiteOffsetPlanStruct {
  ...
};
 * </pre>
 */
public final class SiteOffsetPlanStructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.SiteOffsetPlanStruct value;

public SiteOffsetPlanStructHolder () {
}

public SiteOffsetPlanStructHolder (final itransport.SiteOffsetPlanStruct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.SiteOffsetPlanStructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.SiteOffsetPlanStructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.SiteOffsetPlanStructHelper.type();
}
}
