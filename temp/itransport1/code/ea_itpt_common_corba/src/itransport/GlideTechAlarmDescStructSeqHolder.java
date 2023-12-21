package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::GlideTechAlarmDescStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/GlideTechAlarmDescStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.GlideTechAlarmDescStruct&gt GlideTechAlarmDescStructSeq;
 * </pre>
 */
public final class GlideTechAlarmDescStructSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.GlideTechAlarmDescStruct[] value;

public GlideTechAlarmDescStructSeqHolder () {
}

public GlideTechAlarmDescStructSeqHolder (final itransport.GlideTechAlarmDescStruct[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.GlideTechAlarmDescStructSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.GlideTechAlarmDescStructSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.GlideTechAlarmDescStructSeqHelper.type();
}
}
