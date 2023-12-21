package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IWUserProfileConfigStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/IWUserProfileConfigStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.IWUserProfileConfigStruct&gt IWUserProfileConfigStructSeq;
 * </pre>
 */
public final class IWUserProfileConfigStructSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.IWUserProfileConfigStruct[] value;

public IWUserProfileConfigStructSeqHolder () {
}

public IWUserProfileConfigStructSeqHolder (final itransport.IWUserProfileConfigStruct[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.IWUserProfileConfigStructSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.IWUserProfileConfigStructSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.IWUserProfileConfigStructSeqHelper.type();
}
}
