package itransport.ea;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL_ea.idl"
 * <li> <b>IDL Name</b>      ::itransport::ea::EATravelTimeDataSeq
 * <li> <b>Repository Id</b> IDL:itransport/ea/EATravelTimeDataSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.ea.EATravelTimeData&gt EATravelTimeDataSeq;
 * </pre>
 */
public final class EATravelTimeDataSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.ea.EATravelTimeData[] value;

public EATravelTimeDataSeqHolder () {
}

public EATravelTimeDataSeqHolder (final itransport.ea.EATravelTimeData[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.ea.EATravelTimeDataSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.ea.EATravelTimeDataSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.ea.EATravelTimeDataSeqHelper.type();
}
}
