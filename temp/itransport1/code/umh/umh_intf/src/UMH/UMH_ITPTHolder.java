package UMH;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "ITPT_UMH.idl"
 * <li> <b>IDL Name</b>      ::UMH::UMH_ITPT
 * <li> <b>Repository Id</b> IDL:UMH/UMH_ITPT:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * interface UMH_ITPT {
  ...
};
 * </pre>
 */
public final class UMH_ITPTHolder implements org.omg.CORBA.portable.Streamable {
public UMH.UMH_ITPT value;

public UMH_ITPTHolder () {
}

public UMH_ITPTHolder (final UMH.UMH_ITPT _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = UMH.UMH_ITPTHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  UMH.UMH_ITPTHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return UMH.UMH_ITPTHelper.type();
}
}
