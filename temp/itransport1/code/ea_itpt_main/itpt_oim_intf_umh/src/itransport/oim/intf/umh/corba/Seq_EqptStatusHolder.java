package itransport.oim.intf.umh.corba;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "itpt_umh.idl"
 * <li> <b>IDL Name</b>      ::UMH::Seq_EqptStatus
 * <li> <b>Repository Id</b> IDL:UMH/Seq_EqptStatus:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltUMH.EqptStatus&gt Seq_EqptStatus;
 * </pre>
 */
public final class Seq_EqptStatusHolder implements org.omg.CORBA.portable.Streamable {
public itransport.oim.intf.umh.corba.EqptStatus[] value;

public Seq_EqptStatusHolder () {
}

public Seq_EqptStatusHolder (final itransport.oim.intf.umh.corba.EqptStatus[] _vis_value) {
  this.value = _vis_value;
}

@Override
public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.oim.intf.umh.corba.Seq_EqptStatusHelper.read(input);
}

@Override
public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.oim.intf.umh.corba.Seq_EqptStatusHelper.write(output, value);
}

@Override
public org.omg.CORBA.TypeCode _type () {
  return itransport.oim.intf.umh.corba.Seq_EqptStatusHelper.type();
}
}
