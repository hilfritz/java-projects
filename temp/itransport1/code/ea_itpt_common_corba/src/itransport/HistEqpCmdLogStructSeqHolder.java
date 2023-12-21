package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::HistEqpCmdLogStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/HistEqpCmdLogStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.HistEqpCmdLogStruct&gt HistEqpCmdLogStructSeq;
 * </pre>
 */
public final class HistEqpCmdLogStructSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.HistEqpCmdLogStruct[] value;

public HistEqpCmdLogStructSeqHolder () {
}

public HistEqpCmdLogStructSeqHolder (final itransport.HistEqpCmdLogStruct[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.HistEqpCmdLogStructSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.HistEqpCmdLogStructSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.HistEqpCmdLogStructSeqHelper.type();
}
}
