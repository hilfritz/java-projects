package itransport.dao.annotation;

import itransport.dao.SQLTypeMapper;
import itransport.dao.SQLDefaultTypeMapper;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
public @interface Column {
	public enum ConstraintType {NONE, NOT_NULL};
	public String ColumnName();
	public boolean PrimaryKey() default false;
	public ConstraintType Constraint() default ConstraintType.NONE;
	public Class<? extends SQLTypeMapper> MapperClass() default SQLDefaultTypeMapper.class;
}
