package com.kwai.network.a;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Uri;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0017\u001a\u0004\u0018\u00010\u000bH\u0007¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR \u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u001f0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!¨\u0006\""}, d2 = {"Lcom/kwai/network/library/cache/ExoMediaPlayerCache;", "", "<init>", "()V", "LD0/d;", "cacheDataSource", "LC0/m;", "dataSpec", "LJ9/A;", "cacheVideo", "(LD0/d;LC0/m;)V", "", "url", "", "cancelPreload", "(Ljava/lang/String;)Z", "Landroid/content/Context;", "context", "LD0/u;", "getSimpleCache", "(Landroid/content/Context;)LD0/u;", "isDataCached", "(Landroid/content/Context;Ljava/lang/String;)Z", "videoUrl", "preCacheVideo", "(Landroid/content/Context;Ljava/lang/String;)V", "TAG", "Ljava/lang/String;", "simpleCache", "LD0/u;", "Ljava/util/concurrent/ConcurrentHashMap;", "Ljava/lang/Thread;", "threadHashMap", "Ljava/util/concurrent/ConcurrentHashMap;", "adVideo_release"}, k = 1, mv = {1, 4, 1})
public final class w7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SuppressLint({"UnsafeOptInUsageError"})
    public static volatile D0.u f23586a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final w7 f23588c = new w7();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ConcurrentHashMap<String, Thread> f23587b = new ConcurrentHashMap<>();

    public static final class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ D0.d f23589a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f23590b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ C0.m f23591c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Context f23592d;

        public a(D0.d dVar, C0.n nVar, String str, C0.m mVar, Context context) {
            this.f23589a = dVar;
            this.f23590b = str;
            this.f23591c = mVar;
            this.f23592d = context;
        }

        @Override // java.lang.Runnable
        public final void run() {
            gc.d("ExoMediaPlayerCache", "执行预加载方法 " + this.f23590b);
            w7 w7Var = w7.f23588c;
            w7Var.a(this.f23589a, this.f23591c);
            gc.d("ExoMediaPlayerCache", "预加载方法执行结束 此次是否成功 " + w7Var.a(this.f23592d, this.f23590b) + ' ' + this.f23590b + "  ");
        }
    }

    @SuppressLint({"UnsafeOptInUsageError"})
    public final void a(D0.d dVar, C0.m mVar) {
        Object objE;
        try {
            new D0.i(dVar, mVar).a();
            objE = J9.A.f4453a;
        } catch (Throwable th) {
            objE = I4.d.e(th);
        }
        Throwable thA = J9.l.a(objE);
        if (thA != null) {
            gc.a("ExoMediaPlayerCache", "预加载有问题" + y6.u0.J(thA));
            thA.printStackTrace();
        }
    }

    @SuppressLint({"UnsafeOptInUsageError"})
    public final void b(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!kp.a() || str == null || mb.u.R(str)) {
            return;
        }
        C0.m mVar = new C0.m(Uri.parse(str), 0L, 1, null, Collections.emptyMap(), 0L, -1L, null, 0);
        C0.p pVar = new C0.p();
        pVar.f710d = true;
        Intrinsics.checkNotNullExpressionValue(pVar, "DefaultHttpDataSource.Fa…ssProtocolRedirects(true)");
        C0.n nVar = new C0.n(context, pVar);
        D0.u uVarA = a(context);
        if (uVarA != null) {
            D0.d dVar = new D0.d(uVarA, nVar.createDataSource(), new C0.v(false), new D0.c(uVarA), 0);
            Intrinsics.checkNotNullExpressionValue(dVar, "CacheDataSource.Factory(…      .createDataSource()");
            Thread thread = new Thread(new a(dVar, nVar, str, mVar, context));
            f23587b.put(str, thread);
            thread.start();
        }
    }

    @SuppressLint({"UnsafeOptInUsageError"})
    public final boolean a(Context context, String url) {
        HashSet hashSet;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        if (!kp.a()) {
            return false;
        }
        D0.u uVarA = a(context);
        Intrinsics.checkNotNull(uVarA);
        synchronized (uVarA) {
            hashSet = new HashSet(((HashMap) uVarA.f1218c.f592a).keySet());
        }
        Intrinsics.checkNotNullExpressionValue(hashSet, "getSimpleCache(context)!!.keys");
        if (hashSet.contains(url)) {
            D0.u uVarA2 = a(context);
            Long lValueOf = uVarA2 != null ? Long.valueOf(uVarA2.g(0L, -1L, url)) : null;
            D0.u uVarA3 = a(context);
            long jA = uVarA3 != null ? D0.o.a(uVarA3.i(url)) : -1L;
            if ((lValueOf == null || lValueOf.longValue() != 0) && ((lValueOf == null || lValueOf.longValue() != -1) && jA != 0 && jA != -1 && lValueOf != null && lValueOf.longValue() == jA)) {
                return true;
            }
        }
        return false;
    }

    @SuppressLint({"UnsafeOptInUsageError"})
    public static final D0.u a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (f23586a == null) {
            synchronized (w7.class) {
                D0.r rVar = new D0.r(104857600);
                if (f23586a == null) {
                    f23586a = new D0.u(C3139f.b(context), rVar, new B0.b(context.getApplicationContext().getApplicationContext(), "exoplayer_internal.db", null, 1));
                }
            }
        }
        return f23586a;
    }
}
