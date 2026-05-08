<#-- mapperXml.ftl -->
<#-- 生成 Mapper XML -->
<?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE mapper PUBLIC "-//mybatis.org//DTD Mapper 3.0//EN" "http://mybatis.org/dtd/mybatis-3-mapper.dtd">
<mapper namespace="${data.namespace}">

    <resultMap id="BaseResultMap" type="${data.entityType.importPath}">
        <id column="${data.idColumn}" property="id" />
<#list data.fields as field>
<#if field.name != 'id'>
        <result column="${field.columnName}" property="${field.name}" />
</#if>
</#list>
    </resultMap>

    <sql id="Base_Column_List">
        ${data.idColumn}<#list data.fields as field>, ${field.columnName}</#list>
    </sql>

</mapper>