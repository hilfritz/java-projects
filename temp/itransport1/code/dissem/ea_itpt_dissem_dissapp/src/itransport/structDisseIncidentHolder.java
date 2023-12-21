package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "C:/RP147_WORKSPACE/ea_main_CR/itpt_common_corba/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::structDisseIncident
 * <li> <b>Repository Id</b> IDL:itransport/structDisseIncident:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct structDisseIncident {
  ...
};
 * </pre>
 */
public final class structDisseIncidentHolder implements org.omg.CORBA.portable.Streamable {
public itransport.structDisseIncident value;

public structDisseIncidentHolder () {
}

public structDisseIncidentHolder (final itransport.structDisseIncident _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.structDisseIncidentHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.structDisseIncidentHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.structDisseIncidentHelper.type();
}
}
