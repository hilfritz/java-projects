package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IrTpClearanceStruct
 * <li> <b>Repository Id</b> IDL:itransport/IrTpClearanceStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IrTpClearanceStruct {
  ...
};
 * </pre>
 */
public final class IrTpClearanceStructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.IrTpClearanceStruct value;

public IrTpClearanceStructHolder () {
}

public IrTpClearanceStructHolder (final itransport.IrTpClearanceStruct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.IrTpClearanceStructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.IrTpClearanceStructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.IrTpClearanceStructHelper.type();
}
}
