<#-- classJavadoc.ftl -->
<#-- 共享类级别 JavaDoc 片段 -->
<#-- 使用方式: <#include "shared/classJavadoc.ftl" /> -->
<#if description??>
/**
<#list description?split("\n") as line>
 * ${line?trim}
</#list>
 */
</#if>