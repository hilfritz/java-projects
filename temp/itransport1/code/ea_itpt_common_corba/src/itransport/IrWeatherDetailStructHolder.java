package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IrWeatherDetailStruct
 * <li> <b>Repository Id</b> IDL:itransport/IrWeatherDetailStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IrWeatherDetailStruct {
  ...
};
 * </pre>
 */
public final class IrWeatherDetailStructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.IrWeatherDetailStruct value;

public IrWeatherDetailStructHolder () {
}

public IrWeatherDetailStructHolder (final itransport.IrWeatherDetailStruct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.IrWeatherDetailStructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.IrWeatherDetailStructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.IrWeatherDetailStructHelper.type();
}
}
