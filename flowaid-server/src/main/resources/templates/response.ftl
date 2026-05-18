<#-- response.ftl -->
<#-- 生成响应对象 -->
<#include "shared/header.ftl" />
package ${data.packageName};

<#assign imports = data.imports />
<#include "shared/imports.ftl" />

<#assign description = data.description!"" />
<#include "shared/classJavadoc.ftl" />
@Data
public class ${data.className} {

<#list data.fields as field>
<#assign description = field.description!"" />
<#include "shared/fieldJavadoc.ftl" />
    private ${field.type.typeName} ${field.name}<#if field.defaultValue??> = ${field.defaultValue}</#if>;

</#list>
}
