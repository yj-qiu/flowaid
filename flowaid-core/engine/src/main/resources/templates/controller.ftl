<#-- controller.ftl -->
<#-- 生成 Controller 骨架 -->
<#include "shared/header.ftl" />
package ${data.packageName};

<#include "shared/imports.ftl" />

<#assign description = data.description!"" />
<#include "shared/classJavadoc.ftl" />
@RestController
@RequestMapping("${data.basePath}")
public class ${data.className} {

<#list data.dependencies as dep>
    @Autowired
    private ${dep.typeName} ${dep.variableName};
</#list>

<#list data.endpoints as endpoint>
    /**
     * ${endpoint.description?trim}
<#list endpoint.parameters as param>
     * @param ${param.name} ${param.description!''}
</#list>
<#if endpoint.returnType.typeName?? && endpoint.returnType.typeName != 'void'>
     * @return
</#if>
     */
    @${endpoint.httpMethod}Mapping("${endpoint.path.path}")
    public ${endpoint.returnType.typeName} ${endpoint.identifier}(<#list endpoint.parameters as param>${param.type.typeName} ${param.name}<#sep>, </#sep></#list>) {
<#if endpoint.delegates??>
        return R.ok(${endpoint.delegates});
<#else>
        throw new UnsupportedOperationException("Not implemented yet");
</#if>
    }

</#list>
}