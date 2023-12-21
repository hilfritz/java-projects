package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::PartnerData
 * <li> <b>Repository Id</b> IDL:itransport/PartnerData:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct PartnerData {
  ...
};
 * </pre>
 */
public final class PartnerDataHolder implements org.omg.CORBA.portable.Streamable {
public itransport.PartnerData value;

public PartnerDataHolder () {
}

public PartnerDataHolder (final itransport.PartnerData _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.PartnerDataHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.PartnerDataHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.PartnerDataHelper.type();
}
}
