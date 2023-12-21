package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::LockListStruct
 * <li> <b>Repository Id</b> IDL:itransport/LockListStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct LockListStruct {
  ...
};
 * </pre>
 */
public final class LockListStructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.LockListStruct value;

public LockListStructHolder () {
}

public LockListStructHolder (final itransport.LockListStruct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.LockListStructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.LockListStructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.LockListStructHelper.type();
}
}
