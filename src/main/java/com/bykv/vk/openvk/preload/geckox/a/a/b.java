package com.bykv.vk.openvk.preload.geckox.a.a;

import java.io.File;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f16943a = new d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f16944b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected a f16945c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected File f16946d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected List<String> f16947e;

    static {
        new f();
        f16944b = new e();
    }

    public abstract void a();

    public void a(a aVar, File file, List<String> list) {
        this.f16945c = aVar;
        this.f16946d = file;
        this.f16947e = list;
    }
}
