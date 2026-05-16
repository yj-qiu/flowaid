CREATE TABLE IF NOT EXISTS resource (
    id          INTEGER PRIMARY KEY,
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
