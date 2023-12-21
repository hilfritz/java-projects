package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::JEyeCamInfoStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/JEyeCamInfoStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.JEyeCamInfoStruct&gt JEyeCamInfoStructSeq;
 * </pre>
 */
public final class JEyeCamInfoStructSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.JEyeCamInfoStruct[] value;

public JEyeCamInfoStructSeqHolder () {
}

public JEyeCamInfoStructSeqHolder (final itransport.JEyeCamInfoStruct[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.JEyeCamInfoStructSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.JEyeCamInfoStructSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.JEyeCamInfoStructSeqHelper.type();
}
}
