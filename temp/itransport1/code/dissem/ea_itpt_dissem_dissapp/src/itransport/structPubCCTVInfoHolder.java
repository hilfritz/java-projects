package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "C:/Users/tphang/Documents/RP147/Code/ea_itpt_main/itpt_common_corba/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::structPubCCTVInfo
 * <li> <b>Repository Id</b> IDL:itransport/structPubCCTVInfo:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct structPubCCTVInfo {
  ...
};
 * </pre>
 */
public final class structPubCCTVInfoHolder implements org.omg.CORBA.portable.Streamable {
public itransport.structPubCCTVInfo value;

public structPubCCTVInfoHolder () {
}

public structPubCCTVInfoHolder (final itransport.structPubCCTVInfo _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.structPubCCTVInfoHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.structPubCCTVInfoHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.structPubCCTVInfoHelper.type();
}
}
