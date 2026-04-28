package com.kwai.network.a;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class rf implements ff {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f23192a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<ff> f23193b;

    public rf(String str, List<ff> list) {
        this.f23192a = str;
        this.f23193b = list;
    }

    @Override // com.kwai.network.a.ff
    public ad a(pc pcVar, vf vfVar) {
        return new bd(pcVar, vfVar, this);
    }

    public String b() {
        return this.f23192a;
    }

    public String toString() {
        return "ShapeGroup{name='" + this.f23192a + "' Shapes: " + Arrays.toString(this.f23193b.toArray()) + '}';
    }

    public List<ff> a() {
        return this.f23193b;
    }
}
