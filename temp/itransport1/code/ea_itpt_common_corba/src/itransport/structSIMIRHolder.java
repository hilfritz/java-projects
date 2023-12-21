package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::structSIMIR
 * <li> <b>Repository Id</b> IDL:itransport/structSIMIR:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct structSIMIR {
  ...
};
 * </pre>
 */
public final class structSIMIRHolder implements org.omg.CORBA.portable.Streamable {
public itransport.structSIMIR value;

public structSIMIRHolder () {
}

public structSIMIRHolder (final itransport.structSIMIR _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.structSIMIRHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.structSIMIRHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.structSIMIRHelper.type();
}
}
