package itransport.oim.intf.umh.corba;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "itpt_umh.idl"
 * <li> <b>IDL Name</b>      ::UMH::Seq_GLIDEAlarmClose
 * <li> <b>Repository Id</b> IDL:UMH/Seq_GLIDEAlarmClose:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltUMH.GLIDEAlarmClose&gt Seq_GLIDEAlarmClose;
 * </pre>
 */
public final class Seq_GLIDEAlarmCloseHolder implements org.omg.CORBA.portable.Streamable {
public itransport.oim.intf.umh.corba.GenericAlarmClose[] value;

public Seq_GLIDEAlarmCloseHolder () {
}

public Seq_GLIDEAlarmCloseHolder (final itransport.oim.intf.umh.corba.GenericAlarmClose[] _vis_value) {
  this.value = _vis_value;
}

@Override
public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.oim.intf.umh.corba.Seq_GLIDEAlarmCloseHelper.read(input);
}

@Override
public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.oim.intf.umh.corba.Seq_GLIDEAlarmCloseHelper.write(output, value);
}

@Override
public org.omg.CORBA.TypeCode _type () {
  return itransport.oim.intf.umh.corba.Seq_GLIDEAlarmCloseHelper.type();
}
}
