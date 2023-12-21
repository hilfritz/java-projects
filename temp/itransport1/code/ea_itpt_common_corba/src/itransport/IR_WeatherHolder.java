package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IR_Weather
 * <li> <b>Repository Id</b> IDL:itransport/IR_Weather:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IR_Weather {
  ...
};
 * </pre>
 */
public final class IR_WeatherHolder implements org.omg.CORBA.portable.Streamable {
public itransport.IR_Weather value;

public IR_WeatherHolder () {
}

public IR_WeatherHolder (final itransport.IR_Weather _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.IR_WeatherHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.IR_WeatherHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.IR_WeatherHelper.type();
}
}
