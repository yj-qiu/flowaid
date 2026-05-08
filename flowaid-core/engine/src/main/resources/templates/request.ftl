<#-- request.ftl -->
<#-- 生成请求对象 -->
<#include "shared/header.ftl" />
package ${data.packageName};

<#include "shared/imports.ftl" />

<#assign description = data.description!"" />
<#include "shared/classJavadoc.ftl" />
@Data
public class ${data.className} {

<#list data.fields as field>
<#assign fdesc = field.description!"" />
<#include "shared/fieldJavadoc.ftl" />
    private ${field.type.typeName} ${field.name}<#if field.defaultValue??> = ${field.defaultValue}</#if>;

</#list>
}
