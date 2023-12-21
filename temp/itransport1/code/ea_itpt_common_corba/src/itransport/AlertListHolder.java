package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::AlertList
 * <li> <b>Repository Id</b> IDL:itransport/AlertList:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.structalert&gt AlertList;
 * </pre>
 */
public final class AlertListHolder implements org.omg.CORBA.portable.Streamable {
public itransport.structalert[] value;

public AlertListHolder () {
}

public AlertListHolder (final itransport.structalert[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.AlertListHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.AlertListHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.AlertListHelper.type();
}
}
