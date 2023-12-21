package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::PhaseSplitDetailStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/PhaseSplitDetailStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.PhaseSplitDetailStruct&gt PhaseSplitDetailStructSeq;
 * </pre>
 */
public final class PhaseSplitDetailStructSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.PhaseSplitDetailStruct[] value;

public PhaseSplitDetailStructSeqHolder () {
}

public PhaseSplitDetailStructSeqHolder (final itransport.PhaseSplitDetailStruct[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.PhaseSplitDetailStructSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.PhaseSplitDetailStructSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.PhaseSplitDetailStructSeqHelper.type();
}
}
