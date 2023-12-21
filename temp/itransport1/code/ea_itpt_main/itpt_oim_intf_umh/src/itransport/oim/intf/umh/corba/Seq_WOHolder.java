package itransport.oim.intf.umh.corba;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "itpt_umh.idl"
 * <li> <b>IDL Name</b>      ::UMH::Seq_WO
 * <li> <b>Repository Id</b> IDL:UMH/Seq_WO:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltUMH.WO&gt Seq_WO;
 * </pre>
 */
public final class Seq_WOHolder implements org.omg.CORBA.portable.Streamable {
public itransport.oim.intf.umh.corba.WO[] value;

public Seq_WOHolder () {
}

public Seq_WOHolder (final itransport.oim.intf.umh.corba.WO[] _vis_value) {
  this.value = _vis_value;
}

@Override
public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.oim.intf.umh.corba.Seq_WOHelper.read(input);
}

@Override
public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.oim.intf.umh.corba.Seq_WOHelper.write(output, value);
}

@Override
public org.omg.CORBA.TypeCode _type () {
  return itransport.oim.intf.umh.corba.Seq_WOHelper.type();
}
}
