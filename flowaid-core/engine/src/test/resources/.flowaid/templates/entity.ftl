<#-- entity.ftl -->
<#-- 生成 Entity 实体类 -->
<#-- 由 Flowaid Code Generator 生成 -->
<#-- 生成时间: ${.now?string("yyyy-MM-dd HH:mm:ss")} -->
/*
 * 由 Flowaid Code Generator 生成
 * 生成时间: ${.now?string("yyyy-MM-dd HH:mm:ss")}
 */
package ${data.packageName};

<#list data.imports as import>
import ${import};
</#list>

<#assign description = data.description!"" />
<#if description??>
/**
<#list description?split("\n") as line>
 * ${line?trim}
</#list>
 */
</#if>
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
