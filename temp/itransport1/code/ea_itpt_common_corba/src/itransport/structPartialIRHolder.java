package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::structPartialIR
 * <li> <b>Repository Id</b> IDL:itransport/structPartialIR:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct structPartialIR {
  ...
};
 * </pre>
 */
public final class structPartialIRHolder implements org.omg.CORBA.portable.Streamable {
public itransport.structPartialIR value;

public structPartialIRHolder () {
}

public structPartialIRHolder (final itransport.structPartialIR _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.structPartialIRHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.structPartialIRHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.structPartialIRHelper.type();
}
}
