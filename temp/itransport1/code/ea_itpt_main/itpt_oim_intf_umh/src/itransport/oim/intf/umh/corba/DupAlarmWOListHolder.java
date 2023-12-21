package itransport.oim.intf.umh.corba;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "itpt_umh.idl"
 * <li> <b>IDL Name</b>      ::UMH::DupAlarmWOList
 * <li> <b>Repository Id</b> IDL:UMH/DupAlarmWOList:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct DupAlarmWOList {
  ...
};
 * </pre>
 */
public final class DupAlarmWOListHolder implements org.omg.CORBA.portable.Streamable {
public itransport.oim.intf.umh.corba.DupAlarmWOList value;

public DupAlarmWOListHolder () {
}

public DupAlarmWOListHolder (final itransport.oim.intf.umh.corba.DupAlarmWOList _vis_value) {
  this.value = _vis_value;
}

@Override
public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.oim.intf.umh.corba.DupAlarmWOListHelper.read(input);
}

@Override
public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.oim.intf.umh.corba.DupAlarmWOListHelper.write(output, value);
}

@Override
public org.omg.CORBA.TypeCode _type () {
  return itransport.oim.intf.umh.corba.DupAlarmWOListHelper.type();
}
}
