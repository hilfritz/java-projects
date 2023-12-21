package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas2_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::T_SCN
 * <li> <b>Repository Id</b> IDL:itransport/T_SCN:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct T_SCN {
  ...
};
 * </pre>
 */
public final class T_SCNHolder implements org.omg.CORBA.portable.Streamable {
public itransport.T_SCN value;

public T_SCNHolder () {
}

public T_SCNHolder (final itransport.T_SCN _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.T_SCNHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.T_SCNHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.T_SCNHelper.type();
}
}
