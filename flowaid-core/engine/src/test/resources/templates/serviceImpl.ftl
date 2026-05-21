<#-- serviceImpl.ftl -->
<#-- 生成 Service 实现类骨架 -->
<#-- 由 Flowaid Code Generator 生成 -->
<#-- 生成时间: ${.now?string("yyyy-MM-dd HH:mm:ss")} -->
/*
 * 由 Flowaid Code Generator 生成
 * 生成时间: ${.now?string("yyyy-MM-dd HH:mm:ss")}
 */
package ${data.packageName};

<#list data.imports as import>
import ${import};
</#list>

<#assign description = data.description!"" />
<#if description??>
/**
<#list description?split("\n") as line>
 * ${line?trim}
</#list>
 */
</#if>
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
