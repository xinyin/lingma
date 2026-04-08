package com.company.demo.infra;

public interface RedisLockTemplate {
    boolean tryLock(String key);

    void unlock(String key);
}
