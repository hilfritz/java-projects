package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_umh_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::Int_Array
 * <li> <b>Repository Id</b> IDL:itransport/Int_Array:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltlong&gt Int_Array;
 * </pre>
 */
public final class Int_ArrayHolder implements org.omg.CORBA.portable.Streamable {
public int[] value;

public Int_ArrayHolder () {
}

public Int_ArrayHolder (final int[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.Int_ArrayHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.Int_ArrayHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.Int_ArrayHelper.type();
}
}
