package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::GLIDEArmVolumeData
 * <li> <b>Repository Id</b> IDL:itransport/GLIDEArmVolumeData:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct GLIDEArmVolumeData {
  ...
};
 * </pre>
 */
public final class GLIDEArmVolumeDataHolder implements org.omg.CORBA.portable.Streamable {
public itransport.GLIDEArmVolumeData value;

public GLIDEArmVolumeDataHolder () {
}

public GLIDEArmVolumeDataHolder (final itransport.GLIDEArmVolumeData _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.GLIDEArmVolumeDataHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.GLIDEArmVolumeDataHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.GLIDEArmVolumeDataHelper.type();
}
}
