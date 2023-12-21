package itransport.ea;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL_ea.idl"
 * <li> <b>IDL Name</b>      ::itransport::ea::PGSInfoDataSeq
 * <li> <b>Repository Id</b> IDL:itransport/ea/PGSInfoDataSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.ea.PGSInfoData&gt PGSInfoDataSeq;
 * </pre>
 */
public final class PGSInfoDataSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.ea.PGSInfoData[] value;

public PGSInfoDataSeqHolder () {
}

public PGSInfoDataSeqHolder (final itransport.ea.PGSInfoData[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.ea.PGSInfoDataSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.ea.PGSInfoDataSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.ea.PGSInfoDataSeqHelper.type();
}
}
