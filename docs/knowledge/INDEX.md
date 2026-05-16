# 领域知识库索引

## 关于知识库

领域知识库（Knowledge Base）记录项目中**需要被 AI 和新开发者快速查阅**的领域概念、架构约定和规范。与 sessions（项目史书）和 ADR（架构决策）互补。

## 知识条目

| 主题 | 说明 | 相关模块 |
|------|------|---------|
| [DSL 语法规范](./DSL语法规范.md) | .fld 文件语法、类型系统、文件组织 | flowaid-core/dsl |
| [DDD 架构约定](./DDD架构约定.md) | 四层架构、层间依赖、命名规范 | flowaid-server |
| [4-Pass Pipeline 架构](./4PassPipeline架构.md) | DSL 解析的四个阶段及每个 Pass 的职责 | flowaid-core/dsl |
| [Versioning 模块](./Versioning模块.md) | 守卫代理模式、读写流程、数据库表、API | flowaid-server/versioning |
| [Engine 代码生成架构](./Engine代码生成架构.md) | Adapter → Template Data → FreeMarker 三层 | flowaid-core/engine |
| [CLI 架构与配置约定](./CLI架构与配置约定.md) | CLI 两层架构、三层配置体系、跨平台路径 | flowaid-cli |
| [Server 测试策略](./Server测试策略.md) | Mockito 单元 + SpringBootTest 集成 + 冒烟三层 | flowaid-server |
| [AI 不参与测试](./AI不参与测试.md) | AI 可以写测试代码，但不参与测试执行与调试过程 | 工具链 |
| [Git 合并后 Windows 文件系统未同步](./Git合并后Windows文件系统未同步.md) | 合并后大量 deleted 假阳性的原因、修复与预防 | 工具链 |
