package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::GLIDESiteArmData
 * <li> <b>Repository Id</b> IDL:itransport/GLIDESiteArmData:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct GLIDESiteArmData {
  ...
};
 * </pre>
 */
public final class GLIDESiteArmDataHolder implements org.omg.CORBA.portable.Streamable {
public itransport.GLIDESiteArmData value;

public GLIDESiteArmDataHolder () {
}

public GLIDESiteArmDataHolder (final itransport.GLIDESiteArmData _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.GLIDESiteArmDataHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.GLIDESiteArmDataHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.GLIDESiteArmDataHelper.type();
}
}
