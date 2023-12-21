package itransport.oim.intf.umh.corba;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "itpt_umh.idl"
 * <li> <b>IDL Name</b>      ::UMH::Seq_SMSSend
 * <li> <b>Repository Id</b> IDL:UMH/Seq_SMSSend:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltUMH.SMSSend&gt Seq_SMSSend;
 * </pre>
 */
public final class Seq_SMSSendHolder implements org.omg.CORBA.portable.Streamable {
public itransport.oim.intf.umh.corba.SMSSend[] value;

public Seq_SMSSendHolder () {
}

public Seq_SMSSendHolder (final itransport.oim.intf.umh.corba.SMSSend[] _vis_value) {
  this.value = _vis_value;
}

@Override
public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.oim.intf.umh.corba.Seq_SMSSendHelper.read(input);
}

@Override
public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.oim.intf.umh.corba.Seq_SMSSendHelper.write(output, value);
}

@Override
public org.omg.CORBA.TypeCode _type () {
  return itransport.oim.intf.umh.corba.Seq_SMSSendHelper.type();
}
}
