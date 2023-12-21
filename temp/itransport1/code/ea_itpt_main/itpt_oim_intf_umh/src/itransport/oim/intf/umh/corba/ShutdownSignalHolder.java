package itransport.oim.intf.umh.corba;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "itpt_umh.idl"
 * <li> <b>IDL Name</b>      ::UMH::ShutdownSignal
 * <li> <b>Repository Id</b> IDL:UMH/ShutdownSignal:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct ShutdownSignal {
  ...
};
 * </pre>
 */
public final class ShutdownSignalHolder implements org.omg.CORBA.portable.Streamable {
public itransport.oim.intf.umh.corba.ShutdownSignal value;

public ShutdownSignalHolder () {
}

public ShutdownSignalHolder (final itransport.oim.intf.umh.corba.ShutdownSignal _vis_value) {
  this.value = _vis_value;
}

@Override
public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.oim.intf.umh.corba.ShutdownSignalHelper.read(input);
}

@Override
public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.oim.intf.umh.corba.ShutdownSignalHelper.write(output, value);
}

@Override
public org.omg.CORBA.TypeCode _type () {
  return itransport.oim.intf.umh.corba.ShutdownSignalHelper.type();
}
}
