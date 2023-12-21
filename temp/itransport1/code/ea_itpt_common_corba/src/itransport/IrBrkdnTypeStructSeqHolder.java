package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IrBrkdnTypeStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/IrBrkdnTypeStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.IrBrkdnTypeStruct&gt IrBrkdnTypeStructSeq;
 * </pre>
 */
public final class IrBrkdnTypeStructSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.IrBrkdnTypeStruct[] value;

public IrBrkdnTypeStructSeqHolder () {
}

public IrBrkdnTypeStructSeqHolder (final itransport.IrBrkdnTypeStruct[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.IrBrkdnTypeStructSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.IrBrkdnTypeStructSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.IrBrkdnTypeStructSeqHelper.type();
}
}
