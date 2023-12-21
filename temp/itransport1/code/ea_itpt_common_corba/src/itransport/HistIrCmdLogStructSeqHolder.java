package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::HistIrCmdLogStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/HistIrCmdLogStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.HistIrCmdLogStruct&gt HistIrCmdLogStructSeq;
 * </pre>
 */
public final class HistIrCmdLogStructSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.HistIrCmdLogStruct[] value;

public HistIrCmdLogStructSeqHolder () {
}

public HistIrCmdLogStructSeqHolder (final itransport.HistIrCmdLogStruct[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.HistIrCmdLogStructSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.HistIrCmdLogStructSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.HistIrCmdLogStructSeqHelper.type();
}
}
