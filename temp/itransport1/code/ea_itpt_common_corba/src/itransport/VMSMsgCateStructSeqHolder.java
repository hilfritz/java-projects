package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::VMSMsgCateStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/VMSMsgCateStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.VMSMsgCateStruct&gt VMSMsgCateStructSeq;
 * </pre>
 */
public final class VMSMsgCateStructSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.VMSMsgCateStruct[] value;

public VMSMsgCateStructSeqHolder () {
}

public VMSMsgCateStructSeqHolder (final itransport.VMSMsgCateStruct[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.VMSMsgCateStructSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.VMSMsgCateStructSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.VMSMsgCateStructSeqHelper.type();
}
}
