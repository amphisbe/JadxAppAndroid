package com.bykv.vk.openvk.preload.geckox.g;

import com.bykv.vk.openvk.preload.geckox.utils.FileLock;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map<String, Lock> f17046a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static ReentrantLock f17047b = new ReentrantLock();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f17048c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private FileLock f17049d;

    private b(String str, FileLock fileLock) {
        this.f17048c = str;
        this.f17049d = fileLock;
    }

    public static b a(String str) throws Exception {
        f17047b.lock();
        try {
            FileLock fileLockA = FileLock.a(str);
            Map<String, Lock> map = f17046a;
            Lock reentrantLock = map.get(str);
            if (reentrantLock == null) {
                reentrantLock = new ReentrantLock();
                map.put(str, reentrantLock);
            }
            reentrantLock.lock();
            return new b(str, fileLockA);
        } catch (Exception e2) {
            f17047b.unlock();
            throw e2;
        }
    }

    public final void a() {
        try {
            this.f17049d.a();
            this.f17049d.b();
            Lock lock = f17046a.get(this.f17048c);
            if (lock != null) {
                lock.unlock();
            }
        } finally {
            f17047b.unlock();
        }
    }
}
