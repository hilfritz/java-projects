package UMH;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "ITPT_UMH.idl"
 * <li> <b>IDL Name</b>      ::UMH::ITPT_UMH
 * <li> <b>Repository Id</b> IDL:UMH/ITPT_UMH:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * interface ITPT_UMH {
  ...
};
 * </pre>
 */
public final class ITPT_UMHHolder implements org.omg.CORBA.portable.Streamable {
public UMH.ITPT_UMH value;

public ITPT_UMHHolder () {
}

public ITPT_UMHHolder (final UMH.ITPT_UMH _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = UMH.ITPT_UMHHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  UMH.ITPT_UMHHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return UMH.ITPT_UMHHelper.type();
}
}
