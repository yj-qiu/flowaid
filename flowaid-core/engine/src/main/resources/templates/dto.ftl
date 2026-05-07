<#-- dto.ftl -->
<#-- 生成 DTO 请求/响应对象 -->
<#include "shared/header.ftl" />
package ${data.packageName};

<#include "shared/imports.ftl" />

<#assign description = data.description!"" />
<#include "shared/classJavadoc.ftl" />
public class ${data.className} {

<#list data.fields as field>
<#assign fdesc = field.description!"" />
<#include "shared/fieldJavadoc.ftl" />
    private ${field.typeName} ${field.name}<#if field.defaultValue??> = ${field.defaultValue}</#if>;

</#list>
}