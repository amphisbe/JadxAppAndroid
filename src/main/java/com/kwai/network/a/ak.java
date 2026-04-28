package com.kwai.network.a;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import androidx.annotation.NonNull;
import com.kwai.network.a.qj;

/* JADX INFO: loaded from: classes3.dex */
public class ak extends hk<lj> {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NonNull
    public final HorizontalScrollView f21752l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NonNull
    public final FrameLayout f21753m;

    public ak(@NonNull qj.b<lj> bVar) {
        super(bVar);
        this.f21752l = new HorizontalScrollView(this.f23119c.f23131g.f22311b);
        this.f21753m = new FrameLayout(this.f23119c.f23131g.f22311b);
    }

    @Override // com.kwai.network.a.fk, com.kwai.network.a.qj
    public void a(@NonNull ViewGroup viewGroup) {
        u8.a(this, this.f21752l, this.f21753m);
        u8.a(this, viewGroup, this.f21752l);
        super.a(viewGroup);
    }

    @Override // com.kwai.network.a.hk, com.kwai.network.a.qj, com.kwai.network.a.vi
    @NonNull
    public View d() {
        FrameLayout frameLayout = this.f23123g;
        return frameLayout == null ? this.f21752l : frameLayout;
    }

    @Override // com.kwai.network.a.qj
    public void h() {
        int i7 = 0;
        for (qj<?> qjVar : this.f22095h) {
            cj cjVar = qjVar.f23119c.f23130f.f22089c;
            int i9 = i7 + cjVar.f21891c;
            this.k.put(qjVar, new ij(i9, cjVar.f21889a));
            i7 = i9 + qjVar.f23118b.f22859a + qjVar.f23119c.f23130f.f22089c.f21890b;
            qjVar.h();
        }
    }

    @Override // com.kwai.network.a.fk
    @NonNull
    public aj k() {
        return new lj();
    }

    @Override // com.kwai.network.a.hk, com.kwai.network.a.fk
    @NonNull
    public ViewGroup l() {
        return this.f21753m;
    }

    @Override // com.kwai.network.a.fk
    public void n() {
        this.f21752l.setHorizontalScrollBarEnabled(((lj) this.f23119c.f23125a).f22650f);
    }

    @Override // com.kwai.network.a.fk
    public void o() {
        u8.a(this.f21752l, this.f23119c.f23130f.f22090d);
    }

    @Override // com.kwai.network.a.hk
    @NonNull
    public ViewGroup p() {
        return this.f21752l;
    }

    @Override // com.kwai.network.a.hk
    public void q() {
        u8.b(this.f21753m);
    }

    @Override // com.kwai.network.a.qj
    public void a(int i7, int i9) {
        int iB = u8.b(i7, this.f23119c.f23130f.f22094h);
        int iB2 = u8.b(i9, this.f23119c.f23130f.f22093g);
        boolean zB = u8.b(this.f23119c.f23130f.f22092f);
        boolean zB2 = u8.b(this.f23119c.f23130f.f22091e);
        if (zB) {
            iB = u8.a(i7, this.f23119c.f23130f.f22092f);
        }
        if (zB2) {
            iB2 = u8.a(i9, this.f23119c.f23130f.f22091e);
        }
        nj njVar = this.f23118b;
        cj cjVar = this.f23119c.f23130f.f22090d;
        njVar.f22859a = cjVar.f21891c + cjVar.f21890b;
        int i10 = cjVar.f21889a;
        int i11 = cjVar.f21892d;
        njVar.f22860b = i10 + i11;
        int i12 = (iB2 - i10) - i11;
        int iMax = 0;
        int i13 = 0;
        for (qj<?> qjVar : this.f22096i.f23849a) {
            cj cjVar2 = qjVar.f23119c.f23130f.f22089c;
            qjVar.a(Integer.MAX_VALUE, i12 - (cjVar2.f21889a + cjVar2.f21892d));
            nj njVar2 = qjVar.f23118b;
            int i14 = njVar2.f22859a;
            cj cjVar3 = qjVar.f23119c.f23130f.f22089c;
            i13 += i14 + cjVar3.f21891c + cjVar3.f21890b;
            iMax = Math.max(iMax, njVar2.f22860b + cjVar3.f21889a + cjVar3.f21892d);
        }
        if (zB) {
            this.f23118b.f22859a = iB;
        } else {
            nj njVar3 = this.f23118b;
            int i15 = njVar3.f22859a + i13;
            njVar3.f22859a = i15;
            njVar3.f22859a = u8.a(this.f23119c.f23130f.f22092f, i15, i7);
        }
        nj njVar4 = this.f23118b;
        if (zB2) {
            njVar4.f22860b = iB2;
            return;
        }
        int i16 = njVar4.f22860b + iMax;
        njVar4.f22860b = i16;
        njVar4.f22860b = u8.a(this.f23119c.f23130f.f22091e, i16, i9);
    }
}
