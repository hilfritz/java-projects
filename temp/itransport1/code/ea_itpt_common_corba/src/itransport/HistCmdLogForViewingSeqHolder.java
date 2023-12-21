package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::HistCmdLogForViewingSeq
 * <li> <b>Repository Id</b> IDL:itransport/HistCmdLogForViewingSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.HistCmdLogForViewing&gt HistCmdLogForViewingSeq;
 * </pre>
 */
public final class HistCmdLogForViewingSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.HistCmdLogForViewing[] value;

public HistCmdLogForViewingSeqHolder () {
}

public HistCmdLogForViewingSeqHolder (final itransport.HistCmdLogForViewing[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.HistCmdLogForViewingSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.HistCmdLogForViewingSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.HistCmdLogForViewingSeqHelper.type();
}
}
