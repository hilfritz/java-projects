package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::PrdPlanStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/PrdPlanStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.PrdPlanStruct&gt PrdPlanStructSeq;
 * </pre>
 */
public final class PrdPlanStructSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.PrdPlanStruct[] value;

public PrdPlanStructSeqHolder () {
}

public PrdPlanStructSeqHolder (final itransport.PrdPlanStruct[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.PrdPlanStructSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.PrdPlanStructSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.PrdPlanStructSeqHelper.type();
}
}
