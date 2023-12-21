package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::PointList
 * <li> <b>Repository Id</b> IDL:itransport/PointList:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.structPoint&gt PointList;
 * </pre>
 */
public final class PointListHolder implements org.omg.CORBA.portable.Streamable {
public itransport.structPoint[] value;

public PointListHolder () {
}

public PointListHolder (final itransport.structPoint[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.PointListHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.PointListHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.PointListHelper.type();
}
}
