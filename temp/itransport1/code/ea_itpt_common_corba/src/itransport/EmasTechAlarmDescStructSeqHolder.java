package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::EmasTechAlarmDescStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/EmasTechAlarmDescStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.EmasTechAlarmDescStruct&gt EmasTechAlarmDescStructSeq;
 * </pre>
 */
public final class EmasTechAlarmDescStructSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.EmasTechAlarmDescStruct[] value;

public EmasTechAlarmDescStructSeqHolder () {
}

public EmasTechAlarmDescStructSeqHolder (final itransport.EmasTechAlarmDescStruct[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.EmasTechAlarmDescStructSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.EmasTechAlarmDescStructSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.EmasTechAlarmDescStructSeqHelper.type();
}
}
