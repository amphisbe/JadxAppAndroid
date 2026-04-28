package com.bykv.vk.openvk.ZAy.ZAy.ed.ZAy;

import android.content.Context;
import android.media.MediaDataSource;
import android.text.TextUtils;
import com.bykv.vk.openvk.ZAy.ZAy.ed.ZAy.ZAy.JXf;
import com.bykv.vk.openvk.ZAy.ZAy.ed.ZAy.ZAy.ed;
import java.io.IOException;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public class ZAy extends MediaDataSource {
    public static final ConcurrentHashMap<String, ZAy> ZAy = new ConcurrentHashMap<>();
    private long JXf = -2147483648L;
    private final JXf ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final Context f16645pc;
    private final com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.JXf ys;

    public ZAy(Context context, com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.JXf jXf) {
        this.f16645pc = context;
        this.ys = jXf;
        this.ed = new ed(context, jXf);
    }

    public com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.JXf ZAy() {
        return this.ys;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.ys.NJ();
        JXf jXf = this.ed;
        if (jXf != null) {
            jXf.ed();
        }
        ZAy.remove(this.ys.uLe());
    }

    @Override // android.media.MediaDataSource
    public long getSize() throws IOException {
        if (this.JXf == -2147483648L) {
            if (this.f16645pc == null || TextUtils.isEmpty(this.ys.NJ())) {
                return -1L;
            }
            this.JXf = this.ed.JXf();
        }
        return this.JXf;
    }

    @Override // android.media.MediaDataSource
    public int readAt(long j, byte[] bArr, int i7, int i9) throws IOException {
        int iZAy = this.ed.ZAy(j, bArr, i7, i9);
        int length = bArr.length;
        Objects.toString(Thread.currentThread());
        return iZAy;
    }

    public static ZAy ZAy(Context context, com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.JXf jXf) {
        ZAy zAy = new ZAy(context, jXf);
        ZAy.put(jXf.uLe(), zAy);
        return zAy;
    }
}
