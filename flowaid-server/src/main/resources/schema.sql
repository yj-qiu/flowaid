-- ============================================================
-- filesystem 模块：文件元数据
-- ============================================================

CREATE TABLE IF NOT EXISTS resource (
    id          INTEGER PRIMARY KEY,
    parent_id   INTEGER NOT NULL DEFAULT 0,
    path        TEXT    NOT NULL,
    type        INTEGER NOT NULL DEFAULT 0
);

CREATE INDEX IF NOT EXISTS idx_resource_path ON resource(path);

-- ============================================================
-- versioning 模块：版本管理
-- ============================================================

CREATE TABLE IF NOT EXISTS file_heads (
    path             TEXT    PRIMARY KEY,
    head_version_id  TEXT    NOT NULL,
    version_number   INTEGER NOT NULL,
    updated_at       INTEGER NOT NULL
);

CREATE TABLE IF NOT EXISTS file_versions (
    id              TEXT    PRIMARY KEY,
    path            TEXT    NOT NULL,
    version_number  INTEGER NOT NULL,
    parent_id       TEXT,
    content         BLOB,
    content_hash    TEXT    NOT NULL,
    is_snapshot     INTEGER DEFAULT 1,
    created_at      INTEGER NOT NULL,

    UNIQUE(path, version_number)
);

CREATE INDEX IF NOT EXISTS idx_file_versions_path ON file_versions(path);
CREATE INDEX IF NOT EXISTS idx_file_versions_parent ON file_versions(parent_id);
