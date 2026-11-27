package com.pccwglobal.insight.mybatis.generator.plugin;

import java.sql.Types;
import java.util.List;
import org.mybatis.generator.api.IntrospectedColumn;
import org.mybatis.generator.api.IntrospectedTable;
import org.mybatis.generator.api.PluginAdapter;
import org.mybatis.generator.api.dom.java.Field;
import org.mybatis.generator.api.dom.java.TopLevelClass;

public class MybatisFieldValidationPlugin extends PluginAdapter {

  @Override
  public boolean validate(List<String> list) {
    return true;
  }

  @Override
  public boolean modelFieldGenerated(
      Field field,
      TopLevelClass topLevelClass,
      IntrospectedColumn introspectedColumn,
      IntrospectedTable introspectedTable,
      ModelClassType modelClassType) {
    if (!introspectedColumn.isNullable()) {
      if (!introspectedColumn.isIdentity()) {
        topLevelClass.addImportedType("javax.validation.constraints.NotNull");
        field.addAnnotation("@NotNull");
      }
    }

    if (introspectedColumn.isStringColumn()) {
      topLevelClass.addImportedType("javax.validation.constraints.Size");
      field.addAnnotation(
          "@Size(min = 0, max = "
              + introspectedColumn.getLength()
              + " , message = \"length must be between {min} and {max}\")");
    }

    if (introspectedColumn.getJdbcType() == Types.INTEGER) {
      topLevelClass.addImportedType("javax.validation.constraints.Max");
      field.addAnnotation(
          "@Max(value=2147483647,message=\"maximum cannot be higher than {value}\")");
      topLevelClass.addImportedType("javax.validation.constraints.Min");
      field.addAnnotation(
          "@Min(value=-2147483648,message=\"minimum cannot be lower than {value}\")");
    }

    return super.modelFieldGenerated(
        field, topLevelClass, introspectedColumn, introspectedTable, modelClassType);
  }
}
