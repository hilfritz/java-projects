package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IWUserProfileConfigStruct
 * <li> <b>Repository Id</b> IDL:itransport/IWUserProfileConfigStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IWUserProfileConfigStruct {
  ...
};
 * </pre>
 */
public final class IWUserProfileConfigStructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.IWUserProfileConfigStruct value;

public IWUserProfileConfigStructHolder () {
}

public IWUserProfileConfigStructHolder (final itransport.IWUserProfileConfigStruct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.IWUserProfileConfigStructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.IWUserProfileConfigStructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.IWUserProfileConfigStructHelper.type();
}
}
