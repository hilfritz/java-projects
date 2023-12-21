package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::PrdPlanHeaderStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/PrdPlanHeaderStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.PrdPlanHeaderStruct&gt PrdPlanHeaderStructSeq;
 * </pre>
 */
public final class PrdPlanHeaderStructSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.PrdPlanHeaderStruct[] value;

public PrdPlanHeaderStructSeqHolder () {
}

public PrdPlanHeaderStructSeqHolder (final itransport.PrdPlanHeaderStruct[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.PrdPlanHeaderStructSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.PrdPlanHeaderStructSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.PrdPlanHeaderStructSeqHelper.type();
}
}
