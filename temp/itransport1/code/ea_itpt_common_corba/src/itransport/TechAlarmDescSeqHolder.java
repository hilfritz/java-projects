package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::TechAlarmDescSeq
 * <li> <b>Repository Id</b> IDL:itransport/TechAlarmDescSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.TechAlarmDesc&gt TechAlarmDescSeq;
 * </pre>
 */
public final class TechAlarmDescSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.TechAlarmDesc[] value;

public TechAlarmDescSeqHolder () {
}

public TechAlarmDescSeqHolder (final itransport.TechAlarmDesc[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.TechAlarmDescSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.TechAlarmDescSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.TechAlarmDescSeqHelper.type();
}
}
