package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas2_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::T_SCN_PROG
 * <li> <b>Repository Id</b> IDL:itransport/T_SCN_PROG:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct T_SCN_PROG {
  ...
};
 * </pre>
 */
public final class T_SCN_PROGHolder implements org.omg.CORBA.portable.Streamable {
public itransport.T_SCN_PROG value;

public T_SCN_PROGHolder () {
}

public T_SCN_PROGHolder (final itransport.T_SCN_PROG _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.T_SCN_PROGHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.T_SCN_PROGHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.T_SCN_PROGHelper.type();
}
}
