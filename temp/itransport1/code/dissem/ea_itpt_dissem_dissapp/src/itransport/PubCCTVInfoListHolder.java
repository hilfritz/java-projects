package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "C:/Users/tphang/Documents/RP147/Code/ea_itpt_main/itpt_common_corba/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::PubCCTVInfoList
 * <li> <b>Repository Id</b> IDL:itransport/PubCCTVInfoList:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.structPubCCTVInfo&gt PubCCTVInfoList;
 * </pre>
 */
public final class PubCCTVInfoListHolder implements org.omg.CORBA.portable.Streamable {
public itransport.structPubCCTVInfo[] value;

public PubCCTVInfoListHolder () {
}

public PubCCTVInfoListHolder (final itransport.structPubCCTVInfo[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.PubCCTVInfoListHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.PubCCTVInfoListHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.PubCCTVInfoListHelper.type();
}
}
