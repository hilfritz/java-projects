package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IrLocCodeStruct
 * <li> <b>Repository Id</b> IDL:itransport/IrLocCodeStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IrLocCodeStruct {
  ...
};
 * </pre>
 */
public final class IrLocCodeStructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.IrLocCodeStruct value;

public IrLocCodeStructHolder () {
}

public IrLocCodeStructHolder (final itransport.IrLocCodeStruct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.IrLocCodeStructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.IrLocCodeStructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.IrLocCodeStructHelper.type();
}
}
