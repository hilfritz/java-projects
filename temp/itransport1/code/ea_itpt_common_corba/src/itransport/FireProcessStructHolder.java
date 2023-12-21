package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::FireProcessStruct
 * <li> <b>Repository Id</b> IDL:itransport/FireProcessStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct FireProcessStruct {
  ...
};
 * </pre>
 */
public final class FireProcessStructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.FireProcessStruct value;

public FireProcessStructHolder () {
}

public FireProcessStructHolder (final itransport.FireProcessStruct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.FireProcessStructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.FireProcessStructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.FireProcessStructHelper.type();
}
}
