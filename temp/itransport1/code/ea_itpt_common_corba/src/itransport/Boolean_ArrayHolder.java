package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_umh_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::Boolean_Array
 * <li> <b>Repository Id</b> IDL:itransport/Boolean_Array:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltboolean&gt Boolean_Array;
 * </pre>
 */
public final class Boolean_ArrayHolder implements org.omg.CORBA.portable.Streamable {
public boolean[] value;

public Boolean_ArrayHolder () {
}

public Boolean_ArrayHolder (final boolean[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.Boolean_ArrayHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.Boolean_ArrayHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.Boolean_ArrayHelper.type();
}
}
