package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IrExitStruct
 * <li> <b>Repository Id</b> IDL:itransport/IrExitStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IrExitStruct {
  ...
};
 * </pre>
 */
public final class IrExitStructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.IrExitStruct value;

public IrExitStructHolder () {
}

public IrExitStructHolder (final itransport.IrExitStruct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.IrExitStructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.IrExitStructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.IrExitStructHelper.type();
}
}
