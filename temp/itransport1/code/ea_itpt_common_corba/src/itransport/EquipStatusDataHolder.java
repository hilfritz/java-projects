package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::EquipStatusData
 * <li> <b>Repository Id</b> IDL:itransport/EquipStatusData:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct EquipStatusData {
  ...
};
 * </pre>
 */
public final class EquipStatusDataHolder implements org.omg.CORBA.portable.Streamable {
public itransport.EquipStatusData value;

public EquipStatusDataHolder () {
}

public EquipStatusDataHolder (final itransport.EquipStatusData _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.EquipStatusDataHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.EquipStatusDataHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.EquipStatusDataHelper.type();
}
}
