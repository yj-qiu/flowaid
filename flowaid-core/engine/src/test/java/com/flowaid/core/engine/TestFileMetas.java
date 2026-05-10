package com.flowaid.core.engine;

import com.flowaid.core.dsl.FileMeta;
import com.flowaid.core.dsl.model.core.Range;

public class TestFileMetas {

    public static final FileMeta TEST_META = new FileMeta("testModule", "test.fld", "test/test.fld");
    public static final Range TEST_RANGE = Range.of(1, 0);

    private TestFileMetas() {}
}