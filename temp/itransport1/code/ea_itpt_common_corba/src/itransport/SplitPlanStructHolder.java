package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SplitPlanStruct
 * <li> <b>Repository Id</b> IDL:itransport/SplitPlanStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SplitPlanStruct {
  ...
};
 * </pre>
 */
public final class SplitPlanStructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.SplitPlanStruct value;

public SplitPlanStructHolder () {
}

public SplitPlanStructHolder (final itransport.SplitPlanStruct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.SplitPlanStructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.SplitPlanStructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.SplitPlanStructHelper.type();
}
}
