package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::StringSeq
 * <li> <b>Repository Id</b> IDL:itransport/StringSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltstring&gt StringSeq;
 * </pre>
 */
public final class StringSeqHolder implements org.omg.CORBA.portable.Streamable {
public java.lang.String[] value;

public StringSeqHolder () {
}

public StringSeqHolder (final java.lang.String[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.StringSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.StringSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.StringSeqHelper.type();
}
}
