package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::FCTEquipment
 * <li> <b>Repository Id</b> IDL:itransport/FCTEquipment:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct FCTEquipment {
  ...
};
 * </pre>
 */
public final class FCTEquipmentHolder implements org.omg.CORBA.portable.Streamable {
public itransport.FCTEquipment value;

public FCTEquipmentHolder () {
}

public FCTEquipmentHolder (final itransport.FCTEquipment _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.FCTEquipmentHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.FCTEquipmentHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.FCTEquipmentHelper.type();
}
}
