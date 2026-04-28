package com.kwai.network.a;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class gp {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f22218a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final fp f22219b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final cp f22220c;

    public gp(@NonNull fp fpVar, @Nullable cp cpVar) {
        this.f22219b = fpVar;
        this.f22220c = cpVar;
        this.f22218a = l7.a(System.nanoTime() + "&" + fpVar.a());
    }
}
