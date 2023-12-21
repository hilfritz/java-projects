package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SADSStruct
 * <li> <b>Repository Id</b> IDL:itransport/SADSStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SADSStruct {
  ...
};
 * </pre>
 */
public final class SADSStructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.SADSStruct value;

public SADSStructHolder () {
}

public SADSStructHolder (final itransport.SADSStruct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.SADSStructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.SADSStructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.SADSStructHelper.type();
}
}
