package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::CMSInfoData
 * <li> <b>Repository Id</b> IDL:itransport/CMSInfoData:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct CMSInfoData {
  ...
};
 * </pre>
 */
public final class CMSInfoDataHolder implements org.omg.CORBA.portable.Streamable {
public itransport.CMSInfoData value;

public CMSInfoDataHolder () {
}

public CMSInfoDataHolder (final itransport.CMSInfoData _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.CMSInfoDataHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.CMSInfoDataHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.CMSInfoDataHelper.type();
}
}
