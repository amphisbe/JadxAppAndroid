package com.bykv.vk.openvk.preload.geckox.buffer.a;

import com.bykv.vk.openvk.preload.geckox.logger.GeckoLogger;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f16982a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f16983b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f16984c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f16985d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f16986e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f16987f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f16988g;

    public static com.bykv.vk.openvk.preload.geckox.buffer.a a(File file, long j) throws IOException {
        com.bykv.vk.openvk.preload.geckox.buffer.a aVarB = b(file, j);
        GeckoLogger.d("gecko-debug-tag", "buffer type:" + aVarB.getClass());
        return aVarB;
    }

    private static com.bykv.vk.openvk.preload.geckox.buffer.a b(File file, long j) throws IOException {
        if (j <= 0) {
            try {
                return new b(file);
            } catch (Exception e2) {
                throw new IOException("create FileBuffer failed! file:" + file.getAbsolutePath() + " caused by:" + e2.getMessage(), e2);
            }
        }
        try {
            return new c(j, file);
        } catch (Exception e10) {
            throw new RuntimeException("create random access file failed! file:" + file.getAbsolutePath() + " caused by:" + e10.getMessage(), e10);
        }
    }
}
