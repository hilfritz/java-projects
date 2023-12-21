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
public final class AuthenticationFailedException extends org.omg.CORBA.UserException {

  public AuthenticationFailedException () {
    super(itransport.AuthenticationFailedExceptionHelper.id());
  }

  public AuthenticationFailedException (java.lang.String _reason) {
    super(itransport.AuthenticationFailedExceptionHelper.id() + ' ' + _reason);
    
  }

  public java.lang.String toString () {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("exception itransport.AuthenticationFailedException {");
    _ret.append("}");
    return _ret.toString();
  }

}
