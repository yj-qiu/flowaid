package com.flowaid.core.dsl.parser;

import com.flowaid.core.dsl.model.*;

import java.nio.file.Path;

public interface FlowaidParser {

    FlowaidFile parse(Path path);

    FlowaidFile parse(String content);

    ModuleFile parseModule(Path path);

    ServiceFile parseService(Path path);

    EntityFile parseEntity(Path path);

    ControllerFile parseController(Path path);

    EnumFile parseEnum(Path path);

    UtilFile parseUtil(Path path);

    ComponentFile parseComponent(Path path);
}