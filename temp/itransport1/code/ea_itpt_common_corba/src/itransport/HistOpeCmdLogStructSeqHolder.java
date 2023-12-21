package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::HistOpeCmdLogStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/HistOpeCmdLogStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.HistOpeCmdLogStruct&gt HistOpeCmdLogStructSeq;
 * </pre>
 */
public final class HistOpeCmdLogStructSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.HistOpeCmdLogStruct[] value;

public HistOpeCmdLogStructSeqHolder () {
}

public HistOpeCmdLogStructSeqHolder (final itransport.HistOpeCmdLogStruct[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.HistOpeCmdLogStructSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.HistOpeCmdLogStructSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.HistOpeCmdLogStructSeqHelper.type();
}
}
