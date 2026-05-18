<#-- entity.ftl -->
<#-- 生成 Entity 实体类 -->
<#include "shared/header.ftl" />
package ${data.packageName};

<#assign imports = data.imports />
<#include "shared/imports.ftl" />

<#assign description = data.description!"" />
<#include "shared/classJavadoc.ftl" />
@Data
@TableName("${data.tableName}")
public class ${data.className} extends BaseEntity {

<#list data.fields as field>
    /**
     * ${field.description!''}
     */
    @TableField("${field.columnName}")
    private ${field.type.typeName} ${field.name}<#if field.defaultValue??> = ${field.defaultValue}</#if>;

</#list>
}
