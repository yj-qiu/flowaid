CREATE TABLE IF NOT EXISTS resource (
    id          INTEGER PRIMARY KEY AUTOINCREMENT,
    parent_id   INTEGER NOT NULL DEFAULT 0,
    path        TEXT    NOT NULL,
    type        INTEGER NOT NULL DEFAULT 0
);

CREATE INDEX IF NOT EXISTS idx_resource_path ON resource(path);

INSERT OR IGNORE INTO resource (id, parent_id, path, type) VALUES (1, 0, '', 0);

CREATE TABLE IF NOT EXISTS file_heads (
    path            TEXT    PRIMARY KEY,
    head_version_id TEXT    NOT NULL,
    version_number  INTEGER NOT NULL DEFAULT 0,
    updated_at      INTEGER NOT NULL DEFAULT 0
);

CREATE TABLE IF NOT EXISTS file_versions (
    id              TEXT    PRIMARY KEY,
    path            TEXT    NOT NULL,
    version_number  INTEGER NOT NULL DEFAULT 0,
    parent_id       TEXT,
    content         BLOB,
    content_hash    TEXT    NOT NULL,
    is_snapshot     INTEGER NOT NULL DEFAULT 0,
    created_at      INTEGER NOT NULL DEFAULT 0
);

CREATE INDEX IF NOT EXISTS idx_versions_path ON file_versions(path, version_number);

-- templates 目录及模板文件资源
INSERT OR IGNORE INTO resource (id, parent_id, path, type) VALUES (1000, 1, 'templates', 0);
INSERT OR IGNORE INTO resource (id, parent_id, path, type) VALUES (1001, 1000, 'templates/provided', 0);
INSERT OR IGNORE INTO resource (id, parent_id, path, type) VALUES (1010, 1000, 'templates/entity.ftl', 1);
INSERT OR IGNORE INTO resource (id, parent_id, path, type) VALUES (1011, 1000, 'templates/controller.ftl', 1);
INSERT OR IGNORE INTO resource (id, parent_id, path, type) VALUES (1012, 1000, 'templates/service.ftl', 1);
INSERT OR IGNORE INTO resource (id, parent_id, path, type) VALUES (1013, 1000, 'templates/serviceImpl.ftl', 1);
INSERT OR IGNORE INTO resource (id, parent_id, path, type) VALUES (1014, 1000, 'templates/component.ftl', 1);
INSERT OR IGNORE INTO resource (id, parent_id, path, type) VALUES (1015, 1000, 'templates/request.ftl', 1);
INSERT OR IGNORE INTO resource (id, parent_id, path, type) VALUES (1016, 1000, 'templates/response.ftl', 1);
INSERT OR IGNORE INTO resource (id, parent_id, path, type) VALUES (1017, 1000, 'templates/mapper.ftl', 1);
INSERT OR IGNORE INTO resource (id, parent_id, path, type) VALUES (1018, 1000, 'templates/mapperXml.ftl', 1);
INSERT OR IGNORE INTO resource (id, parent_id, path, type) VALUES (1019, 1000, 'templates/enum.ftl', 1);
INSERT OR IGNORE INTO resource (id, parent_id, path, type) VALUES (1020, 1000, 'templates/util.ftl', 1);
INSERT OR IGNORE INTO resource (id, parent_id, path, type) VALUES (1030, 1001, 'templates/provided/r.ftl', 1);
INSERT OR IGNORE INTO resource (id, parent_id, path, type) VALUES (1031, 1001, 'templates/provided/baseEntity.ftl', 1);
