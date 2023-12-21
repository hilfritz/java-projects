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
public final class InvalidSessionIdExceptionHolder implements org.omg.CORBA.portable.Streamable {
public itransport.InvalidSessionIdException value;

public InvalidSessionIdExceptionHolder () {
}

public InvalidSessionIdExceptionHolder (final itransport.InvalidSessionIdException _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.InvalidSessionIdExceptionHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.InvalidSessionIdExceptionHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.InvalidSessionIdExceptionHelper.type();
}
}
