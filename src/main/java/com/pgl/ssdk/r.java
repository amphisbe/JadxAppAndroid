package com.pgl.ssdk;

import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;

/* JADX INFO: loaded from: classes3.dex */
public abstract class r {
    public static q a(RandomAccessFile randomAccessFile, long j, long j9) {
        return a(randomAccessFile.getChannel(), j, j9);
    }

    public static q a(FileChannel fileChannel, long j, long j9) {
        fileChannel.getClass();
        return new m(fileChannel, j, j9);
    }
}
