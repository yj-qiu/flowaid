<#-- response.ftl -->
<#-- 生成响应对象 -->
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
public class ${data.className} {

<#list data.fields as field>
<#assign description = field.description!"" />
<#if description??>
    /**
     * ${description?trim}
     */
</#if>
    private ${field.type.typeName} ${field.name}<#if field.defaultValue??> = ${field.defaultValue}</#if>;

</#list>
}
