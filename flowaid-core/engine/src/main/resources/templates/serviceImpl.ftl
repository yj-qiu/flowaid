<#-- ServiceImpl.ftl -->
<#-- 生成 Service 实现类骨架 -->
<#-- 由 Flowaid Code Generator 生成 -->
<#-- 生成时间: ${.now?string("yyyy-MM-dd HH:mm:ss")} -->
/*
 * 由 Flowaid Code Generator 生成
 * 生成时间: ${.now?string("yyyy-MM-dd HH:mm:ss")}
 */
package ${packageName};

<#list imports as import>
import ${import};
</#list>

<#if description??>
/**
<#list description?split("\n") as line>
 * ${line?trim}
</#list>
 */
</#if>
@Service
public class ${serviceNameImpl} implements ${serviceName} {

<#list dependencies as dep>
    @Autowired
    private ${dep.typeName} ${dep.variableName};

</#list>
<#list methods as method>
<#if method.description??>
    /**
<#list method.description?split("\n") as line>
     * ${line?trim}
</#list>
     */
</#if>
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