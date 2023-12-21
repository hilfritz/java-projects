package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::TTThresholdStruct
 * <li> <b>Repository Id</b> IDL:itransport/TTThresholdStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct TTThresholdStruct {
  ...
};
 * </pre>
 */
public final class TTThresholdStructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.TTThresholdStruct value;

public TTThresholdStructHolder () {
}

public TTThresholdStructHolder (final itransport.TTThresholdStruct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.TTThresholdStructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.TTThresholdStructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.TTThresholdStructHelper.type();
}
}
