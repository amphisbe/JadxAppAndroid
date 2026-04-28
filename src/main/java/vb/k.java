package vb;

import java.util.concurrent.TimeUnit;
import tb.AbstractC4460A;
import tb.AbstractC4469g;

/* JADX INFO: loaded from: classes4.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f38386a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f38387b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f38388c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f38389d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final long f38390e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final g f38391f;

    static {
        String property;
        int i7 = AbstractC4460A.f37641a;
        try {
            property = System.getProperty("kotlinx.coroutines.scheduler.default.name");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property == null) {
            property = "DefaultDispatcher";
        }
        f38386a = property;
        f38387b = AbstractC4469g.j(100000L, 1L, Long.MAX_VALUE, "kotlinx.coroutines.scheduler.resolution.ns");
        int i9 = AbstractC4460A.f37641a;
        if (i9 < 2) {
            i9 = 2;
        }
        f38388c = AbstractC4469g.k(i9, 1, 0, 8, "kotlinx.coroutines.scheduler.core.pool.size");
        f38389d = AbstractC4469g.k(2097150, 0, 2097150, 4, "kotlinx.coroutines.scheduler.max.pool.size");
        f38390e = TimeUnit.SECONDS.toNanos(AbstractC4469g.j(60L, 1L, Long.MAX_VALUE, "kotlinx.coroutines.scheduler.keep.alive.sec"));
        f38391f = g.f38381a;
    }
}
