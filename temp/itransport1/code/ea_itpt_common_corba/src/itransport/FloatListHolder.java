package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::FloatList
 * <li> <b>Repository Id</b> IDL:itransport/FloatList:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltfloat&gt FloatList;
 * </pre>
 */
public final class FloatListHolder implements org.omg.CORBA.portable.Streamable {
public float[] value;

public FloatListHolder () {
}

public FloatListHolder (final float[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.FloatListHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.FloatListHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.FloatListHelper.type();
}
}
