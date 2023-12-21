package itransport.ea;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL_ea.idl"
 * <li> <b>IDL Name</b>      ::itransport::ea::TravelTimeSeq
 * <li> <b>Repository Id</b> IDL:itransport/ea/TravelTimeSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.ea.TravelTime&gt TravelTimeSeq;
 * </pre>
 */
public final class TravelTimeSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.ea.TravelTime[] value;

public TravelTimeSeqHolder () {
}

public TravelTimeSeqHolder (final itransport.ea.TravelTime[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.ea.TravelTimeSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.ea.TravelTimeSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.ea.TravelTimeSeqHelper.type();
}
}
