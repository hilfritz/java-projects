package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IWFuncConfigStruct
 * <li> <b>Repository Id</b> IDL:itransport/IWFuncConfigStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IWFuncConfigStruct {
  ...
};
 * </pre>
 */
public final class IWFuncConfigStructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.IWFuncConfigStruct value;

public IWFuncConfigStructHolder () {
}

public IWFuncConfigStructHolder (final itransport.IWFuncConfigStruct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.IWFuncConfigStructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.IWFuncConfigStructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.IWFuncConfigStructHelper.type();
}
}
