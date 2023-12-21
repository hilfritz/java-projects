package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::EMASEqtInfoStruct
 * <li> <b>Repository Id</b> IDL:itransport/EMASEqtInfoStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct EMASEqtInfoStruct {
  ...
};
 * </pre>
 */
public final class EMASEqtInfoStructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.EMASEqtInfoStruct value;

public EMASEqtInfoStructHolder () {
}

public EMASEqtInfoStructHolder (final itransport.EMASEqtInfoStruct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.EMASEqtInfoStructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.EMASEqtInfoStructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.EMASEqtInfoStructHelper.type();
}
}
