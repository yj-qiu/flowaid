package com.flowaid.server.common;

import com.flowaid.core.engine.GenerationException;
import com.flowaid.server.filesystem.domain.exception.ResourceException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(GenerationException.class)
    public ProblemDetail handleGenerationException(GenerationException ex) {
        log.error("代码生成异常", ex);
        ProblemDetail problem = ProblemDetail.forStatus(HttpStatus.INTERNAL_SERVER_ERROR);
        problem.setTitle("代码生成异常");
        problem.setDetail(ex.getMessage());
        return problem;
    }

    @ExceptionHandler(ResourceException.class)
    public ProblemDetail handleResourceException(ResourceException ex) {
        log.error("文件系统异常", ex);
        ProblemDetail problem = ProblemDetail.forStatus(HttpStatus.INTERNAL_SERVER_ERROR);
        problem.setTitle("文件系统异常");
        problem.setDetail(ex.getMessage());
        return problem;
    }

    @ExceptionHandler(Exception.class)
    public ProblemDetail handleException(Exception ex) {
        log.error("服务器内部错误", ex);
        ProblemDetail problem = ProblemDetail.forStatus(HttpStatus.INTERNAL_SERVER_ERROR);
        problem.setTitle("服务器内部错误");
        problem.setDetail(ex.getMessage());
        return problem;
    }
}
