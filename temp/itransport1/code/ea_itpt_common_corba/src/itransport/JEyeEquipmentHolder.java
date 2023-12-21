package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::JEyeEquipment
 * <li> <b>Repository Id</b> IDL:itransport/JEyeEquipment:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct JEyeEquipment {
  ...
};
 * </pre>
 */
public final class JEyeEquipmentHolder implements org.omg.CORBA.portable.Streamable {
public itransport.JEyeEquipment value;

public JEyeEquipmentHolder () {
}

public JEyeEquipmentHolder (final itransport.JEyeEquipment _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.JEyeEquipmentHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.JEyeEquipmentHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.JEyeEquipmentHelper.type();
}
}
