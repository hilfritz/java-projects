package itransport.oim.intf.umh.corba;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "itpt_umh.idl"
 * <li> <b>IDL Name</b>      ::UMH::Seq_GLIDEAlarmOpen
 * <li> <b>Repository Id</b> IDL:UMH/Seq_GLIDEAlarmOpen:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltUMH.GLIDEAlarmOpen&gt Seq_GLIDEAlarmOpen;
 * </pre>
 */
public final class Seq_GLIDEAlarmOpenHolder implements org.omg.CORBA.portable.Streamable {
public itransport.oim.intf.umh.corba.GenericAlarmOpen[] value;

public Seq_GLIDEAlarmOpenHolder () {
}

public Seq_GLIDEAlarmOpenHolder (final itransport.oim.intf.umh.corba.GenericAlarmOpen[] _vis_value) {
  this.value = _vis_value;
}

@Override
public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.oim.intf.umh.corba.Seq_GLIDEAlarmOpenHelper.read(input);
}

@Override
public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.oim.intf.umh.corba.Seq_GLIDEAlarmOpenHelper.write(output, value);
}

@Override
public org.omg.CORBA.TypeCode _type () {
  return itransport.oim.intf.umh.corba.Seq_GLIDEAlarmOpenHelper.type();
}
}
