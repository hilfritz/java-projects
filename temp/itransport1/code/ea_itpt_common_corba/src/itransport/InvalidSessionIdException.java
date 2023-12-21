package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::InvalidSessionIdException
 * <li> <b>Repository Id</b> IDL:itransport/InvalidSessionIdException:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * exception InvalidSessionIdException {
  ...
};
 * </pre>
 */
public final class InvalidSessionIdException extends org.omg.CORBA.UserException {

  public InvalidSessionIdException () {
    super(itransport.InvalidSessionIdExceptionHelper.id());
  }

  public InvalidSessionIdException (java.lang.String _reason) {
    super(itransport.InvalidSessionIdExceptionHelper.id() + ' ' + _reason);
    
  }

  public java.lang.String toString () {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("exception itransport.InvalidSessionIdException {");
    _ret.append("}");
    return _ret.toString();
  }

}
