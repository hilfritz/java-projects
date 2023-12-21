package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SIDetStruct
 * <li> <b>Repository Id</b> IDL:itransport/SIDetStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SIDetStruct {
  ...
};
 * </pre>
 */
public final class SIDetStructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.SIDetStruct value;

public SIDetStructHolder () {
}

public SIDetStructHolder (final itransport.SIDetStruct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.SIDetStructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.SIDetStructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.SIDetStructHelper.type();
}
}
