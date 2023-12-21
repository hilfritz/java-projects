package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::FireAreaPlanMappingSeq
 * <li> <b>Repository Id</b> IDL:itransport/FireAreaPlanMappingSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.FireAreaPlanMapping&gt FireAreaPlanMappingSeq;
 * </pre>
 */
public final class FireAreaPlanMappingSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.FireAreaPlanMapping[] value;

public FireAreaPlanMappingSeqHolder () {
}

public FireAreaPlanMappingSeqHolder (final itransport.FireAreaPlanMapping[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.FireAreaPlanMappingSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.FireAreaPlanMappingSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.FireAreaPlanMappingSeqHelper.type();
}
}
