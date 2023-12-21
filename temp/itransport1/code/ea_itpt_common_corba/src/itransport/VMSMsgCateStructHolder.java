package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::VMSMsgCateStruct
 * <li> <b>Repository Id</b> IDL:itransport/VMSMsgCateStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct VMSMsgCateStruct {
  ...
};
 * </pre>
 */
public final class VMSMsgCateStructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.VMSMsgCateStruct value;

public VMSMsgCateStructHolder () {
}

public VMSMsgCateStructHolder (final itransport.VMSMsgCateStruct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.VMSMsgCateStructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.VMSMsgCateStructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.VMSMsgCateStructHelper.type();
}
}
