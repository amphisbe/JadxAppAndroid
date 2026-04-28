package com.kwai.network.a;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwai.network.a.aj;
import com.kwai.network.a.qj;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public abstract class gk<T extends aj> extends fk<T> {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public FrameLayout f22214l;

    public gk(@NonNull qj.b<T> bVar) {
        super(bVar);
        this.f22214l = null;
    }

    @Override // com.kwai.network.a.fk
    public void a(@Nullable aj ajVar) {
        FrameLayout frameLayout = this.f22214l;
        if (frameLayout == null || ajVar == null) {
            return;
        }
        Drawable drawable = ajVar.f21750d;
        frameLayout.setAlpha(ajVar.f21748b);
        if (drawable != null) {
            this.f22214l.setBackground(drawable);
        }
    }

    @Override // com.kwai.network.a.qj
    public void b(@NonNull ViewGroup viewGroup) {
        StringBuilder sb2;
        String str;
        jl jlVar = this.f23122f;
        if (jlVar != null) {
            u8.a(this, this.f23123g, jlVar);
        }
        bl blVar = (bl) ((yk) this.f23119c.f23132h).a(bl.class);
        T t10 = this.f23119c.f23125a;
        mj mjVar = t10.f21749c;
        if (t10.f21750d == null) {
            sb2 = new StringBuilder("key = ");
            sb2.append(this.f23119c.f23131g.f22310a);
            str = " 当前控件没有背景，不需要考虑是否加入到shadow容器了";
        } else if (mjVar != null && this.f23122f != null) {
            u8.a(this, this.f23123g, this.f22214l);
            u8.a(this, viewGroup, d());
        } else {
            sb2 = new StringBuilder("key = ");
            sb2.append(this.f23119c.f23131g.f22310a);
            str = " 当前控件无shadow有背景，不需要把背景添加到shadow容器";
        }
        sb2.append(str);
        u8.a(blVar, sb2.toString());
        u8.a(this, viewGroup, d());
    }

    @Override // com.kwai.network.a.qj, com.kwai.network.a.vi
    @Nullable
    public View d() {
        FrameLayout frameLayout = this.f23123g;
        return frameLayout != null ? frameLayout : this.f22214l;
    }

    @Override // com.kwai.network.a.qj
    public void i() {
        super.i();
        qj.b<T> bVar = this.f23119c;
        T t10 = bVar.f23125a;
        mj mjVar = t10.f21749c;
        Context context = bVar.f23131g.f22311b;
        Drawable drawable = t10.f21750d;
        if (drawable != null) {
            FrameLayout frameLayout = this.f22214l;
            if (frameLayout == null) {
                frameLayout = new FrameLayout(context);
            }
            this.f22214l = frameLayout;
            if (mjVar == null || this.f23122f == null) {
                nj njVar = this.f23118b;
                u8.a(frameLayout, njVar.f22859a, njVar.f22860b);
            } else {
                int iA = jl.a(mjVar);
                int iAbs = Math.abs(mjVar.f22742c) + mjVar.f22740a;
                u8.a(this.f22214l);
                u8.a(this.f22214l, iA, iA, iAbs, iAbs);
            }
            this.f22214l.setBackground(drawable);
            this.f22214l.setAlpha(this.f23119c.f23125a.f21748b);
        } else {
            u8.a((bl) ((yk) bVar.f23132h).a(bl.class), "key = " + this.f23119c.f23131g.f22310a + " 当前控件没有背景，不需要创建内容容器");
        }
        this.j = d() != null;
        u8.a(d(), this.f23117a, mjVar);
        j();
        Iterator<qj<?>> it = this.f22095h.iterator();
        while (it.hasNext()) {
            it.next().i();
        }
    }

    @Override // com.kwai.network.a.fk
    @Nullable
    public ViewGroup l() {
        FrameLayout frameLayout = this.f23123g;
        return frameLayout != null ? frameLayout : this.f22214l;
    }

    @Override // com.kwai.network.a.fk
    public void o() {
        if (this.f22214l != null) {
            u8.a(d(), this.f23119c.f23130f.f22090d);
        }
    }
}
