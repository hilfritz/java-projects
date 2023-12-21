package itransport.ea;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL_ea.idl"
 * <li> <b>IDL Name</b>      ::itransport::ea::EaTechAlarmDescStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/ea/EaTechAlarmDescStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.ea.EaTechAlarmDescStruct&gt EaTechAlarmDescStructSeq;
 * </pre>
 */
public final class EaTechAlarmDescStructSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.ea.EaTechAlarmDescStruct[] value;

public EaTechAlarmDescStructSeqHolder () {
}

public EaTechAlarmDescStructSeqHolder (final itransport.ea.EaTechAlarmDescStruct[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.ea.EaTechAlarmDescStructSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.ea.EaTechAlarmDescStructSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.ea.EaTechAlarmDescStructSeqHelper.type();
}
}
