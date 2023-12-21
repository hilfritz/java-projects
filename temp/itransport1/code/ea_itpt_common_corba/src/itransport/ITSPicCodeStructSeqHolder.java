package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::ITSPicCodeStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/ITSPicCodeStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.ITSPicCodeStruct&gt ITSPicCodeStructSeq;
 * </pre>
 */
public final class ITSPicCodeStructSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.ITSPicCodeStruct[] value;

public ITSPicCodeStructSeqHolder () {
}

public ITSPicCodeStructSeqHolder (final itransport.ITSPicCodeStruct[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.ITSPicCodeStructSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.ITSPicCodeStructSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.ITSPicCodeStructSeqHelper.type();
}
}
