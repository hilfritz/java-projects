package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::structalert
 * <li> <b>Repository Id</b> IDL:itransport/structalert:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct structalert {
  ...
};
 * </pre>
 */
public final class structalertHolder implements org.omg.CORBA.portable.Streamable {
public itransport.structalert value;

public structalertHolder () {
}

public structalertHolder (final itransport.structalert _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.structalertHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.structalertHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.structalertHelper.type();
}
}
