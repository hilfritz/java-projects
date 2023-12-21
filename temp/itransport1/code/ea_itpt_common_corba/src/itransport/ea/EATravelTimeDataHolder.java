package itransport.ea;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL_ea.idl"
 * <li> <b>IDL Name</b>      ::itransport::ea::EATravelTimeData
 * <li> <b>Repository Id</b> IDL:itransport/ea/EATravelTimeData:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct EATravelTimeData {
  ...
};
 * </pre>
 */
public final class EATravelTimeDataHolder implements org.omg.CORBA.portable.Streamable {
public itransport.ea.EATravelTimeData value;

public EATravelTimeDataHolder () {
}

public EATravelTimeDataHolder (final itransport.ea.EATravelTimeData _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.ea.EATravelTimeDataHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.ea.EATravelTimeDataHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.ea.EATravelTimeDataHelper.type();
}
}
