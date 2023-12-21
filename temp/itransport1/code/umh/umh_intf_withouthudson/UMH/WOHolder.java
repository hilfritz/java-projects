package UMH;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "ITPT_UMH.idl"
 * <li> <b>IDL Name</b>      ::UMH::WO
 * <li> <b>Repository Id</b> IDL:UMH/WO:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct WO {
  ...
};
 * </pre>
 */
public final class WOHolder implements org.omg.CORBA.portable.Streamable {
public UMH.WO value;

public WOHolder () {
}

public WOHolder (final UMH.WO _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = UMH.WOHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  UMH.WOHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return UMH.WOHelper.type();
}
}
