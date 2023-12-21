package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SASIStruct
 * <li> <b>Repository Id</b> IDL:itransport/SASIStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SASIStruct {
  ...
};
 * </pre>
 */
public final class SASIStructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.SASIStruct value;

public SASIStructHolder () {
}

public SASIStructHolder (final itransport.SASIStruct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.SASIStructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.SASIStructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.SASIStructHelper.type();
}
}
