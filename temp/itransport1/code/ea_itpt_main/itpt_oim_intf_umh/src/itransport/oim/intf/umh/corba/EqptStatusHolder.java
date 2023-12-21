package itransport.oim.intf.umh.corba;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "itpt_umh.idl"
 * <li> <b>IDL Name</b>      ::UMH::EqptStatus
 * <li> <b>Repository Id</b> IDL:UMH/EqptStatus:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct EqptStatus {
  ...
};
 * </pre>
 */
public final class EqptStatusHolder implements org.omg.CORBA.portable.Streamable {
public itransport.oim.intf.umh.corba.EqptStatus value;

public EqptStatusHolder () {
}

public EqptStatusHolder (final itransport.oim.intf.umh.corba.EqptStatus _vis_value) {
  this.value = _vis_value;
}

@Override
public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.oim.intf.umh.corba.EqptStatusHelper.read(input);
}

@Override
public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.oim.intf.umh.corba.EqptStatusHelper.write(output, value);
}

@Override
public org.omg.CORBA.TypeCode _type () {
  return itransport.oim.intf.umh.corba.EqptStatusHelper.type();
}
}
