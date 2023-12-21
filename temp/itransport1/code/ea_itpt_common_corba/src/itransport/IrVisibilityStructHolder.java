package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IrVisibilityStruct
 * <li> <b>Repository Id</b> IDL:itransport/IrVisibilityStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IrVisibilityStruct {
  ...
};
 * </pre>
 */
public final class IrVisibilityStructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.IrVisibilityStruct value;

public IrVisibilityStructHolder () {
}

public IrVisibilityStructHolder (final itransport.IrVisibilityStruct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.IrVisibilityStructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.IrVisibilityStructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.IrVisibilityStructHelper.type();
}
}
