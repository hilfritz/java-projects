package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IrRdwkTypeStruct
 * <li> <b>Repository Id</b> IDL:itransport/IrRdwkTypeStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IrRdwkTypeStruct {
  ...
};
 * </pre>
 */
public final class IrRdwkTypeStructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.IrRdwkTypeStruct value;

public IrRdwkTypeStructHolder () {
}

public IrRdwkTypeStructHolder (final itransport.IrRdwkTypeStruct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.IrRdwkTypeStructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.IrRdwkTypeStructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.IrRdwkTypeStructHelper.type();
}
}
