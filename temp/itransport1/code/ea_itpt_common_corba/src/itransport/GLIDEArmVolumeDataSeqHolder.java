package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::GLIDEArmVolumeDataSeq
 * <li> <b>Repository Id</b> IDL:itransport/GLIDEArmVolumeDataSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.GLIDEArmVolumeData&gt GLIDEArmVolumeDataSeq;
 * </pre>
 */
public final class GLIDEArmVolumeDataSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.GLIDEArmVolumeData[] value;

public GLIDEArmVolumeDataSeqHolder () {
}

public GLIDEArmVolumeDataSeqHolder (final itransport.GLIDEArmVolumeData[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.GLIDEArmVolumeDataSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.GLIDEArmVolumeDataSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.GLIDEArmVolumeDataSeqHelper.type();
}
}
