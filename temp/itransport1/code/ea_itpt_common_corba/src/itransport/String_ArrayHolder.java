package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_umh_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::String_Array
 * <li> <b>Repository Id</b> IDL:itransport/String_Array:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltstring&gt String_Array;
 * </pre>
 */
public final class String_ArrayHolder implements org.omg.CORBA.portable.Streamable {
public java.lang.String[] value;

public String_ArrayHolder () {
}

public String_ArrayHolder (final java.lang.String[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.String_ArrayHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.String_ArrayHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.String_ArrayHelper.type();
}
}
