@ApplicationModule(
        allowedDependencies = {"filesystem :: service", "filesystem :: dto", "filesystem :: vo"}
)
package com.flowaid.server.compiler;

import org.springframework.modulith.ApplicationModule;