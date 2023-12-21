package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SSOffsetPlanStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/SSOffsetPlanStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.SSOffsetPlanStruct&gt SSOffsetPlanStructSeq;
 * </pre>
 */
public final class SSOffsetPlanStructSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.SSOffsetPlanStruct[] value;

public SSOffsetPlanStructSeqHolder () {
}

public SSOffsetPlanStructSeqHolder (final itransport.SSOffsetPlanStruct[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.SSOffsetPlanStructSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.SSOffsetPlanStructSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.SSOffsetPlanStructSeqHelper.type();
}
}
