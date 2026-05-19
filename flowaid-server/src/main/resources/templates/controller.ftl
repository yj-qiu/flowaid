<#-- controller.ftl -->
<#-- 生成 Controller 骨架 -->
<#include "shared/header.ftl" />
package ${data.packageName};

<#assign imports = data.imports />
<#include "shared/imports.ftl" />

<#assign description = data.description!"" />
<#include "shared/classJavadoc.ftl" />
@RestController
@RequestMapping("${data.basePath}")
public class ${data.className} {

<#list data.dependencies as dep>
    @Autowired
    private ${dep.type.typeName} ${dep.variableName};
</#list>

<#list data.endpoints as endpoint>
    /**
     * ${endpoint.description!''}
<#list endpoint.parameters as param>
     * @param ${param.name} ${param.description!''}
</#list>
<#if endpoint.returnType.typeName?? && endpoint.returnType.typeName != 'void'>
     * @return
</#if>
     */
    @${endpoint.httpMethod}Mapping(<#if endpoint.path??>"${endpoint.path}"</#if>)
    public ${endpoint.returnType.typeName} ${endpoint.identifier}(<#list endpoint.parameters as param>${param.type.typeName} ${param.name}<#sep>, </#sep></#list>) {
<#if endpoint.delegates??>
        <#assign delegate = endpoint.delegates />
        <#assign args><#list endpoint.parameters as param>${param.name}<#sep>, </#sep></#list></#assign>
        return R.ok(${delegate.serviceName}.${delegate.methodName}(${args}));
<#else>
        throw new UnsupportedOperationException("Not implemented yet");
</#if>
    }

</#list>
}