package UMH;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "ITPT_UMH.idl"
 * <li> <b>IDL Name</b>      ::UMH::Seq_WO
 * <li> <b>Repository Id</b> IDL:UMH/Seq_WO:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltUMH.WO&gt Seq_WO;
 * </pre>
 */
public final class Seq_WOHolder implements org.omg.CORBA.portable.Streamable {
public UMH.WO[] value;

public Seq_WOHolder () {
}

public Seq_WOHolder (final UMH.WO[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = UMH.Seq_WOHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  UMH.Seq_WOHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return UMH.Seq_WOHelper.type();
}
}
