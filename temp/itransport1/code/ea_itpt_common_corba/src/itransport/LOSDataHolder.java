package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::LOSData
 * <li> <b>Repository Id</b> IDL:itransport/LOSData:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct LOSData {
  ...
};
 * </pre>
 */
public final class LOSDataHolder implements org.omg.CORBA.portable.Streamable {
public itransport.LOSData value;

public LOSDataHolder () {
}

public LOSDataHolder (final itransport.LOSData _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.LOSDataHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.LOSDataHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.LOSDataHelper.type();
}
}
