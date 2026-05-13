<#-- fieldJavadoc.ftl -->
<#-- 共享字段级别 JavaDoc 片段 -->
<#-- 使用方式: <#include "shared/fieldJavadoc.ftl" /> -->
<#if description??>
    /**
     * ${description?trim}
     */
</#if>