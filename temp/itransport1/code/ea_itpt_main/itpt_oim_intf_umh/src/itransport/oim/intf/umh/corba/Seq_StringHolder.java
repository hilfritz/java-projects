package itransport.oim.intf.umh.corba;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "itpt_umh.idl"
 * <li> <b>IDL Name</b>      ::UMH::Seq_String
 * <li> <b>Repository Id</b> IDL:UMH/Seq_String:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltstring&gt Seq_String;
 * </pre>
 */
public final class Seq_StringHolder implements org.omg.CORBA.portable.Streamable {
public java.lang.String[] value;

public Seq_StringHolder () {
}

public Seq_StringHolder (final java.lang.String[] _vis_value) {
  this.value = _vis_value;
}

@Override
public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.oim.intf.umh.corba.Seq_StringHelper.read(input);
}

@Override
public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.oim.intf.umh.corba.Seq_StringHelper.write(output, value);
}

@Override
public org.omg.CORBA.TypeCode _type () {
  return itransport.oim.intf.umh.corba.Seq_StringHelper.type();
}
}
