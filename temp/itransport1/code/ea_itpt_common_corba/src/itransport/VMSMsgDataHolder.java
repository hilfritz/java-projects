package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::VMSMsgData
 * <li> <b>Repository Id</b> IDL:itransport/VMSMsgData:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct VMSMsgData {
  ...
};
 * </pre>
 */
public final class VMSMsgDataHolder implements org.omg.CORBA.portable.Streamable {
public itransport.VMSMsgData value;

public VMSMsgDataHolder () {
}

public VMSMsgDataHolder (final itransport.VMSMsgData _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.VMSMsgDataHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.VMSMsgDataHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.VMSMsgDataHelper.type();
}
}
