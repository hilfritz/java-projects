package itransport.ea;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL_ea.idl"
 * <li> <b>IDL Name</b>      ::itransport::ea::FusedLinkSpeedSeq
 * <li> <b>Repository Id</b> IDL:itransport/ea/FusedLinkSpeedSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.ea.FusedLinkSpeed&gt FusedLinkSpeedSeq;
 * </pre>
 */
public final class FusedLinkSpeedSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.ea.FusedLinkSpeed[] value;

public FusedLinkSpeedSeqHolder () {
}

public FusedLinkSpeedSeqHolder (final itransport.ea.FusedLinkSpeed[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.ea.FusedLinkSpeedSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.ea.FusedLinkSpeedSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.ea.FusedLinkSpeedSeqHelper.type();
}
}
