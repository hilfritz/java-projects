package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas2_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::T_TTD
 * <li> <b>Repository Id</b> IDL:itransport/T_TTD:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct T_TTD {
  ...
};
 * </pre>
 */
public final class T_TTDHolder implements org.omg.CORBA.portable.Streamable {
public itransport.T_TTD value;

public T_TTDHolder () {
}

public T_TTDHolder (final itransport.T_TTD _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.T_TTDHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.T_TTDHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.T_TTDHelper.type();
}
}
