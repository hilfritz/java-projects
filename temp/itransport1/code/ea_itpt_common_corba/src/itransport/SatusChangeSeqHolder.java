package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas2_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SatusChangeSeq
 * <li> <b>Repository Id</b> IDL:itransport/SatusChangeSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.SatusChange&gt SatusChangeSeq;
 * </pre>
 */
public final class SatusChangeSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.SatusChange[] value;

public SatusChangeSeqHolder () {
}

public SatusChangeSeqHolder (final itransport.SatusChange[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.SatusChangeSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.SatusChangeSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.SatusChangeSeqHelper.type();
}
}
