package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "C:/workspaces/lta.rp147/itpt_main/itpt_common_corba/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::structNEAWeatherData
 * <li> <b>Repository Id</b> IDL:itransport/structNEAWeatherData:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct structNEAWeatherData {
  ...
};
 * </pre>
 */
public final class structNEAWeatherDataHolder implements org.omg.CORBA.portable.Streamable {
public itransport.structNEAWeatherData value;

public structNEAWeatherDataHolder () {
}

public structNEAWeatherDataHolder (final itransport.structNEAWeatherData _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.structNEAWeatherDataHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.structNEAWeatherDataHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.structNEAWeatherDataHelper.type();
}
}
