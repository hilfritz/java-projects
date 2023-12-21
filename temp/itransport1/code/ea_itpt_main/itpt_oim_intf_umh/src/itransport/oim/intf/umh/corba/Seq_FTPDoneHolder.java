package itransport.oim.intf.umh.corba;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "itpt_umh.idl"
 * <li> <b>IDL Name</b>      ::UMH::Seq_FTPDone
 * <li> <b>Repository Id</b> IDL:UMH/Seq_FTPDone:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltUMH.FTPDone&gt Seq_FTPDone;
 * </pre>
 */
public final class Seq_FTPDoneHolder implements org.omg.CORBA.portable.Streamable {
public itransport.oim.intf.umh.corba.FTPDone[] value;

public Seq_FTPDoneHolder () {
}

public Seq_FTPDoneHolder (final itransport.oim.intf.umh.corba.FTPDone[] _vis_value) {
  this.value = _vis_value;
}

@Override
public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.oim.intf.umh.corba.Seq_FTPDoneHelper.read(input);
}

@Override
public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.oim.intf.umh.corba.Seq_FTPDoneHelper.write(output, value);
}

@Override
public org.omg.CORBA.TypeCode _type () {
  return itransport.oim.intf.umh.corba.Seq_FTPDoneHelper.type();
}
}
