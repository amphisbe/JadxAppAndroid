package com.kwai.network.a;

import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class qd<K, A> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List<? extends yg<K>> f23102c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public ah<A> f23104e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public yg<K> f23105f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<a> f23100a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f23101b = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f23103d = 0.0f;

    public interface a {
        void a();
    }

    public qd(List<? extends yg<K>> list) {
        this.f23102c = list;
    }

    public abstract A a(yg<K> ygVar, float f5);

    public void a(float f5) {
        if (f5 < e()) {
            f5 = e();
        } else if (f5 > b()) {
            f5 = b();
        }
        if (f5 == this.f23103d) {
            return;
        }
        this.f23103d = f5;
        g();
    }

    public float b() {
        if (this.f23102c.isEmpty()) {
            return 1.0f;
        }
        return ((yg) Z1.a.d(1, this.f23102c)).a();
    }

    public float c() {
        if (this.f23101b) {
            return 0.0f;
        }
        yg<K> ygVarA = a();
        if (ygVarA.c()) {
            return 0.0f;
        }
        return (this.f23103d - ygVarA.b()) / (ygVarA.a() - ygVarA.b());
    }

    public float d() {
        return this.f23103d;
    }

    public final float e() {
        if (this.f23102c.isEmpty()) {
            return 0.0f;
        }
        return this.f23102c.get(0).b();
    }

    public A f() {
        yg<K> ygVarA = a();
        yg<K> ygVarA2 = a();
        return a(ygVarA, ygVarA2.c() ? 0.0f : ygVarA2.f23843d.getInterpolation(c()));
    }

    public void g() {
        for (int i7 = 0; i7 < this.f23100a.size(); i7++) {
            this.f23100a.get(i7).a();
        }
    }

    public void a(a aVar) {
        this.f23100a.add(aVar);
    }

    public final yg<K> a() {
        yg<K> ygVar = this.f23105f;
        if (ygVar != null) {
            float f5 = this.f23103d;
            if (f5 >= ygVar.b() && f5 < ygVar.a()) {
                return this.f23105f;
            }
        }
        yg<K> ygVar2 = (yg) Z1.a.d(1, this.f23102c);
        if (this.f23103d < ygVar2.b()) {
            for (int size = this.f23102c.size() - 1; size >= 0; size--) {
                ygVar2 = this.f23102c.get(size);
                float f10 = this.f23103d;
                if (f10 >= ygVar2.b() && f10 < ygVar2.a()) {
                    break;
                }
            }
        }
        this.f23105f = ygVar2;
        return ygVar2;
    }

    public void a(@Nullable ah<A> ahVar) {
        this.f23104e = ahVar;
    }
}
