package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IrLocTypeStruct
 * <li> <b>Repository Id</b> IDL:itransport/IrLocTypeStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IrLocTypeStruct {
  ...
};
 * </pre>
 */
public final class IrLocTypeStructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.IrLocTypeStruct value;

public IrLocTypeStructHolder () {
}

public IrLocTypeStructHolder (final itransport.IrLocTypeStruct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.IrLocTypeStructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.IrLocTypeStructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.IrLocTypeStructHelper.type();
}
}
