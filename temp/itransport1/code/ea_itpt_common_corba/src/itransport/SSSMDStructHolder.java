package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SSSMDStruct
 * <li> <b>Repository Id</b> IDL:itransport/SSSMDStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SSSMDStruct {
  ...
};
 * </pre>
 */
public final class SSSMDStructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.SSSMDStruct value;

public SSSMDStructHolder () {
}

public SSSMDStructHolder (final itransport.SSSMDStruct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.SSSMDStructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.SSSMDStructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.SSSMDStructHelper.type();
}
}
