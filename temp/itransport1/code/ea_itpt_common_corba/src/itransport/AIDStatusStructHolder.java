package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::AIDStatusStruct
 * <li> <b>Repository Id</b> IDL:itransport/AIDStatusStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct AIDStatusStruct {
  ...
};
 * </pre>
 */
public final class AIDStatusStructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.AIDStatusStruct value;

public AIDStatusStructHolder () {
}

public AIDStatusStructHolder (final itransport.AIDStatusStruct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.AIDStatusStructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.AIDStatusStructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.AIDStatusStructHelper.type();
}
}
