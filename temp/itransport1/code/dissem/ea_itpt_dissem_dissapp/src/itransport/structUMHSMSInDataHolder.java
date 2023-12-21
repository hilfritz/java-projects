package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "C:/RP147_WORKSPACE/ea_main_CR/itpt_common_corba/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::structUMHSMSInData
 * <li> <b>Repository Id</b> IDL:itransport/structUMHSMSInData:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct structUMHSMSInData {
  ...
};
 * </pre>
 */
public final class structUMHSMSInDataHolder implements org.omg.CORBA.portable.Streamable {
public itransport.structUMHSMSInData value;

public structUMHSMSInDataHolder () {
}

public structUMHSMSInDataHolder (final itransport.structUMHSMSInData _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.structUMHSMSInDataHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.structUMHSMSInDataHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.structUMHSMSInDataHelper.type();
}
}
