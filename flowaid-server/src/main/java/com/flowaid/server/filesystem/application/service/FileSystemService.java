package com.flowaid.server.filesystem.application.service;

import com.flowaid.server.filesystem.domain.model.Resource;
import com.flowaid.server.filesystem.domain.model.ResourceRef;
import com.flowaid.server.filesystem.domain.repository.FileRepository;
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
 *
 * </ul>
 *
 * @see Resource
 * @see ResourceRef
 */
@Service
@RequiredArgsConstructor
@NamedInterface("FileSystemService")
public class FileSystemService {


}
