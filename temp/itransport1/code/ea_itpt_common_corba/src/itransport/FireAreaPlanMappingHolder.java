package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::FireAreaPlanMapping
 * <li> <b>Repository Id</b> IDL:itransport/FireAreaPlanMapping:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct FireAreaPlanMapping {
  ...
};
 * </pre>
 */
public final class FireAreaPlanMappingHolder implements org.omg.CORBA.portable.Streamable {
public itransport.FireAreaPlanMapping value;

public FireAreaPlanMappingHolder () {
}

public FireAreaPlanMappingHolder (final itransport.FireAreaPlanMapping _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.FireAreaPlanMappingHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.FireAreaPlanMappingHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.FireAreaPlanMappingHelper.type();
}
}
