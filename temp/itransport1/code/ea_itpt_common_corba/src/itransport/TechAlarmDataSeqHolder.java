package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::TechAlarmDataSeq
 * <li> <b>Repository Id</b> IDL:itransport/TechAlarmDataSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.TechAlarmData&gt TechAlarmDataSeq;
 * </pre>
 */
public final class TechAlarmDataSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.TechAlarmData[] value;

public TechAlarmDataSeqHolder () {
}

public TechAlarmDataSeqHolder (final itransport.TechAlarmData[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.TechAlarmDataSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.TechAlarmDataSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.TechAlarmDataSeqHelper.type();
}
}
