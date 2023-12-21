package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas2_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::T_TMD
 * <li> <b>Repository Id</b> IDL:itransport/T_TMD:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct T_TMD {
  ...
};
 * </pre>
 */
public final class T_TMDHolder implements org.omg.CORBA.portable.Streamable {
public itransport.T_TMD value;

public T_TMDHolder () {
}

public T_TMDHolder (final itransport.T_TMD _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.T_TMDHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.T_TMDHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.T_TMDHelper.type();
}
}
