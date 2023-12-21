package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IrPartnerTypeStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/IrPartnerTypeStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.IrPartnerTypeStruct&gt IrPartnerTypeStructSeq;
 * </pre>
 */
public final class IrPartnerTypeStructSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.IrPartnerTypeStruct[] value;

public IrPartnerTypeStructSeqHolder () {
}

public IrPartnerTypeStructSeqHolder (final itransport.IrPartnerTypeStruct[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.IrPartnerTypeStructSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.IrPartnerTypeStructSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.IrPartnerTypeStructSeqHelper.type();
}
}
