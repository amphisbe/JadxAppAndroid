package com.kwai.network.a;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwai.network.a.aj;
import com.kwai.network.a.qj;

/* JADX INFO: loaded from: classes3.dex */
public abstract class xj<T extends aj> extends qj<T> {
    public xj(@NonNull qj.b<T> bVar) {
        super(bVar);
    }

    @Override // com.kwai.network.a.qj
    public void a(@NonNull ViewGroup viewGroup) {
        u8.a(this, viewGroup, d());
    }

    @Override // com.kwai.network.a.qj
    public void b(@NonNull ViewGroup viewGroup) {
        jl jlVar = this.f23122f;
        if (jlVar != null) {
            u8.a(this, this.f23123g, jlVar);
        }
        qj.b<T> bVar = this.f23119c;
        if (bVar.f23125a.f21749c != null && this.f23122f != null) {
            u8.a(this, this.f23123g, k());
            return;
        }
        u8.a((bl) ((yk) bVar.f23132h).a(bl.class), "key = " + this.f23119c.f23131g.f22310a + " 当前控件没有shadow，不需要在画布中增加shadow根容器");
    }

    @Override // com.kwai.network.a.qj, com.kwai.network.a.vi
    @Nullable
    public View d() {
        FrameLayout frameLayout = this.f23123g;
        return frameLayout != null ? frameLayout : k();
    }

    @Override // com.kwai.network.a.qj
    public void g() {
        u8.a(k(), this.f23119c.f23130f.f22090d);
    }

    @Override // com.kwai.network.a.qj
    public void h() {
    }

    @Override // com.kwai.network.a.qj
    public void i() {
        super.i();
        mj mjVar = this.f23119c.f23125a.f21749c;
        if (mjVar == null || this.f23122f == null) {
            View viewK = k();
            nj njVar = this.f23118b;
            u8.a(viewK, njVar.f22859a, njVar.f22860b);
        } else {
            int iA = jl.a(mjVar);
            int iAbs = Math.abs(mjVar.f22742c) + mjVar.f22740a;
            u8.a(k());
            u8.a(k(), iA, iA, iAbs, iAbs);
        }
        j();
        l();
        u8.a(d(), this.f23117a, mjVar);
    }

    @Nullable
    public abstract View k();

    public void l() {
    }
}
