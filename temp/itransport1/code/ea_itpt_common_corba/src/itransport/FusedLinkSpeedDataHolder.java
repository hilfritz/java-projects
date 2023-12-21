package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::FusedLinkSpeedData
 * <li> <b>Repository Id</b> IDL:itransport/FusedLinkSpeedData:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct FusedLinkSpeedData {
  ...
};
 * </pre>
 */
public final class FusedLinkSpeedDataHolder implements org.omg.CORBA.portable.Streamable {
public itransport.FusedLinkSpeedData value;

public FusedLinkSpeedDataHolder () {
}

public FusedLinkSpeedDataHolder (final itransport.FusedLinkSpeedData _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.FusedLinkSpeedDataHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.FusedLinkSpeedDataHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.FusedLinkSpeedDataHelper.type();
}
}
