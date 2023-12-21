package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::PrdPlanStruct
 * <li> <b>Repository Id</b> IDL:itransport/PrdPlanStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct PrdPlanStruct {
  ...
};
 * </pre>
 */
public final class PrdPlanStructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.PrdPlanStruct value;

public PrdPlanStructHolder () {
}

public PrdPlanStructHolder (final itransport.PrdPlanStruct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.PrdPlanStructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.PrdPlanStructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.PrdPlanStructHelper.type();
}
}
