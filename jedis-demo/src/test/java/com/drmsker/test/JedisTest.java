package com.drmsker.test;

import com.drmsker.utils.JedisConnectionFactory;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import redis.clients.jedis.Jedis;

public class JedisTest {

    private Jedis jedis;

    @BeforeEach
    void setUp() {
        // 建立连接
//        jedis = new Jedis("120.25.173.96", 6379);
        jedis = JedisConnectionFactory.getJedis();
        // 设置密码
        jedis.auth("123456");
        //选择库
        jedis.select(1);
    }

    @Test
    void testString() {
        //存入数据
        String result = jedis.set("name2", "sankou");
        System.out.println(result);
        // 获取数据
        String name2 = jedis.get("name2");
        System.out.println(name2);
    }

    @AfterEach
    void tearDown() {
        if(jedis != null) {
            jedis.close();
        }
    }
}
