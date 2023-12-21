package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IrTypeStruct
 * <li> <b>Repository Id</b> IDL:itransport/IrTypeStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IrTypeStruct {
  ...
};
 * </pre>
 */
public final class IrTypeStructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.IrTypeStruct value;

public IrTypeStructHolder () {
}

public IrTypeStructHolder (final itransport.IrTypeStruct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.IrTypeStructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.IrTypeStructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.IrTypeStructHelper.type();
}
}
