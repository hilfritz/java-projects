package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::structAIDTrafficAlert
 * <li> <b>Repository Id</b> IDL:itransport/structAIDTrafficAlert:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct structAIDTrafficAlert {
  ...
};
 * </pre>
 */
public final class structAIDTrafficAlertHolder implements org.omg.CORBA.portable.Streamable {
public itransport.structAIDTrafficAlert value;

public structAIDTrafficAlertHolder () {
}

public structAIDTrafficAlertHolder (final itransport.structAIDTrafficAlert _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.structAIDTrafficAlertHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.structAIDTrafficAlertHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.structAIDTrafficAlertHelper.type();
}
}
