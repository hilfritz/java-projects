package UMH;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "ITPT_UMH.idl"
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

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = UMH.Seq_StringHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  UMH.Seq_StringHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return UMH.Seq_StringHelper.type();
}
}
