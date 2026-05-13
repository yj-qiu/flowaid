package com.flowaid.server.filesystem.application.service;

import com.flowaid.server.filesystem.domain.model.Resource;
import com.flowaid.server.filesystem.domain.model.ResourceRef;
import com.flowaid.server.filesystem.domain.repository.ResourceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.modulith.NamedInterface;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * 文件系统应用服务（内部模块入口）
 *
 * <p><strong>其他模块应注入此 Service 获取文件系统能力。</strong>
 *
 * <p><strong>暴露的能力：</strong>
 * <ul>
 *   <li>{@link #getResource(String)} - 获取资源元信息</li>
 *   <li>{@link #listChildren(String)} - 列举子资源</li>
 *   <li>{@link #readContent(String)} - 读取文件内容</li>
 *   <li>{@link #saveContent(String, byte[])} - 创建或更新文件</li>
 *   <li>{@link #delete(String)} - 删除资源</li>
 *   <li>{@link #createDirectory(String)} - 创建目录</li>
 *   <li>{@link #exists(String)} - 检查资源是否存在</li>
 * </ul>
 *
 * @see Resource
 * @see ResourceRef
 */
@Service
@RequiredArgsConstructor
@NamedInterface("FileSystemService")
public class FileSystemService {

    private final ResourceRepository repository;

    /**
     * 获取资源元信息
     *
     * @param path 资源相对路径
     * @return 资源对象，不存在则返回 empty
     */
    public Optional<Resource> getResource(String path) {
        return repository.findByPath(path);
    }

    /**
     * 列举指定目录下的子资源
     *
     * @param path 目录相对路径，空字符串表示根目录
     * @return 子资源引用列表
     */
    public List<ResourceRef> listChildren(String path) {
        return repository.listChildren(path);
    }

    /**
     * 读取文件内容
     *
     * @param path 文件相对路径
     * @return 文件字节内容
     * @throws RuntimeException 如果文件不存在或读取失败
     */
    public byte[] readContent(String path) {
        return repository.loadContent(path);
    }

    /**
     * 创建或更新文件
     *
     * @param path    文件相对路径
     * @param content 文件内容
     */
    public void saveContent(String path, byte[] content) {
        repository.saveContent(path, content);
    }

    /**
     * 删除资源（文件或目录）
     *
     * @param path 资源相对路径
     */
    public void delete(String path) {
        repository.delete(path);
    }

    /**
     * 创建目录
     *
     * @param path 目录相对路径
     */
    public void createDirectory(String path) {
        repository.createDirectory(path);
    }

    /**
     * 检查资源是否存在
     *
     * @param path 资源相对路径
     * @return 是否存在
     */
    public boolean exists(String path) {
        return repository.exists(path);
    }
}
