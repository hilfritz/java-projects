package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IrTowingTypeStruct
 * <li> <b>Repository Id</b> IDL:itransport/IrTowingTypeStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IrTowingTypeStruct {
  ...
};
 * </pre>
 */
public final class IrTowingTypeStructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.IrTowingTypeStruct value;

public IrTowingTypeStructHolder () {
}

public IrTowingTypeStructHolder (final itransport.IrTowingTypeStruct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.IrTowingTypeStructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.IrTowingTypeStructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.IrTowingTypeStructHelper.type();
}
}
