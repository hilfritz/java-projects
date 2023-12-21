package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::TowingData
 * <li> <b>Repository Id</b> IDL:itransport/TowingData:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct TowingData {
  ...
};
 * </pre>
 */
public final class TowingDataHolder implements org.omg.CORBA.portable.Streamable {
public itransport.TowingData value;

public TowingDataHolder () {
}

public TowingDataHolder (final itransport.TowingData _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.TowingDataHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.TowingDataHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.TowingDataHelper.type();
}
}
