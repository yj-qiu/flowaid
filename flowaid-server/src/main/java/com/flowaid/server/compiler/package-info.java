@ApplicationModule(
        allowedDependencies = {"filesystem :: service", "filesystem :: dto", "filesystem :: vo",
                               "versioning :: service", "versioning :: dto"}
)
package com.flowaid.server.compiler;

import org.springframework.modulith.ApplicationModule;