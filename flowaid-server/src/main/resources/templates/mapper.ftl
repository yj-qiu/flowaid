<#-- mapper.ftl -->
<#-- 生成 Mapper 接口 -->
<#include "shared/header.ftl" />
package ${data.packageName};

<#assign imports = data.imports />
<#include "shared/imports.ftl" />

<#assign description = data.description!"" />
<#include "shared/classJavadoc.ftl" />
@Mapper
public interface ${data.className} extends BaseMapper<${data.entityType.typeName}> {

}