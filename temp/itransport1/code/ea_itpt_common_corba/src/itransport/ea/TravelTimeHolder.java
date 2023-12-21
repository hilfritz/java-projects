package itransport.ea;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL_ea.idl"
 * <li> <b>IDL Name</b>      ::itransport::ea::TravelTime
 * <li> <b>Repository Id</b> IDL:itransport/ea/TravelTime:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct TravelTime {
  ...
};
 * </pre>
 */
public final class TravelTimeHolder implements org.omg.CORBA.portable.Streamable {
public itransport.ea.TravelTime value;

public TravelTimeHolder () {
}

public TravelTimeHolder (final itransport.ea.TravelTime _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.ea.TravelTimeHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.ea.TravelTimeHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.ea.TravelTimeHelper.type();
}
}
