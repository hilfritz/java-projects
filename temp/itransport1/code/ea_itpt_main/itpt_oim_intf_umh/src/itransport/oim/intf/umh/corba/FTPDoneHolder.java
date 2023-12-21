package itransport.oim.intf.umh.corba;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "itpt_umh.idl"
 * <li> <b>IDL Name</b>      ::UMH::FTPDone
 * <li> <b>Repository Id</b> IDL:UMH/FTPDone:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct FTPDone {
  ...
};
 * </pre>
 */
public final class FTPDoneHolder implements org.omg.CORBA.portable.Streamable {
public itransport.oim.intf.umh.corba.FTPDone value;

public FTPDoneHolder () {
}

public FTPDoneHolder (final itransport.oim.intf.umh.corba.FTPDone _vis_value) {
  this.value = _vis_value;
}

@Override
public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.oim.intf.umh.corba.FTPDoneHelper.read(input);
}

@Override
public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.oim.intf.umh.corba.FTPDoneHelper.write(output, value);
}

@Override
public org.omg.CORBA.TypeCode _type () {
  return itransport.oim.intf.umh.corba.FTPDoneHelper.type();
}
}
