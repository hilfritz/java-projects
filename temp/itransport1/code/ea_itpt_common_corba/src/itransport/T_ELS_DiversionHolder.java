package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas2_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::T_ELS_Diversion
 * <li> <b>Repository Id</b> IDL:itransport/T_ELS_Diversion:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct T_ELS_Diversion {
  ...
};
 * </pre>
 */
public final class T_ELS_DiversionHolder implements org.omg.CORBA.portable.Streamable {
public itransport.T_ELS_Diversion value;

public T_ELS_DiversionHolder () {
}

public T_ELS_DiversionHolder (final itransport.T_ELS_Diversion _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.T_ELS_DiversionHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.T_ELS_DiversionHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.T_ELS_DiversionHelper.type();
}
}
