package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IrSourceStruct
 * <li> <b>Repository Id</b> IDL:itransport/IrSourceStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IrSourceStruct {
  ...
};
 * </pre>
 */
public final class IrSourceStructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.IrSourceStruct value;

public IrSourceStructHolder () {
}

public IrSourceStructHolder (final itransport.IrSourceStruct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.IrSourceStructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.IrSourceStructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.IrSourceStructHelper.type();
}
}
