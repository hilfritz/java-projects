package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::EWayConfigStruct
 * <li> <b>Repository Id</b> IDL:itransport/EWayConfigStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct EWayConfigStruct {
  ...
};
 * </pre>
 */
public final class EWayConfigStructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.EWayConfigStruct value;

public EWayConfigStructHolder () {
}

public EWayConfigStructHolder (final itransport.EWayConfigStruct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.EWayConfigStructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.EWayConfigStructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.EWayConfigStructHelper.type();
}
}
