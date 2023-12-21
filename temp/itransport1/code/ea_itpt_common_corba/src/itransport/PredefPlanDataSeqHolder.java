package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::PredefPlanDataSeq
 * <li> <b>Repository Id</b> IDL:itransport/PredefPlanDataSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.PredefPlanData&gt PredefPlanDataSeq;
 * </pre>
 */
public final class PredefPlanDataSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.PredefPlanData[] value;

public PredefPlanDataSeqHolder () {
}

public PredefPlanDataSeqHolder (final itransport.PredefPlanData[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.PredefPlanDataSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.PredefPlanDataSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.PredefPlanDataSeqHelper.type();
}
}
