package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IrDirStruct
 * <li> <b>Repository Id</b> IDL:itransport/IrDirStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IrDirStruct {
  ...
};
 * </pre>
 */
public final class IrDirStructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.IrDirStruct value;

public IrDirStructHolder () {
}

public IrDirStructHolder (final itransport.IrDirStruct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.IrDirStructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.IrDirStructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.IrDirStructHelper.type();
}
}
