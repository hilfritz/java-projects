package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas2_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::T_CMD
 * <li> <b>Repository Id</b> IDL:itransport/T_CMD:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct T_CMD {
  ...
};
 * </pre>
 */
public final class T_CMDHolder implements org.omg.CORBA.portable.Streamable {
public itransport.T_CMD value;

public T_CMDHolder () {
}

public T_CMDHolder (final itransport.T_CMD _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.T_CMDHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.T_CMDHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.T_CMDHelper.type();
}
}
