<#-- serviceImpl.ftl -->
<#-- 生成 Service 实现类骨架 -->
<#include "shared/header.ftl" />
package ${data.packageName};

<#assign imports = data.imports />
<#include "shared/imports.ftl" />

<#assign description = data.description!"" />
<#include "shared/classJavadoc.ftl" />
@Service
public class ${data.serviceNameImpl} extends ${data.extendsType.typeName} implements ${data.implementsType.typeName} {

<#list data.dependencies as dep>
    @Autowired
    private ${dep.type.typeName} ${dep.variableName};

</#list>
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
    @Override
    public ${method.returnType.typeName} ${method.name}(<#list method.parameters as param>${param.type.typeName} ${param.name}<#sep>, </#sep></#list>) {
<#if method.business??>
<#list method.business?split("\n") as line>
        // TODO: ${line?trim}
</#list>
</#if>
        throw new UnsupportedOperationException("Not implemented yet");
    }

</#list>
}