package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::ResponsePrdPlanStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/ResponsePrdPlanStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.ResponsePrdPlanStruct&gt ResponsePrdPlanStructSeq;
 * </pre>
 */
public final class ResponsePrdPlanStructSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.ResponsePrdPlanStruct[] value;

public ResponsePrdPlanStructSeqHolder () {
}

public ResponsePrdPlanStructSeqHolder (final itransport.ResponsePrdPlanStruct[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.ResponsePrdPlanStructSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.ResponsePrdPlanStructSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.ResponsePrdPlanStructSeqHelper.type();
}
}
