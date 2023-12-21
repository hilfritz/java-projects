package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "C:/workspaces/lta.rp147/itpt_main/itpt_common_corba/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::NEAWeatherDataList
 * <li> <b>Repository Id</b> IDL:itransport/NEAWeatherDataList:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.structNEAWeatherData&gt NEAWeatherDataList;
 * </pre>
 */
public final class NEAWeatherDataListHolder implements org.omg.CORBA.portable.Streamable {
public itransport.structNEAWeatherData[] value;

public NEAWeatherDataListHolder () {
}

public NEAWeatherDataListHolder (final itransport.structNEAWeatherData[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.NEAWeatherDataListHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.NEAWeatherDataListHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.NEAWeatherDataListHelper.type();
}
}
