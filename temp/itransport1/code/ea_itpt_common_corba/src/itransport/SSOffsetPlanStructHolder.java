package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SSOffsetPlanStruct
 * <li> <b>Repository Id</b> IDL:itransport/SSOffsetPlanStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SSOffsetPlanStruct {
  ...
};
 * </pre>
 */
public final class SSOffsetPlanStructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.SSOffsetPlanStruct value;

public SSOffsetPlanStructHolder () {
}

public SSOffsetPlanStructHolder (final itransport.SSOffsetPlanStruct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.SSOffsetPlanStructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.SSOffsetPlanStructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.SSOffsetPlanStructHelper.type();
}
}
