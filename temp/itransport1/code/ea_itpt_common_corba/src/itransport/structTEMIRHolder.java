package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::structTEMIR
 * <li> <b>Repository Id</b> IDL:itransport/structTEMIR:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct structTEMIR {
  ...
};
 * </pre>
 */
public final class structTEMIRHolder implements org.omg.CORBA.portable.Streamable {
public itransport.structTEMIR value;

public structTEMIRHolder () {
}

public structTEMIRHolder (final itransport.structTEMIR _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.structTEMIRHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.structTEMIRHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.structTEMIRHelper.type();
}
}
