package com.kwai.network.a;

import androidx.annotation.Nullable;
import com.kwai.network.a.tf;
import java.util.List;

/* JADX INFO: renamed from: com.kwai.network.a.if, reason: invalid class name */
/* JADX INFO: loaded from: classes3.dex */
public class Cif implements ff {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f22348a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final jf f22349b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final se f22350c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final te f22351d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ve f22352e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ve f22353f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final re f22354g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final tf.a f22355h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final tf.b f22356i;
    public final float j;
    public final List<re> k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    public final re f22357l;

    public Cif(String str, jf jfVar, se seVar, te teVar, ve veVar, ve veVar2, re reVar, tf.a aVar, tf.b bVar, float f5, List<re> list, @Nullable re reVar2) {
        this.f22348a = str;
        this.f22349b = jfVar;
        this.f22350c = seVar;
        this.f22351d = teVar;
        this.f22352e = veVar;
        this.f22353f = veVar2;
        this.f22354g = reVar;
        this.f22355h = aVar;
        this.f22356i = bVar;
        this.j = f5;
        this.k = list;
        this.f22357l = reVar2;
    }

    @Override // com.kwai.network.a.ff
    public ad a(pc pcVar, vf vfVar) {
        return new gd(pcVar, vfVar, this);
    }

    @Nullable
    public re b() {
        return this.f22357l;
    }

    public ve c() {
        return this.f22353f;
    }

    public se d() {
        return this.f22350c;
    }

    public jf e() {
        return this.f22349b;
    }

    public tf.b f() {
        return this.f22356i;
    }

    public List<re> g() {
        return this.k;
    }

    public float h() {
        return this.j;
    }

    public String i() {
        return this.f22348a;
    }

    public te j() {
        return this.f22351d;
    }

    public ve k() {
        return this.f22352e;
    }

    public re l() {
        return this.f22354g;
    }

    public tf.a a() {
        return this.f22355h;
    }
}
