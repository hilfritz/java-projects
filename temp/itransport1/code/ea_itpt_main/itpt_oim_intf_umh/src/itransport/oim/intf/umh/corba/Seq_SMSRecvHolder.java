package itransport.oim.intf.umh.corba;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "itpt_umh.idl"
 * <li> <b>IDL Name</b>      ::UMH::Seq_SMSRecv
 * <li> <b>Repository Id</b> IDL:UMH/Seq_SMSRecv:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltUMH.SMSRecv&gt Seq_SMSRecv;
 * </pre>
 */
public final class Seq_SMSRecvHolder implements org.omg.CORBA.portable.Streamable {
public itransport.oim.intf.umh.corba.SMSRecv[] value;

public Seq_SMSRecvHolder () {
}

public Seq_SMSRecvHolder (final itransport.oim.intf.umh.corba.SMSRecv[] _vis_value) {
  this.value = _vis_value;
}

@Override
public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.oim.intf.umh.corba.Seq_SMSRecvHelper.read(input);
}

@Override
public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.oim.intf.umh.corba.Seq_SMSRecvHelper.write(output, value);
}

@Override
public org.omg.CORBA.TypeCode _type () {
  return itransport.oim.intf.umh.corba.Seq_SMSRecvHelper.type();
}
}
