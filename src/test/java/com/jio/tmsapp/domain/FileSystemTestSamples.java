package com.jio.tmsapp.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class FileSystemTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2 * Integer.MAX_VALUE));

    public static FileSystem getFileSystemSample1() {
        return new FileSystem().id(1L).name("name1").extDirctory("extDirctory1").url("url1");
    }

    public static FileSystem getFileSystemSample2() {
        return new FileSystem().id(2L).name("name2").extDirctory("extDirctory2").url("url2");
    }

    public static FileSystem getFileSystemRandomSampleGenerator() {
        return new FileSystem()
            .id(longCount.incrementAndGet())
            .name(UUID.randomUUID().toString())
            .extDirctory(UUID.randomUUID().toString())
            .url(UUID.randomUUID().toString());
    }
}
