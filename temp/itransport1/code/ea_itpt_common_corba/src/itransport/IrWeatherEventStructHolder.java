package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IrWeatherEventStruct
 * <li> <b>Repository Id</b> IDL:itransport/IrWeatherEventStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IrWeatherEventStruct {
  ...
};
 * </pre>
 */
public final class IrWeatherEventStructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.IrWeatherEventStruct value;

public IrWeatherEventStructHolder () {
}

public IrWeatherEventStructHolder (final itransport.IrWeatherEventStruct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.IrWeatherEventStructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.IrWeatherEventStructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.IrWeatherEventStructHelper.type();
}
}
