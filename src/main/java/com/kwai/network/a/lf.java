package com.kwai.network.a;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class lf implements ff {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f22632a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f22633b;

    public enum a {
        Merge,
        Add,
        Subtract,
        Intersect,
        ExcludeIntersections
    }

    public lf(String str, a aVar) {
        this.f22632a = str;
        this.f22633b = aVar;
    }

    @Override // com.kwai.network.a.ff
    @Nullable
    public ad a(pc pcVar, vf vfVar) {
        pcVar.getClass();
        kc.d("Animation contains merge paths but they are disabled.");
        return null;
    }

    public String toString() {
        return "MergePaths{mode=" + this.f22633b + '}';
    }
}
