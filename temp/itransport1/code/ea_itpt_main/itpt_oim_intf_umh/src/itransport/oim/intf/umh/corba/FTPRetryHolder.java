package itransport.oim.intf.umh.corba;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "itpt_umh.idl"
 * <li> <b>IDL Name</b>      ::UMH::FTPRetry
 * <li> <b>Repository Id</b> IDL:UMH/FTPRetry:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct FTPRetry {
  ...
};
 * </pre>
 */
public final class FTPRetryHolder implements org.omg.CORBA.portable.Streamable {
public itransport.oim.intf.umh.corba.FTPRetry value;

public FTPRetryHolder () {
}

public FTPRetryHolder (final itransport.oim.intf.umh.corba.FTPRetry _vis_value) {
  this.value = _vis_value;
}

@Override
public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.oim.intf.umh.corba.FTPRetryHelper.read(input);
}

@Override
public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.oim.intf.umh.corba.FTPRetryHelper.write(output, value);
}

@Override
public org.omg.CORBA.TypeCode _type () {
  return itransport.oim.intf.umh.corba.FTPRetryHelper.type();
}
}
