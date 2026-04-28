package com.applovin.impl;

import android.content.Context;
import com.applovin.impl.r5;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public abstract class w4 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final com.applovin.impl.sdk.k f16225a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final String f16226b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final com.applovin.impl.sdk.o f16227c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Context f16228d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f16229e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f16230f;

    public w4(String str, com.applovin.impl.sdk.k kVar) {
        this(str, kVar, false, null);
    }

    public com.applovin.impl.sdk.k b() {
        return this.f16225a;
    }

    public String c() {
        return this.f16226b;
    }

    public boolean d() {
        return this.f16230f;
    }

    public w4(String str, com.applovin.impl.sdk.k kVar, boolean z3) {
        this(str, kVar, z3, null);
    }

    public Context a() {
        return this.f16228d;
    }

    public ScheduledFuture b(Thread thread, long j) {
        if (j <= 0) {
            return null;
        }
        return this.f16225a.q0().b(new f6(this.f16225a, "timeout:" + this.f16226b, new O4.a(this, thread, j, 2)), r5.b.TIMEOUT, j);
    }

    public w4(String str, com.applovin.impl.sdk.k kVar, String str2) {
        this(str, kVar, false, str2);
    }

    public void a(String str) {
        this.f16229e = str;
    }

    public w4(String str, com.applovin.impl.sdk.k kVar, boolean z3, String str2) {
        this.f16226b = str;
        this.f16225a = kVar;
        this.f16227c = kVar.O();
        this.f16228d = com.applovin.impl.sdk.k.o();
        this.f16230f = z3;
        this.f16229e = str2;
    }

    public void a(boolean z3) {
        this.f16230f = z3;
    }

    public void a(Throwable th) {
        Map map = CollectionUtils.map("source", this.f16226b);
        map.put("top_main_method", th.toString());
        map.put("details", StringUtils.emptyIfNull(this.f16229e));
        this.f16225a.E().d(y1.f16289B0, map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Thread thread, long j) {
        HashMap<String, String> mapHashMap = CollectionUtils.hashMap("name", thread.getState().name());
        if (StringUtils.isValidString(this.f16229e)) {
            mapHashMap.put("details", this.f16229e);
        }
        this.f16225a.E().a(y1.f16291C0, this.f16226b, mapHashMap);
        if (com.applovin.impl.sdk.o.a()) {
            this.f16227c.k(this.f16226b, "Task has been executing for over " + TimeUnit.MILLISECONDS.toSeconds(j) + " seconds");
        }
    }
}
