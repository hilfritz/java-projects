package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::UCDStruct
 * <li> <b>Repository Id</b> IDL:itransport/UCDStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct UCDStruct {
  ...
};
 * </pre>
 */
public final class UCDStructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.UCDStruct value;

public UCDStructHolder () {
}

public UCDStructHolder (final itransport.UCDStruct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.UCDStructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.UCDStructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.UCDStructHelper.type();
}
}
