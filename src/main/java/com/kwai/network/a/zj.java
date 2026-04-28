package com.kwai.network.a;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwai.network.a.k2;
import com.kwai.network.a.qj;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class zj extends hk<a> {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    public View f23926l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NonNull
    public final FrameLayout f23927m;

    public static final class a extends aj {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public qj<?> f23928f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public List<k2.a> f23929g;
    }

    public zj(@NonNull qj.b<a> bVar) {
        super(bVar);
        this.f23926l = null;
        this.f23927m = new FrameLayout(this.f23119c.f23131g.f22311b);
    }

    @Override // com.kwai.network.a.vi
    @Nullable
    public View a() {
        return this.f23926l;
    }

    @Override // com.kwai.network.a.fk, com.kwai.network.a.ri.c
    public void b(boolean z3) {
        super.b(true);
    }

    @Override // com.kwai.network.a.qj
    public void c(@NonNull ViewGroup viewGroup) {
        boolean zA = u8.a(((a) this.f23119c.f23125a).f23929g);
        qj.b<T> bVar = this.f23119c;
        boolean z3 = bVar.f23127c != null;
        boolean z7 = bVar.f23133i.size() > 0;
        if ((z3 || zA || z7) && this.f23926l != null) {
            bl blVar = (bl) ((yk) this.f23119c.f23132h).a(bl.class);
            el elVar = (el) ((yk) this.f23119c.f23132h).a(el.class);
            u8.a(this, this.f23927m, this.f23926l);
            ri riVar = new ri(this.f23119c.f23131g, blVar);
            if (zA) {
                riVar.f23200e = new oi(blVar, this.f23119c.f23131g, this);
            }
            if (z3) {
                qj.b<T> bVar2 = this.f23119c;
                riVar.f23199d = new ni(bVar2.f23127c, bVar2.f23131g, blVar, elVar);
            }
            if (z7) {
                Iterator<dj> it = this.f23119c.f23133i.iterator();
                while (it.hasNext()) {
                    oj ojVar = it.next().f21960a;
                    if (ojVar != null) {
                        riVar.a(new qi(ojVar, this.f23119c.f23131g, blVar, elVar));
                    }
                }
            }
            riVar.a(this.f23926l);
        }
    }

    @Override // com.kwai.network.a.hk, com.kwai.network.a.qj, com.kwai.network.a.vi
    @NonNull
    public View d() {
        FrameLayout frameLayout = this.f23123g;
        return frameLayout == null ? this.f23927m : frameLayout;
    }

    @Override // com.kwai.network.a.fk, com.kwai.network.a.qj
    public void f() {
        qj.b<T> bVar = this.f23119c;
        qj<?> qjVar = ((a) bVar.f23125a).f23928f;
        if (qjVar == null) {
            u8.d((bl) ((yk) bVar.f23132h).a(bl.class), "key = " + this.f23119c.f23131g.f22310a + " button content null");
            return;
        }
        a(qjVar);
        qjVar.f();
        qjVar.g();
        List<k2.a> list = ((a) this.f23119c.f23125a).f23929g;
        if (u8.a(list)) {
            b(list);
        }
    }

    @Override // com.kwai.network.a.qj
    public void h() {
        qj<?> qjVar = ((a) this.f23119c.f23125a).f23928f;
        if (qjVar != null) {
            qjVar.h();
        }
    }

    @Override // com.kwai.network.a.fk
    @NonNull
    public aj k() {
        return new a();
    }

    @Override // com.kwai.network.a.hk
    @NonNull
    public ViewGroup p() {
        return this.f23927m;
    }

    @Override // com.kwai.network.a.hk
    public void q() {
        qj.b<T> bVar = this.f23119c;
        Context context = bVar.f23131g.f22311b;
        boolean zA = u8.a(((a) bVar.f23125a).f23929g);
        qj.b<T> bVar2 = this.f23119c;
        boolean z3 = bVar2.f23127c != null;
        if (!zA && !z3) {
            u8.a((bl) ((yk) bVar2.f23132h).a(bl.class), "key = " + this.f23119c.f23131g.f22310a + " 没有按压态，也没有点击时间，不需要设置按压层");
            return;
        }
        View view = this.f23926l;
        if (view == null) {
            view = new View(context);
        }
        this.f23926l = view;
        int i7 = this.f23119c.f23131g.f22310a;
        nj njVar = this.f23118b;
        u8.a(view, njVar.f22859a, njVar.f22860b);
        this.f23926l.setBackground(new ColorDrawable(0));
    }

    @Override // com.kwai.network.a.qj
    public void a(int i7, int i9) {
        nj njVar;
        int iA;
        qj.b<T> bVar = this.f23119c;
        qj<?> qjVar = ((a) bVar.f23125a).f23928f;
        if (qjVar != null) {
            int iB = u8.b(i7, bVar.f23130f.f22094h);
            int iB2 = u8.b(i9, this.f23119c.f23130f.f22093g);
            boolean zB = u8.b(this.f23119c.f23130f.f22092f);
            boolean zB2 = u8.b(this.f23119c.f23130f.f22091e);
            if (zB) {
                iB = u8.a(i7, this.f23119c.f23130f.f22092f);
            }
            if (zB2) {
                iB2 = u8.a(i9, this.f23119c.f23130f.f22091e);
            }
            qjVar.a(iB, iB2);
            njVar = this.f23118b;
            nj njVar2 = qjVar.f23118b;
            njVar.f22859a = njVar2.f22859a;
            iA = njVar2.f22860b;
        } else {
            nj njVar3 = this.f23118b;
            int i10 = bVar.f23130f.f22092f;
            njVar3.f22859a = u8.a(i10, i10, i7);
            njVar = this.f23118b;
            int i11 = this.f23119c.f23130f.f22091e;
            iA = u8.a(i11, i11, i9);
        }
        njVar.f22860b = iA;
    }

    @Override // com.kwai.network.a.fk, com.kwai.network.a.qj
    public void a(@NonNull ViewGroup viewGroup) {
        qj<?> qjVar = ((a) this.f23119c.f23125a).f23928f;
        u8.a(this, viewGroup, this.f23927m);
        if (qjVar != null) {
            qjVar.d(this.f23927m);
        }
    }

    @Override // com.kwai.network.a.fk, com.kwai.network.a.ri.c
    public void a(boolean z3) {
        super.a(true);
    }
}
