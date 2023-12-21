package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IWUserConfigStruct
 * <li> <b>Repository Id</b> IDL:itransport/IWUserConfigStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IWUserConfigStruct {
  ...
};
 * </pre>
 */
public final class IWUserConfigStructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.IWUserConfigStruct value;

public IWUserConfigStructHolder () {
}

public IWUserConfigStructHolder (final itransport.IWUserConfigStruct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.IWUserConfigStructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.IWUserConfigStructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.IWUserConfigStructHelper.type();
}
}
