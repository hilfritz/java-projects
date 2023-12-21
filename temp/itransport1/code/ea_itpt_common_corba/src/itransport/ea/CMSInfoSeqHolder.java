package itransport.ea;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL_ea.idl"
 * <li> <b>IDL Name</b>      ::itransport::ea::CMSInfoSeq
 * <li> <b>Repository Id</b> IDL:itransport/ea/CMSInfoSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.ea.CMSInfo&gt CMSInfoSeq;
 * </pre>
 */
public final class CMSInfoSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.ea.CMSInfo[] value;

public CMSInfoSeqHolder () {
}

public CMSInfoSeqHolder (final itransport.ea.CMSInfo[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.ea.CMSInfoSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.ea.CMSInfoSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.ea.CMSInfoSeqHelper.type();
}
}
