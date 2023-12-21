package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::PicCodeStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/PicCodeStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.PicCodeStruct&gt PicCodeStructSeq;
 * </pre>
 */
public final class PicCodeStructSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.PicCodeStruct[] value;

public PicCodeStructSeqHolder () {
}

public PicCodeStructSeqHolder (final itransport.PicCodeStruct[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.PicCodeStructSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.PicCodeStructSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.PicCodeStructSeqHelper.type();
}
}
