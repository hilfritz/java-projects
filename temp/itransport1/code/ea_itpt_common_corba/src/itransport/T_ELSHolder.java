package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas2_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::T_ELS
 * <li> <b>Repository Id</b> IDL:itransport/T_ELS:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct T_ELS {
  ...
};
 * </pre>
 */
public final class T_ELSHolder implements org.omg.CORBA.portable.Streamable {
public itransport.T_ELS value;

public T_ELSHolder () {
}

public T_ELSHolder (final itransport.T_ELS _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.T_ELSHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.T_ELSHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.T_ELSHelper.type();
}
}
