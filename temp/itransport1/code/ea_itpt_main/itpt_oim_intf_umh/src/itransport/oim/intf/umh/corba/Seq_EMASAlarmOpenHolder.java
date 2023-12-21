package itransport.oim.intf.umh.corba;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "itpt_umh.idl"
 * <li> <b>IDL Name</b>      ::UMH::Seq_EMASAlarmOpen
 * <li> <b>Repository Id</b> IDL:UMH/Seq_EMASAlarmOpen:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltUMH.EMASAlarmOpen&gt Seq_EMASAlarmOpen;
 * </pre>
 */
public final class Seq_EMASAlarmOpenHolder implements org.omg.CORBA.portable.Streamable {
public itransport.oim.intf.umh.corba.GenericAlarmOpen[] value;

public Seq_EMASAlarmOpenHolder () {
}

public Seq_EMASAlarmOpenHolder (final itransport.oim.intf.umh.corba.GenericAlarmOpen[] _vis_value) {
  this.value = _vis_value;
}

@Override
public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.oim.intf.umh.corba.Seq_EMASAlarmOpenHelper.read(input);
}

@Override
public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.oim.intf.umh.corba.Seq_EMASAlarmOpenHelper.write(output, value);
}

@Override
public org.omg.CORBA.TypeCode _type () {
  return itransport.oim.intf.umh.corba.Seq_EMASAlarmOpenHelper.type();
}
}
