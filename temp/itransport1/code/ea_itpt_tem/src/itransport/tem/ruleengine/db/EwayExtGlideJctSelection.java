package itransport.tem.ruleengine.db;
import java.sql.SQLException;

import ilog.rules.dbms.IlrDbReference;
import ilog.rules.dbms.IlrDbSelection;
import ilog.rules.factory.IlrBinaryTester;
/**
 * This class helps to select a sub-set of EwayExtGlideJct
 * object which verify a predicate composed of a list of logical
 * term. The setter methods help to format the logical term.
 * @see IlrDbDataSource
 * @see IlrDbSelection
 * @see IlrDbReference
 */
public class EwayExtGlideJctSelection extends IlrDbSelection
{
  /**
   * Set the indentification slots from a reference
   * @param reference the reference
   */
  public void setReference ( IlrDbReference reference )
  {
    Object[] keys = reference.getKeys();
    setId ( ((Number) keys[0]).intValue() );
  }

  /**
   * Set the eway slot equals to a value
   * @param value the input value
   */
  public final void setEway ( String value )
  {
    addBinaryTest("EWAY",IlrBinaryTester.EQUAL, value);
  }

  /**
   * Set a test that compares the eway slot to a value
   * @param operation the comparaison
   * @param value the input value
   */
  public final void setEway(  String operation, String value )
    throws SQLException
  {
    addBinaryTest("EWAY", getOperation (operation), value );
  }

  /**
   * Set the exitName slot equals to a value
   * @param value the input value
   */
  public final void setExitName ( String value )
  {
    addBinaryTest("EXIT_NAME",IlrBinaryTester.EQUAL, value);
  }

  /**
   * Set a test that compares the exitName slot to a value
   * @param operation the comparaison
   * @param value the input value
   */
  public final void setExitName(  String operation, String value )
    throws SQLException
  {
    addBinaryTest("EXIT_NAME", getOperation (operation), value );
  }

  /**
   * Set the dir slot equals to a value
   * @param value the input value
   */
  public final void setDir ( int value )
  {
    addBinaryTest("DIR",IlrBinaryTester.EQUAL, value);
  }

  /**
   * Set a test that compares the dir slot to a value
   * @param operation the comparaison
   * @param value the input value
   */
  public final void setDir(  String operation, int value )
    throws SQLException
  {
    addBinaryTest("DIR", getOperation (operation), value );
  }

  /**
   * Set the id slot equals to a value
   * @param value the input value
   */
  public final void setId ( int value )
  {
    addBinaryTest("ID",IlrBinaryTester.EQUAL, value);
  }

  /**
   * Set a test that compares the id slot to a value
   * @param operation the comparaison
   * @param value the input value
   */
  public final void setId(  String operation, int value )
    throws SQLException
  {
    addBinaryTest("ID", getOperation (operation), value );
  }

  /**
   * Set the isStretchPhase slot equals to a value
   * @param value the input value
   */
  public final void setIsStretchPhase ( boolean value )
  {
    addBinaryTest("IS_STRETCH_PHASE",IlrBinaryTester.EQUAL, value);
  }

  /**
   * Set the isStretchPhase slot equals to a null value
   */
  public final void setIsStretchPhaseNull ( )
  {
    addBinaryTest("IS_STRETCH_PHASE",IlrBinaryTester.EQUAL, null );
  }

  /**
   * Set a test that compares the isStretchPhase slot to a value
   * @param operation the comparaison
   * @param value the input value
   */
  public final void setIsStretchPhase(  String operation, boolean value )
    throws SQLException
  {
    addBinaryTest("IS_STRETCH_PHASE", getOperation (operation), value );
  }

  /**
   * Set the kmMark slot equals to a value
   * @param value the input value
   */
  public final void setKmMark ( float value )
  {
    addBinaryTest("KM_MARK",IlrBinaryTester.EQUAL, value);
  }

  /**
   * Set a test that compares the kmMark slot to a value
   * @param operation the comparaison
   * @param value the input value
   */
  public final void setKmMark(  String operation, float value )
    throws SQLException
  {
    addBinaryTest("KM_MARK", getOperation (operation), value );
  }

  /**
   * Set the phase slot equals to a value
   * @param value the input value
   */
  public final void setPhase ( String value )
  {
    addBinaryTest("PHASE",IlrBinaryTester.EQUAL, value);
  }

  /**
   * Set the phase slot equals to a null value
   */
  public final void setPhaseNull ( )
  {
    addBinaryTest("PHASE",IlrBinaryTester.EQUAL, null );
  }

  /**
   * Set a test that compares the phase slot to a value
   * @param operation the comparaison
   * @param value the input value
   */
  public final void setPhase(  String operation, String value )
    throws SQLException
  {
    addBinaryTest("PHASE", getOperation (operation), value );
  }

  /**
   * Set the roadType slot equals to a value
   * @param value the input value
   */
  public final void setRoadType ( int value )
  {
    addBinaryTest("ROAD_TYPE",IlrBinaryTester.EQUAL, value);
  }

  /**
   * Set a test that compares the roadType slot to a value
   * @param operation the comparaison
   * @param value the input value
   */
  public final void setRoadType(  String operation, int value )
    throws SQLException
  {
    addBinaryTest("ROAD_TYPE", getOperation (operation), value );
  }

  /**
   * Set the siteId slot equals to a value
   * @param value the input value
   */
  public final void setSiteId ( int value )
  {
    addBinaryTest("SITE_ID",IlrBinaryTester.EQUAL, value);
  }

  /**
   * Set the siteId slot equals to a null value
   */
  public final void setSiteIdNull ( )
  {
    addBinaryTest("SITE_ID",IlrBinaryTester.EQUAL, null );
  }

  /**
   * Set a test that compares the siteId slot to a value
   * @param operation the comparaison
   * @param value the input value
   */
  public final void setSiteId(  String operation, int value )
    throws SQLException
  {
    addBinaryTest("SITE_ID", getOperation (operation), value );
  }
}
