package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::PTZLockStruct
 * <li> <b>Repository Id</b> IDL:itransport/PTZLockStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct PTZLockStruct {
  ...
};
 * </pre>
 */
public final class PTZLockStructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.PTZLockStruct value;

public PTZLockStructHolder () {
}

public PTZLockStructHolder (final itransport.PTZLockStruct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.PTZLockStructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.PTZLockStructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.PTZLockStructHelper.type();
}
}
