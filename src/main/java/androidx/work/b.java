package androidx.work;

import R0.G;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ExecutorService f10357a = Executors.newFixedThreadPool(Math.max(2, Math.min(Runtime.getRuntime().availableProcessors() - 1, 4)), new ThreadFactoryC0819a(false));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ExecutorService f10358b = Executors.newFixedThreadPool(Math.max(2, Math.min(Runtime.getRuntime().availableProcessors() - 1, 4)), new ThreadFactoryC0819a(true));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final z f10359c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final N6.e f10360d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final G f10361e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f10362f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f10363g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f10364h;

    public b(B8.c cVar) {
        String str = A.f10344a;
        this.f10359c = new z();
        this.f10360d = new N6.e(17);
        this.f10361e = new G(2);
        this.f10362f = 4;
        this.f10363g = Integer.MAX_VALUE;
        this.f10364h = 20;
    }
}
