package itransport.ea;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL_ea.idl"
 * <li> <b>IDL Name</b>      ::itransport::ea::EAAdjustedSpeedDataSeq
 * <li> <b>Repository Id</b> IDL:itransport/ea/EAAdjustedSpeedDataSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.ea.EAAdjustedSpeedData&gt EAAdjustedSpeedDataSeq;
 * </pre>
 */
public final class EAAdjustedSpeedDataSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.ea.EAAdjustedSpeedData[] value;

public EAAdjustedSpeedDataSeqHolder () {
}

public EAAdjustedSpeedDataSeqHolder (final itransport.ea.EAAdjustedSpeedData[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.ea.EAAdjustedSpeedDataSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.ea.EAAdjustedSpeedDataSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.ea.EAAdjustedSpeedDataSeqHelper.type();
}
}
