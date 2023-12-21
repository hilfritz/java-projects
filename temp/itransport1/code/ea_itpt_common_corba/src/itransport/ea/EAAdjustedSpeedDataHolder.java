package itransport.ea;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL_ea.idl"
 * <li> <b>IDL Name</b>      ::itransport::ea::EAAdjustedSpeedData
 * <li> <b>Repository Id</b> IDL:itransport/ea/EAAdjustedSpeedData:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct EAAdjustedSpeedData {
  ...
};
 * </pre>
 */
public final class EAAdjustedSpeedDataHolder implements org.omg.CORBA.portable.Streamable {
public itransport.ea.EAAdjustedSpeedData value;

public EAAdjustedSpeedDataHolder () {
}

public EAAdjustedSpeedDataHolder (final itransport.ea.EAAdjustedSpeedData _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.ea.EAAdjustedSpeedDataHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.ea.EAAdjustedSpeedDataHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.ea.EAAdjustedSpeedDataHelper.type();
}
}
