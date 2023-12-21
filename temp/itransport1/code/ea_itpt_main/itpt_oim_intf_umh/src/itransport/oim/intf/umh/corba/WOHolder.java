package itransport.oim.intf.umh.corba;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "itpt_umh.idl"
 * <li> <b>IDL Name</b>      ::UMH::WO
 * <li> <b>Repository Id</b> IDL:UMH/WO:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct WO {
  ...
};
 * </pre>
 */
public final class WOHolder implements org.omg.CORBA.portable.Streamable {
public itransport.oim.intf.umh.corba.WO value;

public WOHolder () {
}

public WOHolder (final itransport.oim.intf.umh.corba.WO _vis_value) {
  this.value = _vis_value;
}

@Override
public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.oim.intf.umh.corba.WOHelper.read(input);
}

@Override
public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.oim.intf.umh.corba.WOHelper.write(output, value);
}

@Override
public org.omg.CORBA.TypeCode _type () {
  return itransport.oim.intf.umh.corba.WOHelper.type();
}
}
