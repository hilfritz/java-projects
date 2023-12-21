package itransport.oim.intf.umh.corba;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "itpt_umh.idl"
 * <li> <b>IDL Name</b>      ::UMH::GenericAlarmClose
 * <li> <b>Repository Id</b> IDL:UMH/GenericAlarmClose:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct GenericAlarmClose {
  ...
};
 * </pre>
 */
public final class GenericAlarmCloseHolder implements org.omg.CORBA.portable.Streamable {
public itransport.oim.intf.umh.corba.GenericAlarmClose value;

public GenericAlarmCloseHolder () {
}

public GenericAlarmCloseHolder (final itransport.oim.intf.umh.corba.GenericAlarmClose _vis_value) {
  this.value = _vis_value;
}

@Override
public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.oim.intf.umh.corba.GenericAlarmCloseHelper.read(input);
}

@Override
public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.oim.intf.umh.corba.GenericAlarmCloseHelper.write(output, value);
}

@Override
public org.omg.CORBA.TypeCode _type () {
  return itransport.oim.intf.umh.corba.GenericAlarmCloseHelper.type();
}
}
