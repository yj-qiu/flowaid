<#-- enum.ftl -->
<#-- 生成 Enum 枚举类 -->
<#include "shared/header.ftl" />
package ${data.packageName};

<#assign imports = data.imports />
<#include "shared/imports.ftl" />

<#assign description = data.description!"" />
<#include "shared/classJavadoc.ftl" />
public enum ${data.className} {

<#list data.values as value>
    ${value}<#sep>,

</#sep>
    ;
</#list>
}