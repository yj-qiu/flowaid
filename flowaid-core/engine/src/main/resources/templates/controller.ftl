<#-- Controller.ftl -->
<#-- 生成 Controller 骨架 -->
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
@RestController
@RequestMapping("${basePath}")
public class ${className} {

<#list dependencies as dep>
    @Autowired
    private ${dep.typeName} ${dep.variableName};
</#list>

<#list endpoints as endpoint>
<#if endpoint.description??>
    /**
<#list endpoint.description?split("\n") as line>
     * ${line?trim}
</#list>
     */
</#if>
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