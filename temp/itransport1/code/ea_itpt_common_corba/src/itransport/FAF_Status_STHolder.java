package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::FAF_Status_ST
 * <li> <b>Repository Id</b> IDL:itransport/FAF_Status_ST:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct FAF_Status_ST {
  ...
};
 * </pre>
 */
public final class FAF_Status_STHolder implements org.omg.CORBA.portable.Streamable {
public itransport.FAF_Status_ST value;

public FAF_Status_STHolder () {
}

public FAF_Status_STHolder (final itransport.FAF_Status_ST _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.FAF_Status_STHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.FAF_Status_STHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.FAF_Status_STHelper.type();
}
}
