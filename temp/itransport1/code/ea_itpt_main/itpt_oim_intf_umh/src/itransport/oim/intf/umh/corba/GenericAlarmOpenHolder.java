package itransport.oim.intf.umh.corba;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "itpt_umh.idl"
 * <li> <b>IDL Name</b>      ::UMH::GenericAlarmOpen
 * <li> <b>Repository Id</b> IDL:UMH/GenericAlarmOpen:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct GenericAlarmOpen {
  ...
};
 * </pre>
 */
public final class GenericAlarmOpenHolder implements org.omg.CORBA.portable.Streamable {
public itransport.oim.intf.umh.corba.GenericAlarmOpen value;

public GenericAlarmOpenHolder () {
}

public GenericAlarmOpenHolder (final itransport.oim.intf.umh.corba.GenericAlarmOpen _vis_value) {
  this.value = _vis_value;
}

@Override
public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.oim.intf.umh.corba.GenericAlarmOpenHelper.read(input);
}

@Override
public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.oim.intf.umh.corba.GenericAlarmOpenHelper.write(output, value);
}

@Override
public org.omg.CORBA.TypeCode _type () {
  return itransport.oim.intf.umh.corba.GenericAlarmOpenHelper.type();
}
}
