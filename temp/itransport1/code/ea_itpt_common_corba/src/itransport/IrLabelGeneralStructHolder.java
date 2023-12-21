package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IrLabelGeneralStruct
 * <li> <b>Repository Id</b> IDL:itransport/IrLabelGeneralStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IrLabelGeneralStruct {
  ...
};
 * </pre>
 */
public final class IrLabelGeneralStructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.IrLabelGeneralStruct value;

public IrLabelGeneralStructHolder () {
}

public IrLabelGeneralStructHolder (final itransport.IrLabelGeneralStruct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.IrLabelGeneralStructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.IrLabelGeneralStructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.IrLabelGeneralStructHelper.type();
}
}
