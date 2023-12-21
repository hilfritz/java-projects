package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_st_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::T_SVMS
 * <li> <b>Repository Id</b> IDL:itransport/T_SVMS:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct T_SVMS {
  ...
};
 * </pre>
 */
public final class T_SVMSHolder implements org.omg.CORBA.portable.Streamable {
public itransport.T_SVMS value;

public T_SVMSHolder () {
}

public T_SVMSHolder (final itransport.T_SVMS _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.T_SVMSHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.T_SVMSHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.T_SVMSHelper.type();
}
}
