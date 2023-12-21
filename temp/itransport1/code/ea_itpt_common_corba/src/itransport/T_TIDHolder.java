package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas2_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::T_TID
 * <li> <b>Repository Id</b> IDL:itransport/T_TID:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct T_TID {
  ...
};
 * </pre>
 */
public final class T_TIDHolder implements org.omg.CORBA.portable.Streamable {
public itransport.T_TID value;

public T_TIDHolder () {
}

public T_TIDHolder (final itransport.T_TID _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.T_TIDHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.T_TIDHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.T_TIDHelper.type();
}
}
