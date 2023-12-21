package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::TowingDataSeq
 * <li> <b>Repository Id</b> IDL:itransport/TowingDataSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.TowingData&gt TowingDataSeq;
 * </pre>
 */
public final class TowingDataSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.TowingData[] value;

public TowingDataSeqHolder () {
}

public TowingDataSeqHolder (final itransport.TowingData[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.TowingDataSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.TowingDataSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.TowingDataSeqHelper.type();
}
}
