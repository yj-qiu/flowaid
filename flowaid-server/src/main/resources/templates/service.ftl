<#-- service.ftl -->
<#-- 生成 Service 接口 -->
<#include "shared/header.ftl" />
package ${data.packageName};

<#assign imports = data.imports />
<#include "shared/imports.ftl" />

<#assign description = data.description!"" />
<#include "shared/classJavadoc.ftl" />
public interface ${data.className} extends ${data.extendsType.typeName}<${data.entityType.typeName}> {

<#list data.methods as method>
    /**
     * ${method.description!''}
<#list method.parameters as param>
     * @param ${param.name} ${param.description!''}
</#list>
<#if method.returnType.typeName?? && method.returnType.typeName != 'void'>
     * @return
</#if>
     */
    ${method.returnType.typeName} ${method.name}(<#list method.parameters as param>${param.type.typeName} ${param.name}<#sep>, </#sep></#list>);

</#list>
}