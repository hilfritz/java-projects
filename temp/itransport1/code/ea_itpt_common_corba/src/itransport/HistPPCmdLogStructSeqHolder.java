package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::HistPPCmdLogStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/HistPPCmdLogStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.HistPPCmdLogStruct&gt HistPPCmdLogStructSeq;
 * </pre>
 */
public final class HistPPCmdLogStructSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.HistPPCmdLogStruct[] value;

public HistPPCmdLogStructSeqHolder () {
}

public HistPPCmdLogStructSeqHolder (final itransport.HistPPCmdLogStruct[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.HistPPCmdLogStructSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.HistPPCmdLogStructSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.HistPPCmdLogStructSeqHelper.type();
}
}
