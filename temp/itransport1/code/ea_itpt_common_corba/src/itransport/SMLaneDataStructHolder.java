package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SMLaneDataStruct
 * <li> <b>Repository Id</b> IDL:itransport/SMLaneDataStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SMLaneDataStruct {
  ...
};
 * </pre>
 */
public final class SMLaneDataStructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.SMLaneDataStruct value;

public SMLaneDataStructHolder () {
}

public SMLaneDataStructHolder (final itransport.SMLaneDataStruct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.SMLaneDataStructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.SMLaneDataStructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.SMLaneDataStructHelper.type();
}
}
