package com.facebook.appevents;

import android.preference.PreferenceManager;
import com.facebook.v;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: classes2.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ReentrantReadWriteLock f19499a = new ReentrantReadWriteLock();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f19500b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile boolean f19501c;

    public static void a() {
        if (f19501c) {
            return;
        }
        ReentrantReadWriteLock reentrantReadWriteLock = f19499a;
        reentrantReadWriteLock.writeLock().lock();
        try {
            if (f19501c) {
                reentrantReadWriteLock.writeLock().unlock();
                return;
            }
            f19500b = PreferenceManager.getDefaultSharedPreferences(v.a()).getString("com.facebook.appevents.AnalyticsUserIDStore.userID", null);
            f19501c = true;
            reentrantReadWriteLock.writeLock().unlock();
        } catch (Throwable th) {
            f19499a.writeLock().unlock();
            throw th;
        }
    }
}
