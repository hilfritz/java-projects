package itransport.dao.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Annotation for DAO Class to identify the Table Name of the entity class.
 * @author Tian He
 *
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
public @interface Table {
	/**
	 * The name of the table.
	 * @return
	 */
	public String TableName();
	
	public enum TableType{Normal, QueryFeature, View};
	public TableType TableType() default TableType.Normal;
}
