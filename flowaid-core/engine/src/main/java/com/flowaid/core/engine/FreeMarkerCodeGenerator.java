package com.flowaid.core.engine;

import com.flowaid.core.dsl.model.context.ModuleContext;
import com.flowaid.core.dsl.model.definition.*;
import com.flowaid.core.engine.adapter.*;
import com.flowaid.core.engine.renderer.FreeMarkerTemplateRenderer;
import com.flowaid.core.engine.renderer.TemplateProvider;
import com.flowaid.core.engine.renderer.TemplateRenderer;
import com.flowaid.core.engine.template.*;
import com.flowaid.core.engine.util.StringUtils;
import com.flowaid.core.engine.util.TypeUtils;

import freemarker.template.Template;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class FreeMarkerCodeGenerator implements CodeGenerator {

    private final ModuleContext moduleContext;
    private final TemplateRenderer renderer;
    private final AdapterRegistry registry;
    private GenerationPlan cachedPlan;

    public FreeMarkerCodeGenerator(ModuleContext moduleContext, TemplateProvider<Template> templateProvider,
                                   GenerationConfig config) {
        this.moduleContext = moduleContext;
        this.registry = new AdapterRegistry(config);
        this.renderer = new FreeMarkerTemplateRenderer(templateProvider);
    }

    @Override
    public GenerationPlan plan() {
        if (cachedPlan != null) {
            return cachedPlan;
        }

        List<GenerationPlan.FileTask> tasks = new ArrayList<>();

        for (String moduleName : moduleContext.allModules().keySet()) {
            tasks.addAll(buildModuleTasks(moduleName));
        }

        tasks.addAll(buildProvidedTasks("common"));

        this.cachedPlan = new GenerationPlan(tasks);
        return cachedPlan;
    }

    private List<GenerationPlan.FileTask> buildModuleTasks(String moduleName) {
        List<GenerationPlan.FileTask> tasks = new ArrayList<>();

        for (FileType type : FileType.values()) {
            if (type == FileType.PROVIDED) {
                continue;
            }
            tasks.addAll(buildTasksByType(moduleName, type));
        }

        return tasks;
    }

    private List<GenerationPlan.FileTask> buildTasksByType(String moduleName, FileType type) {
        return switch (type) {
            case ENTITY -> buildEntityTasks(moduleName);
            case REQUEST -> buildRequestTasks(moduleName);
            case RESPONSE -> buildResponseTasks(moduleName);
            case ENUM -> buildEnumTasks(moduleName);
            case MAPPER -> buildMapperTasks(moduleName);
            case MAPPER_XML -> buildMapperXmlTasks(moduleName);
            case SERVICE -> buildServiceTasks(moduleName);
            case SERVICE_IMPL -> buildServiceImplTasks(moduleName);
            case CONTROLLER -> buildControllerTasks(moduleName);
            case UTIL -> buildUtilTasks(moduleName);
            case COMPONENT -> buildComponentTasks(moduleName);
            case PROVIDED -> buildProvidedTasks(moduleName);
        };
    }

    private List<GenerationPlan.FileTask> buildEntityTasks(String moduleName) {
        List<GenerationPlan.FileTask> tasks = new ArrayList<>();
        String prefix = moduleName + ".";
        for (var entry : moduleContext.allEntities().entrySet()) {
            String key = entry.getKey();
            if (!key.startsWith(prefix)) continue;

            EntityFile entity = entry.getValue();
            String name = entity.identifier();
            FileType fileType = TypeUtils.resolveFileType(name);
            if (fileType == FileType.REQUEST || fileType == FileType.RESPONSE) {
                continue;
            }

            tasks.add(new GenerationPlan.FileTask(
                    moduleName + ":" + name,
                    name + ".java",
                    moduleName,
                    FileType.ENTITY));
        }
        return tasks;
    }

    private List<GenerationPlan.FileTask> buildRequestTasks(String moduleName) {
        List<GenerationPlan.FileTask> tasks = new ArrayList<>();
        String prefix = moduleName + ".";
        for (var entry : moduleContext.allEntities().entrySet()) {
            String key = entry.getKey();
            if (!key.startsWith(prefix)) continue;

            EntityFile entity = entry.getValue();
            String name = entity.identifier();
            FileType fileType = TypeUtils.resolveFileType(name);
            if (fileType == FileType.REQUEST) {
                tasks.add(new GenerationPlan.FileTask(
                        moduleName + ":" + name,
                        name + ".java",
                        moduleName,
                        FileType.REQUEST));
            }
        }
        return tasks;
    }

    private List<GenerationPlan.FileTask> buildResponseTasks(String moduleName) {
        List<GenerationPlan.FileTask> tasks = new ArrayList<>();
        String prefix = moduleName + ".";
        for (var entry : moduleContext.allEntities().entrySet()) {
            String key = entry.getKey();
            if (!key.startsWith(prefix)) continue;

            EntityFile entity = entry.getValue();
            String name = entity.identifier();
            FileType fileType = TypeUtils.resolveFileType(name);
            if (fileType == FileType.RESPONSE) {
                tasks.add(new GenerationPlan.FileTask(
                        moduleName + ":" + name,
                        name + ".java",
                        moduleName,
                        FileType.RESPONSE
                ));
            }
        }
        return tasks;
    }

    private List<GenerationPlan.FileTask> buildEnumTasks(String moduleName) {
        List<GenerationPlan.FileTask> tasks = new ArrayList<>();
        String prefix = moduleName + ".";
        for (var entry : moduleContext.allEnums().entrySet()) {
            String key = entry.getKey();
            if (!key.startsWith(prefix)) continue;

            EnumFile enumFile = entry.getValue();
            String name = enumFile.identifier();
            tasks.add(new GenerationPlan.FileTask(
                    moduleName + ":" + name,
                    name + ".java",
                    moduleName,
                    FileType.ENUM
            ));
        }
        return tasks;
    }

    private List<GenerationPlan.FileTask> buildMapperTasks(String moduleName) {
        List<GenerationPlan.FileTask> tasks = new ArrayList<>();
        String prefix = moduleName + ".";
        for (var entry : moduleContext.allEntities().entrySet()) {
            String key = entry.getKey();
            if (!key.startsWith(prefix)) continue;

            EntityFile entity = entry.getValue();
            String name = entity.identifier();
            FileType fileType = TypeUtils.resolveFileType(name);
            if (fileType == FileType.REQUEST || fileType == FileType.RESPONSE) {
                continue;
            }

            String mapperName = name + "Mapper";
            tasks.add(new GenerationPlan.FileTask(
                    moduleName + ":" + mapperName,
                    mapperName + ".java",
                    moduleName,
                    FileType.MAPPER));
        }
        return tasks;
    }

    private List<GenerationPlan.FileTask> buildMapperXmlTasks(String moduleName) {
        List<GenerationPlan.FileTask> tasks = new ArrayList<>();
        String prefix = moduleName + ".";
        for (var entry : moduleContext.allEntities().entrySet()) {
            String key = entry.getKey();
            if (!key.startsWith(prefix)) continue;

            EntityFile entity = entry.getValue();
            String name = entity.identifier();
            FileType fileType = TypeUtils.resolveFileType(name);
            if (fileType == FileType.REQUEST || fileType == FileType.RESPONSE) {
                continue;
            }

            String mapperXmlName = name + "Mapper.xml";
            tasks.add(new GenerationPlan.FileTask(
                    moduleName + ":" + mapperXmlName,
                    mapperXmlName,
                    moduleName,
                    FileType.MAPPER_XML));
        }
        return tasks;
    }

    private List<GenerationPlan.FileTask> buildServiceTasks(String moduleName) {
        List<GenerationPlan.FileTask> tasks = new ArrayList<>();
        String prefix = moduleName + ".";
        for (var entry : moduleContext.allServices().entrySet()) {
            String key = entry.getKey();
            if (!key.startsWith(prefix)) continue;

            ServiceFile service = entry.getValue();
            String name = service.identifier();
            tasks.add(new GenerationPlan.FileTask(
                    moduleName + ":" + name,
                    name + ".java",
                    moduleName,
                    FileType.SERVICE));
        }
        return tasks;
    }

    private List<GenerationPlan.FileTask> buildServiceImplTasks(String moduleName) {
        List<GenerationPlan.FileTask> tasks = new ArrayList<>();
        String prefix = moduleName + ".";
        for (var entry : moduleContext.allServices().entrySet()) {
            String key = entry.getKey();
            if (!key.startsWith(prefix)) continue;

            ServiceFile service = entry.getValue();
            String name = service.identifier();
            String implName = name + "Impl";
            tasks.add(new GenerationPlan.FileTask(
                    moduleName + ":" + implName,
                    implName + ".java",
                    moduleName,
                    FileType.SERVICE_IMPL));
        }
        return tasks;
    }

    private List<GenerationPlan.FileTask> buildControllerTasks(String moduleName) {
        List<GenerationPlan.FileTask> tasks = new ArrayList<>();
        String prefix = moduleName + ".";
        for (var entry : moduleContext.allControllers().entrySet()) {
            String key = entry.getKey();
            if (!key.startsWith(prefix)) continue;

            ControllerFile controller = entry.getValue();
            String name = controller.identifier();
            tasks.add(new GenerationPlan.FileTask(
                    moduleName + ":" + name,
                    name + ".java",
                    moduleName,
                    FileType.CONTROLLER));
        }
        return tasks;
    }

    private List<GenerationPlan.FileTask> buildUtilTasks(String moduleName) {
        List<GenerationPlan.FileTask> tasks = new ArrayList<>();
        String prefix = moduleName + ".";
        for (var entry : moduleContext.allUtils().entrySet()) {
            String key = entry.getKey();
            if (!key.startsWith(prefix)) continue;

            UtilFile util = entry.getValue();
            String name = util.identifier();
            tasks.add(new GenerationPlan.FileTask(
                    moduleName + ":" + name,
                    name + ".java",
                    moduleName,
                    FileType.UTIL));
        }
        return tasks;
    }

    private List<GenerationPlan.FileTask> buildComponentTasks(String moduleName) {
        List<GenerationPlan.FileTask> tasks = new ArrayList<>();
        String prefix = moduleName + ".";
        for (var entry : moduleContext.allComponents().entrySet()) {
            String key = entry.getKey();
            if (!key.startsWith(prefix)) continue;

            ComponentFile component = entry.getValue();
            String name = component.identifier();
            tasks.add(new GenerationPlan.FileTask(
                    moduleName + ":" + name,
                    name + ".java",
                    moduleName,
                    FileType.COMPONENT));
        }
        return tasks;
    }

    private List<GenerationPlan.FileTask> buildProvidedTasks(String moduleName) {
        List<GenerationPlan.FileTask> tasks = new ArrayList<>();

        tasks.add(new GenerationPlan.FileTask(
                moduleName + ":R",
                "R.java",
                moduleName,
                FileType.PROVIDED));

        tasks.add(new GenerationPlan.FileTask(
                moduleName + ":BaseEntity",
                "BaseEntity.java",
                moduleName,
                FileType.PROVIDED));

        return tasks;
    }

    @Override
    public byte[] generate(String fileId) {
        GenerationPlan.FileTask task = plan().findByFileId(fileId)
                .orElseThrow(() -> new GenerationException("Task not found: " + fileId));

        Record data = buildData(task);
        String content = renderer.render(data);
        return content.getBytes(StandardCharsets.UTF_8);
    }

    private Record buildData(GenerationPlan.FileTask task) {
        String moduleName = task.moduleName();
        String fileName = task.fileName();
        FileType type = task.type();

        return switch (type) {
            case ENTITY -> buildEntityData(moduleName, fileName);
            case REQUEST -> buildRequestData(moduleName, fileName);
            case RESPONSE -> buildResponseData(moduleName, fileName);
            case ENUM -> buildEnumData(moduleName, fileName);
            case MAPPER -> buildMapperData(moduleName, fileName);
            case MAPPER_XML -> buildMapperXmlData(moduleName, fileName);
            case SERVICE -> buildServiceData(moduleName, fileName);
            case SERVICE_IMPL -> buildServiceImplData(moduleName, fileName);
            case CONTROLLER -> buildControllerData(moduleName, fileName);
            case UTIL -> buildUtilData(moduleName, fileName);
            case COMPONENT -> buildComponentData(moduleName, fileName);
            case PROVIDED -> buildProvidedData(moduleName, fileName);
        };
    }

    private EntityData buildEntityData(String moduleName, String fileName) {
        EntityFile entity = getEntity(fileName.replace(".java", ""), moduleName);
        return registry.get(EntityAdapter.class).adapt(moduleName, entity);
    }

    private RequestData buildRequestData(String moduleName, String fileName) {
        EntityFile entity = getEntity(fileName.replace(".java", ""), moduleName);
        return registry.get(RequestAdapter.class).adapt(moduleName, entity);
    }

    private ResponseData buildResponseData(String moduleName, String fileName) {
        EntityFile entity = getEntity(fileName.replace(".java", ""), moduleName);
        return registry.get(ResponseAdapter.class).adapt(moduleName, entity);
    }

    private EnumData buildEnumData(String moduleName, String fileName) {
        EnumFile enumFile = getEnum(fileName.replace(".java", ""), moduleName);
        return registry.get(EnumAdapter.class).adapt(moduleName, enumFile);
    }

    private MapperData buildMapperData(String moduleName, String fileName) {
        String entityName = fileName.replace("Mapper.java", "");
        EntityFile entity = getEntity(entityName, moduleName);
        return registry.get(MapperAdapter.class).adapt(moduleName, entity);
    }

    private MapperXmlData buildMapperXmlData(String moduleName, String fileName) {
        String entityName = fileName.replace("Mapper.xml", "");
        EntityFile entity = getEntity(entityName, moduleName);
        return registry.get(MapperXmlAdapter.class).adapt(moduleName, entity);
    }

    private ServiceData buildServiceData(String moduleName, String fileName) {
        ServiceFile service = getService(fileName.replace(".java", ""), moduleName);
        return registry.get(ServiceAdapter.class).adapt(moduleName, service);
    }

    private ServiceImplData buildServiceImplData(String moduleName, String fileName) {
        String serviceName = fileName.replace("ServiceImpl.java", "Service");
        ServiceFile service = getService(serviceName, moduleName);
        return registry.get(ServiceImplAdapter.class).adapt(moduleName, service);
    }

    private ControllerData buildControllerData(String moduleName, String fileName) {
        ControllerFile controller = getController(fileName.replace(".java", ""), moduleName);
        return registry.get(ControllerAdapter.class).adapt(moduleName, controller);
    }

    private UtilData buildUtilData(String moduleName, String fileName) {
        UtilFile util = getUtil(fileName.replace(".java", ""), moduleName);
        return registry.get(UtilAdapter.class).adapt(moduleName, util);
    }

    private ComponentData buildComponentData(String moduleName, String fileName) {
        ComponentFile componentFile = getComponent(fileName.replace(".java", ""), moduleName);
        return registry.get(ComponentAdapter.class).adapt(moduleName, componentFile);
    }

    private ProvidedData buildProvidedData(String moduleName, String fileName) {
        String templateName = StringUtils.toCamelCase(fileName.split("\\.")[0]);
        return registry.get(ProvidedAdapter.class).adapt(moduleName, templateName);
    }

    private EntityFile getEntity(String name, String moduleName) {
        return moduleContext.getEntity(name, moduleName)
                .orElseThrow(() -> new GenerationException("Entity not found: " + name));
    }

    private EnumFile getEnum(String name, String moduleName) {
        return moduleContext.getEnum(name, moduleName)
                .orElseThrow(() -> new GenerationException("Enum not found: " + name));
    }

    private ServiceFile getService(String name, String moduleName) {
        return moduleContext.getService(name, moduleName)
                .orElseThrow(() -> new GenerationException("Service not found: " + name));
    }

    private ControllerFile getController(String name, String moduleName) {
        return moduleContext.getController(name, moduleName)
                .orElseThrow(() -> new GenerationException("Controller not found: " + name));
    }

    private UtilFile getUtil(String name, String moduleName) {
        return moduleContext.getUtil(name, moduleName)
                .orElseThrow(() -> new GenerationException("Util not found: " + name));
    }

    private ComponentFile getComponent(String name, String moduleName) {
        return moduleContext.getComponent(name, moduleName)
                .orElseThrow(() -> new GenerationException("Component not found: " + name));
    }
}