package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::LineTextData
 * <li> <b>Repository Id</b> IDL:itransport/LineTextData:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct LineTextData {
  ...
};
 * </pre>
 */
public final class LineTextDataHolder implements org.omg.CORBA.portable.Streamable {
public itransport.LineTextData value;

public LineTextDataHolder () {
}

public LineTextDataHolder (final itransport.LineTextData _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.LineTextDataHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.LineTextDataHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.LineTextDataHelper.type();
}
}
