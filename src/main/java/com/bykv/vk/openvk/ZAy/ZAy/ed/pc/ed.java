package com.bykv.vk.openvk.ZAy.ZAy.ed.pc;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes.dex */
public class ed {
    public static File JXf(String str, String str2) {
        File file = new File(str);
        if (file.isFile()) {
            file.delete();
        }
        if (!file.exists()) {
            file.mkdirs();
        }
        return new File(file, str2);
    }

    public static long ZAy(String str, String str2) {
        File fileJXf = JXf(str, str2);
        if (fileJXf.exists()) {
            return fileJXf.length();
        }
        File fileEd = ed(str, str2);
        if (fileEd.exists()) {
            return fileEd.length();
        }
        return 0L;
    }

    public static File ed(String str, String str2) {
        File file = new File(str);
        if (file.isFile()) {
            file.delete();
        }
        if (!file.exists()) {
            file.mkdirs();
        }
        return new File(file, AbstractC3879d.m(str2, ".temp"));
    }

    public static void ZAy(RandomAccessFile randomAccessFile, byte[] bArr, int i7, int i9, String str) throws IOException {
        try {
            randomAccessFile.seek(i7);
            randomAccessFile.write(bArr, 0, i9);
        } catch (Throwable unused) {
        }
    }
}
