package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::ACU_Status_ST
 * <li> <b>Repository Id</b> IDL:itransport/ACU_Status_ST:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct ACU_Status_ST {
  ...
};
 * </pre>
 */
public final class ACU_Status_STHolder implements org.omg.CORBA.portable.Streamable {
public itransport.ACU_Status_ST value;

public ACU_Status_STHolder () {
}

public ACU_Status_STHolder (final itransport.ACU_Status_ST _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.ACU_Status_STHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.ACU_Status_STHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.ACU_Status_STHelper.type();
}
}
