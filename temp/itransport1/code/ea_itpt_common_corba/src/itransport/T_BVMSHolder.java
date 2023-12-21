package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_st_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::T_BVMS
 * <li> <b>Repository Id</b> IDL:itransport/T_BVMS:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct T_BVMS {
  ...
};
 * </pre>
 */
public final class T_BVMSHolder implements org.omg.CORBA.portable.Streamable {
public itransport.T_BVMS value;

public T_BVMSHolder () {
}

public T_BVMSHolder (final itransport.T_BVMS _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.T_BVMSHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.T_BVMSHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.T_BVMSHelper.type();
}
}
