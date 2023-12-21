package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IrPlantFailureStruct
 * <li> <b>Repository Id</b> IDL:itransport/IrPlantFailureStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IrPlantFailureStruct {
  ...
};
 * </pre>
 */
public final class IrPlantFailureStructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.IrPlantFailureStruct value;

public IrPlantFailureStructHolder () {
}

public IrPlantFailureStructHolder (final itransport.IrPlantFailureStruct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.IrPlantFailureStructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.IrPlantFailureStructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.IrPlantFailureStructHelper.type();
}
}
