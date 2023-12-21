package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::IncidentList
 * <li> <b>Repository Id</b> IDL:itransport/IncidentList:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.structincident&gt IncidentList;
 * </pre>
 */
public final class IncidentListHolder implements org.omg.CORBA.portable.Streamable {
public itransport.structincident[] value;

public IncidentListHolder () {
}

public IncidentListHolder (final itransport.structincident[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.IncidentListHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.IncidentListHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.IncidentListHelper.type();
}
}
