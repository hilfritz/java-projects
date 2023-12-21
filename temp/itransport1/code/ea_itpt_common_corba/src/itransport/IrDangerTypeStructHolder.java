package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IrDangerTypeStruct
 * <li> <b>Repository Id</b> IDL:itransport/IrDangerTypeStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IrDangerTypeStruct {
  ...
};
 * </pre>
 */
public final class IrDangerTypeStructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.IrDangerTypeStruct value;

public IrDangerTypeStructHolder () {
}

public IrDangerTypeStructHolder (final itransport.IrDangerTypeStruct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.IrDangerTypeStructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.IrDangerTypeStructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.IrDangerTypeStructHelper.type();
}
}
