package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_st_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::Traffic_Alert_ST
 * <li> <b>Repository Id</b> IDL:itransport/Traffic_Alert_ST:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct Traffic_Alert_ST {
  ...
};
 * </pre>
 */
public final class Traffic_Alert_STHolder implements org.omg.CORBA.portable.Streamable {
public itransport.Traffic_Alert_ST value;

public Traffic_Alert_STHolder () {
}

public Traffic_Alert_STHolder (final itransport.Traffic_Alert_ST _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.Traffic_Alert_STHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.Traffic_Alert_STHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.Traffic_Alert_STHelper.type();
}
}
