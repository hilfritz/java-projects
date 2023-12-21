package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::TravelTimeList
 * <li> <b>Repository Id</b> IDL:itransport/TravelTimeList:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.structTravelTime&gt TravelTimeList;
 * </pre>
 */
public final class TravelTimeListHolder implements org.omg.CORBA.portable.Streamable {
public itransport.structTravelTime[] value;

public TravelTimeListHolder () {
}

public TravelTimeListHolder (final itransport.structTravelTime[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.TravelTimeListHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.TravelTimeListHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.TravelTimeListHelper.type();
}
}
