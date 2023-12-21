package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::EquipStatusCodeValueData
 * <li> <b>Repository Id</b> IDL:itransport/EquipStatusCodeValueData:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct EquipStatusCodeValueData {
  ...
};
 * </pre>
 */
public final class EquipStatusCodeValueDataHolder implements org.omg.CORBA.portable.Streamable {
public itransport.EquipStatusCodeValueData value;

public EquipStatusCodeValueDataHolder () {
}

public EquipStatusCodeValueDataHolder (final itransport.EquipStatusCodeValueData _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.EquipStatusCodeValueDataHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.EquipStatusCodeValueDataHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.EquipStatusCodeValueDataHelper.type();
}
}
