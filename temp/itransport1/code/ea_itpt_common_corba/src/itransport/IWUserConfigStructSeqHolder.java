package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IWUserConfigStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/IWUserConfigStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.IWUserConfigStruct&gt IWUserConfigStructSeq;
 * </pre>
 */
public final class IWUserConfigStructSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.IWUserConfigStruct[] value;

public IWUserConfigStructSeqHolder () {
}

public IWUserConfigStructSeqHolder (final itransport.IWUserConfigStruct[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.IWUserConfigStructSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.IWUserConfigStructSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.IWUserConfigStructSeqHelper.type();
}
}
