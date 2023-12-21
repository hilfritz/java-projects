package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IrTrafficStateStruct
 * <li> <b>Repository Id</b> IDL:itransport/IrTrafficStateStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IrTrafficStateStruct {
  ...
};
 * </pre>
 */
public final class IrTrafficStateStructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.IrTrafficStateStruct value;

public IrTrafficStateStructHolder () {
}

public IrTrafficStateStructHolder (final itransport.IrTrafficStateStruct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.IrTrafficStateStructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.IrTrafficStateStructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.IrTrafficStateStructHelper.type();
}
}
