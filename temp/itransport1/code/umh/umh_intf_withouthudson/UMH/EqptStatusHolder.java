package UMH;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "ITPT_UMH.idl"
 * <li> <b>IDL Name</b>      ::UMH::EqptStatus
 * <li> <b>Repository Id</b> IDL:UMH/EqptStatus:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct EqptStatus {
  ...
};
 * </pre>
 */
public final class EqptStatusHolder implements org.omg.CORBA.portable.Streamable {
public UMH.EqptStatus value;

public EqptStatusHolder () {
}

public EqptStatusHolder (final UMH.EqptStatus _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = UMH.EqptStatusHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  UMH.EqptStatusHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return UMH.EqptStatusHelper.type();
}
}
