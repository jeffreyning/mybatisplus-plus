package com.github.jeffreyning.mybatisplus.util;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.core.MybatisConfiguration;
import com.baomidou.mybatisplus.core.metadata.TableInfo;
import com.baomidou.mybatisplus.core.metadata.TableInfoHelper;
import com.github.jeffreyning.mybatisplus.anno.MppMultiId;
import org.apache.ibatis.builder.MapperBuilderAssistant;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;

class CheckIdTest {
    static class Entity {
        @TableId
        @MppMultiId
        String id = "";
    }

    @Test
    void emptyStringIdIsNotNull() {
        TableInfo tableInfo = TableInfoHelper.initTableInfo(
                new MapperBuilderAssistant(new MybatisConfiguration(), ""), Entity.class);
        assertFalse(CheckId.hasNullId(Entity.class, tableInfo, new Entity()));
    }
}
