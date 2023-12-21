package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IrAccidentTypeStruct
 * <li> <b>Repository Id</b> IDL:itransport/IrAccidentTypeStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IrAccidentTypeStruct {
  ...
};
 * </pre>
 */
public final class IrAccidentTypeStructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.IrAccidentTypeStruct value;

public IrAccidentTypeStructHolder () {
}

public IrAccidentTypeStructHolder (final itransport.IrAccidentTypeStruct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.IrAccidentTypeStructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.IrAccidentTypeStructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.IrAccidentTypeStructHelper.type();
}
}
