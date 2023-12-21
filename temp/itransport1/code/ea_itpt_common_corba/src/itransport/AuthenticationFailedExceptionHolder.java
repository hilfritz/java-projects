package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::AuthenticationFailedException
 * <li> <b>Repository Id</b> IDL:itransport/AuthenticationFailedException:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * exception AuthenticationFailedException {
  ...
};
 * </pre>
 */
public final class AuthenticationFailedExceptionHolder implements org.omg.CORBA.portable.Streamable {
public itransport.AuthenticationFailedException value;

public AuthenticationFailedExceptionHolder () {
}

public AuthenticationFailedExceptionHolder (final itransport.AuthenticationFailedException _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.AuthenticationFailedExceptionHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.AuthenticationFailedExceptionHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.AuthenticationFailedExceptionHelper.type();
}
}
