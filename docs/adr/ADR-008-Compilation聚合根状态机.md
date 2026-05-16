# ADR-008: Compilation 聚合根状态机

**日期**: 2026-05-17
**来源**: Session 28（Server 模块测试覆盖）

**上下文**: Compiler 模块需要在多个步骤（编译 → 计划 → 生成）之间共享中间状态（ModuleContext、计划结果等），同时需要防止非法状态转换（如在 FAILED 后继续生成）。

**选项**:
  - A：无状态服务，每次调用独立返回结果，调用方自行管理状态
  - B：Compilation 聚合根管理编译状态机，状态转换带前置条件检查

**决策**: 采用 Compilation 聚合根 + 状态机（选项 B）

**理由**:
  1. 强制状态转换合法性——每次 mark* 方法都检查当前状态（requireStatus/requireAnyStatus），防止 FAILED 后继续生成等非法操作
  2. 中间状态自然聚合——编译上下文、计划结果、生成结果统一挂在 Compilation 对象上，调用方无需自行维护
  3. 支持渐进式调用——调用方可分别调用 compile()、plan()、generate()，每一步都可独立检查结果

**被否决选项的原因**:
  - A：调用方需要自行管理编译状态和中间结果，容易遗漏状态检查或错误地跨状态访问数据

**影响**:
  1. 新增 Compilation 聚合根（含 id、createdAt、status 以及各阶段结果），以及 CompilationStatus 枚举（PENDING → COMPILED → PLANNED → GENERATED / FAILED）
  2. CompilationAppService 作为应用服务协调编译流程，CompilerService 接口接收/返回 Compilation 而非裸数据
  3. 状态转换与业务逻辑解耦——Compilation 只关心状态机规则，不关心具体编译实现

**相关文件**:
  - [Compilation.java](../flowaid-server/src/main/java/com/flowaid/server/compiler/domain/model/Compilation.java)
  - [CompilationStatus.java](../flowaid-server/src/main/java/com/flowaid/server/compiler/domain/model/CompilationStatus.java)
  - [CompilationAppService.java](../flowaid-server/src/main/java/com/flowaid/server/compiler/application/service/CompilationAppService.java)