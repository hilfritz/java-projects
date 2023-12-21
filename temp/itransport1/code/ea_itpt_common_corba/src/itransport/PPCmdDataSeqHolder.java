package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::PPCmdDataSeq
 * <li> <b>Repository Id</b> IDL:itransport/PPCmdDataSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.PPCmdData&gt PPCmdDataSeq;
 * </pre>
 */
public final class PPCmdDataSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.PPCmdData[] value;

public PPCmdDataSeqHolder () {
}

public PPCmdDataSeqHolder (final itransport.PPCmdData[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.PPCmdDataSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.PPCmdDataSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.PPCmdDataSeqHelper.type();
}
}
