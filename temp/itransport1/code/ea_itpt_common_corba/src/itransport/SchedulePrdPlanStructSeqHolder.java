package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SchedulePrdPlanStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/SchedulePrdPlanStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.SchedulePrdPlanStruct&gt SchedulePrdPlanStructSeq;
 * </pre>
 */
public final class SchedulePrdPlanStructSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.SchedulePrdPlanStruct[] value;

public SchedulePrdPlanStructSeqHolder () {
}

public SchedulePrdPlanStructSeqHolder (final itransport.SchedulePrdPlanStruct[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.SchedulePrdPlanStructSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.SchedulePrdPlanStructSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.SchedulePrdPlanStructSeqHelper.type();
}
}
