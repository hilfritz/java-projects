package itransport.ea;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL_ea.idl"
 * <li> <b>IDL Name</b>      ::itransport::ea::PGSInfoData
 * <li> <b>Repository Id</b> IDL:itransport/ea/PGSInfoData:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct PGSInfoData {
  ...
};
 * </pre>
 */
public final class PGSInfoDataHolder implements org.omg.CORBA.portable.Streamable {
public itransport.ea.PGSInfoData value;

public PGSInfoDataHolder () {
}

public PGSInfoDataHolder (final itransport.ea.PGSInfoData _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.ea.PGSInfoDataHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.ea.PGSInfoDataHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.ea.PGSInfoDataHelper.type();
}
}
