package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::structPoint
 * <li> <b>Repository Id</b> IDL:itransport/structPoint:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct structPoint {
  ...
};
 * </pre>
 */
public final class structPointHolder implements org.omg.CORBA.portable.Streamable {
public itransport.structPoint value;

public structPointHolder () {
}

public structPointHolder (final itransport.structPoint _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.structPointHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.structPointHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.structPointHelper.type();
}
}
