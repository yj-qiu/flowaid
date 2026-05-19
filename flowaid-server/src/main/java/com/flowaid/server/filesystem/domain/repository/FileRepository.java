package com.flowaid.server.filesystem.domain.repository;

import com.flowaid.server.filesystem.domain.model.File;
import org.springframework.modulith.NamedInterface;

@NamedInterface("FileRepository")
public interface FileRepository {
    // ====================== IO操作 ======================

    /**
     * 从磁盘读取文件
     * IO操作，加文件锁
     * @param path 路径
     * @return File聚合根
     */
    File read(String path);

    /**
     * 保存文件到磁盘
     * IO操作，加文件锁
     * @param file 要保存的文件
     */
    void write(File file);

    // ====================== 元数据操作 ======================

    /**
     * 创建文件
     * 元数据操作，加目录共享锁
     * @param path 路径
     * @return 回显File聚合根
     */
    File create(String path);

    /**
     * 删除文件
     * 元数据操作，加文件锁，加目录共享锁
     * @param path 路径
     */
    void delete(String path);

    /**
     * 移动（重命名）文件
     * 元数据操作，加文件锁，加两个目录共享锁
     * @param oldPath 原路径（文件名）
     * @param newPath 新路径（文件名）
     */
    void move(String oldPath, String newPath);

    // ====================== 工具方法 ======================

    /**
     * 判断文件是否存在且是普通文件
     * @param path 路径
     * @return true-存在（且是普通文件） false-不存在（或是文件夹）
     */
    boolean exists(String path);
}
