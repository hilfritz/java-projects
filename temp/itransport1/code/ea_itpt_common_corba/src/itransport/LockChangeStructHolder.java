package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::LockChangeStruct
 * <li> <b>Repository Id</b> IDL:itransport/LockChangeStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct LockChangeStruct {
  ...
};
 * </pre>
 */
public final class LockChangeStructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.LockChangeStruct value;

public LockChangeStructHolder () {
}

public LockChangeStructHolder (final itransport.LockChangeStruct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.LockChangeStructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.LockChangeStructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.LockChangeStructHelper.type();
}
}
