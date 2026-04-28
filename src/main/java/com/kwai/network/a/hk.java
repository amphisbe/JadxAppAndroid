package com.kwai.network.a;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwai.network.a.aj;
import com.kwai.network.a.qj;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public abstract class hk<T extends aj> extends fk<T> {
    public hk(@NonNull qj.b<T> bVar) {
        super(bVar);
    }

    @Override // com.kwai.network.a.fk
    public void a(@Nullable aj ajVar) {
        ViewGroup viewGroupP = p();
        if (ajVar != null) {
            Drawable drawable = ajVar.f21750d;
            viewGroupP.setAlpha(ajVar.f21748b);
            if (drawable != null) {
                viewGroupP.setBackground(drawable);
            }
        }
    }

    @Override // com.kwai.network.a.qj
    public void b(@NonNull ViewGroup viewGroup) {
        jl jlVar = this.f23122f;
        if (jlVar != null) {
            u8.a(this, this.f23123g, jlVar);
        }
        mj mjVar = this.f23119c.f23125a.f21749c;
        ViewGroup viewGroupL = l();
        if (mjVar == null || this.f23122f == null) {
            u8.a((bl) ((yk) this.f23119c.f23132h).a(bl.class), "key = " + this.f23119c.f23131g.f22310a + " 没有shadow的话，直接就是内容容器作为根容器");
        } else {
            u8.a(this, this.f23123g, viewGroupL);
        }
        u8.a(this, viewGroup, d());
    }

    @Override // com.kwai.network.a.qj, com.kwai.network.a.vi
    @Nullable
    public abstract View d();

    @Override // com.kwai.network.a.qj
    public void i() {
        super.i();
        T t10 = this.f23119c.f23125a;
        Drawable drawable = t10.f21750d;
        mj mjVar = t10.f21749c;
        ViewGroup viewGroupP = p();
        viewGroupP.setAlpha(this.f23119c.f23125a.f21748b);
        if (drawable != null) {
            viewGroupP.setBackground(drawable);
        }
        if (mjVar == null || this.f23122f == null) {
            nj njVar = this.f23118b;
            u8.a(viewGroupP, njVar.f22859a, njVar.f22860b);
        } else {
            int iA = jl.a(mjVar);
            int iAbs = Math.abs(mjVar.f22742c) + mjVar.f22740a;
            u8.a(viewGroupP);
            u8.a(viewGroupP, iA, iA, iAbs, iAbs);
        }
        q();
        u8.a(d(), this.f23117a, mjVar);
        j();
        Iterator<qj<?>> it = this.f22095h.iterator();
        while (it.hasNext()) {
            it.next().i();
        }
    }

    @Override // com.kwai.network.a.fk
    @NonNull
    public ViewGroup l() {
        return p();
    }

    @Override // com.kwai.network.a.fk
    public boolean m() {
        return true;
    }

    @NonNull
    public abstract ViewGroup p();

    public abstract void q();
}
