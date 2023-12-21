package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "C:/RP147_WORKSPACE/ea_main_CR/itpt_common_corba/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::DisseIncidentList
 * <li> <b>Repository Id</b> IDL:itransport/DisseIncidentList:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.structDisseIncident&gt DisseIncidentList;
 * </pre>
 */
public final class DisseIncidentListHolder implements org.omg.CORBA.portable.Streamable {
public itransport.structDisseIncident[] value;

public DisseIncidentListHolder () {
}

public DisseIncidentListHolder (final itransport.structDisseIncident[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.DisseIncidentListHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.DisseIncidentListHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.DisseIncidentListHelper.type();
}
}
