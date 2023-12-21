package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::LabelData
 * <li> <b>Repository Id</b> IDL:itransport/LabelData:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct LabelData {
  ...
};
 * </pre>
 */
public final class LabelDataHolder implements org.omg.CORBA.portable.Streamable {
public itransport.LabelData value;

public LabelDataHolder () {
}

public LabelDataHolder (final itransport.LabelData _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.LabelDataHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.LabelDataHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.LabelDataHelper.type();
}
}
