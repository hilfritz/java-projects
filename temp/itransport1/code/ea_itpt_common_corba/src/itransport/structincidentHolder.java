package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::structincident
 * <li> <b>Repository Id</b> IDL:itransport/structincident:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct structincident {
  ...
};
 * </pre>
 */
public final class structincidentHolder implements org.omg.CORBA.portable.Streamable {
public itransport.structincident value;

public structincidentHolder () {
}

public structincidentHolder (final itransport.structincident _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.structincidentHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.structincidentHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.structincidentHelper.type();
}
}
