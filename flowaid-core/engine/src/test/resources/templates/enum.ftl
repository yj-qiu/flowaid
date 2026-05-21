<#-- enum.ftl -->
<#-- 生成 Enum 枚举类 -->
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
public enum ${data.className} {

<#list data.values as value>
    ${value}<#sep>,

</#sep>
    ;
</#list>
}