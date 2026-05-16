package com.flowaid.server.filesystem.domain.repository;

import com.flowaid.server.filesystem.domain.model.Folder;

public interface FolderRepository {
    /**
     * 读取文件夹及内容，加目录共享锁
     * @param path 文件夹路径
     * @return Folder聚合根
     */
    Folder read(String path);

    /**
     * 创建文件夹，加目录互斥锁
     * @param path 文件夹路径
     * @return 回显Folder聚合根
     */
    Folder create(String path);

    /**
     * 删除文件夹，加目录互斥锁，只允许删除空文件夹
     * @param path 文件夹路径
     */
    void delete(String path);

    /**
     * 移动（重命名）文件夹，加两个目录互斥锁
     * @param oldPath 旧路径（旧目录名）
     * @param newPath 新路径（新目录名）
     */
    void move(String oldPath, String newPath);
}
