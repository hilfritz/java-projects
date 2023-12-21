package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IrEntranceStruct
 * <li> <b>Repository Id</b> IDL:itransport/IrEntranceStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IrEntranceStruct {
  ...
};
 * </pre>
 */
public final class IrEntranceStructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.IrEntranceStruct value;

public IrEntranceStructHolder () {
}

public IrEntranceStructHolder (final itransport.IrEntranceStruct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.IrEntranceStructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.IrEntranceStructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.IrEntranceStructHelper.type();
}
}
