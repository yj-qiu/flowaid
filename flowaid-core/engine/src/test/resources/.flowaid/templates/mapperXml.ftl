<#-- mapperXml.ftl -->
<#-- 生成 Mapper XML -->
<?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE mapper PUBLIC "-//mybatis.org//DTD Mapper 3.0//EN" "http://mybatis.org/dtd/mybatis-3-mapper.dtd">
<mapper namespace="${data.namespace}">

    <resultMap id="BaseResultMap" type="${data.entityType.importPath}">
        <id column="id" property="id" />
<#list data.fields as field>
        <result column="${field.columnName}" property="${field.name}" />
</#list>
        <result column="created_at" property="createdAt" />
        <result column="updated_at" property="updatedAt" />
        <result column="deleted" property="deleted" />
    </resultMap>

    <sql id="Base_Column_List">
        id, created_at, updated_at, deleted<#list data.fields as field>, ${field.columnName}</#list>
    </sql>

</mapper>