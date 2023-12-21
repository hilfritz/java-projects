package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::ssBitmapSeq
 * <li> <b>Repository Id</b> IDL:itransport/ssBitmapSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltunsigned long,8&gt ssBitmapSeq;
 * </pre>
 */
public final class ssBitmapSeqHolder implements org.omg.CORBA.portable.Streamable {
public int[] value;

public ssBitmapSeqHolder () {
}

public ssBitmapSeqHolder (final int[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.ssBitmapSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.ssBitmapSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.ssBitmapSeqHelper.type();
}
}
