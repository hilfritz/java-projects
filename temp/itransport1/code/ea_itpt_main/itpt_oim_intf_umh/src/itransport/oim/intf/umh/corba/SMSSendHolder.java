package itransport.oim.intf.umh.corba;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "itpt_umh.idl"
 * <li> <b>IDL Name</b>      ::UMH::SMSSend
 * <li> <b>Repository Id</b> IDL:UMH/SMSSend:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SMSSend {
  ...
};
 * </pre>
 */
public final class SMSSendHolder implements org.omg.CORBA.portable.Streamable {
public itransport.oim.intf.umh.corba.SMSSend value;

public SMSSendHolder () {
}

public SMSSendHolder (final itransport.oim.intf.umh.corba.SMSSend _vis_value) {
  this.value = _vis_value;
}

@Override
public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.oim.intf.umh.corba.SMSSendHelper.read(input);
}

@Override
public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.oim.intf.umh.corba.SMSSendHelper.write(output, value);
}

@Override
public org.omg.CORBA.TypeCode _type () {
  return itransport.oim.intf.umh.corba.SMSSendHelper.type();
}
}
