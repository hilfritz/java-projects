package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::GLIDESiteArmDataSeq
 * <li> <b>Repository Id</b> IDL:itransport/GLIDESiteArmDataSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.GLIDESiteArmData&gt GLIDESiteArmDataSeq;
 * </pre>
 */
public final class GLIDESiteArmDataSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.GLIDESiteArmData[] value;

public GLIDESiteArmDataSeqHolder () {
}

public GLIDESiteArmDataSeqHolder (final itransport.GLIDESiteArmData[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.GLIDESiteArmDataSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.GLIDESiteArmDataSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.GLIDESiteArmDataSeqHelper.type();
}
}
