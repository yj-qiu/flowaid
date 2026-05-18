<#-- util.ftl -->
<#-- 生成 Util 工具类 -->
<#include "shared/header.ftl" />
package ${data.packageName};

<#assign imports = data.imports />
<#include "shared/imports.ftl" />

<#assign description = data.description!"" />
<#include "shared/classJavadoc.ftl" />
public final class ${data.className} {

    private ${data.className}() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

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
    public static ${method.returnType.typeName} ${method.name}(<#list method.parameters as param>${param.type.typeName} ${param.name}<#sep>, </#sep></#list>) {
<#if method.business??>
<#list method.business?split("\n") as line>
        // TODO: ${line?trim}
</#list>
</#if>
        throw new UnsupportedOperationException("Not implemented yet");
    }

</#list>
}