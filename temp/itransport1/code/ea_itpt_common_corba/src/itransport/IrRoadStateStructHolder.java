package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IrRoadStateStruct
 * <li> <b>Repository Id</b> IDL:itransport/IrRoadStateStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IrRoadStateStruct {
  ...
};
 * </pre>
 */
public final class IrRoadStateStructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.IrRoadStateStruct value;

public IrRoadStateStructHolder () {
}

public IrRoadStateStructHolder (final itransport.IrRoadStateStruct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.IrRoadStateStructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.IrRoadStateStructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.IrRoadStateStructHelper.type();
}
}
