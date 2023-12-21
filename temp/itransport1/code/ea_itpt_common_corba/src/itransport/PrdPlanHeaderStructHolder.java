package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::PrdPlanHeaderStruct
 * <li> <b>Repository Id</b> IDL:itransport/PrdPlanHeaderStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct PrdPlanHeaderStruct {
  ...
};
 * </pre>
 */
public final class PrdPlanHeaderStructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.PrdPlanHeaderStruct value;

public PrdPlanHeaderStructHolder () {
}

public PrdPlanHeaderStructHolder (final itransport.PrdPlanHeaderStruct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.PrdPlanHeaderStructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.PrdPlanHeaderStructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.PrdPlanHeaderStructHelper.type();
}
}
