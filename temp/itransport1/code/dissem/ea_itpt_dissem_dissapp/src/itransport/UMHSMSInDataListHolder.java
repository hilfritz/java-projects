package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "C:/RP147_WORKSPACE/ea_main_CR/itpt_common_corba/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::UMHSMSInDataList
 * <li> <b>Repository Id</b> IDL:itransport/UMHSMSInDataList:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.structUMHSMSInData&gt UMHSMSInDataList;
 * </pre>
 */
public final class UMHSMSInDataListHolder implements org.omg.CORBA.portable.Streamable {
public itransport.structUMHSMSInData[] value;

public UMHSMSInDataListHolder () {
}

public UMHSMSInDataListHolder (final itransport.structUMHSMSInData[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.UMHSMSInDataListHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.UMHSMSInDataListHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.UMHSMSInDataListHelper.type();
}
}
