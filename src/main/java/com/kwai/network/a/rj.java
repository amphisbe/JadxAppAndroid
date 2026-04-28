package com.kwai.network.a;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwai.network.a.k2;
import com.kwai.network.a.qj;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class rj extends xj<a> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NonNull
    public final kl f23203h;

    public static final class a extends aj {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public String f23204f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public String f23205g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public ImageView.ScaleType f23206h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f23207i;
    }

    public rj(@NonNull qj.b<a> bVar) {
        super(bVar);
        this.f23203h = new kl(this.f23119c.f23131g.f22311b);
    }

    @Override // com.kwai.network.a.vi
    @Nullable
    public View a() {
        return this.f23203h;
    }

    @Override // com.kwai.network.a.qj
    public void b(@NonNull List<k2.a> list) {
        int i7 = this.f23119c.f23131g.f22310a;
        if (u8.a(list)) {
            for (k2.a aVar : list) {
                if (aVar != null && aVar.f22478a == i7) {
                    g2 g2Var = aVar.f22479b;
                    if (g2Var != null) {
                        qj.b<T> bVar = this.f23119c;
                        bVar.f23126b = u8.a(bVar.f23131g.f22311b, bVar.f23132h, (a) bVar.f23125a, g2Var);
                        return;
                    }
                    return;
                }
            }
        }
    }

    @Override // com.kwai.network.a.qj
    public void f() {
        qj.b<T> bVar = this.f23119c;
        int i7 = bVar.f23131g.f22310a;
        a((a) bVar.f23125a);
        qj.b<T> bVar2 = this.f23119c;
        String str = ((a) bVar2.f23125a).f23205g;
        boolean z3 = bVar2.f23127c != null;
        boolean zIsEmpty = TextUtils.isEmpty(str);
        boolean z7 = this.f23119c.f23133i.size() > 0;
        if (z3 || !zIsEmpty || z7) {
            bl blVar = (bl) ((yk) this.f23119c.f23132h).a(bl.class);
            el elVar = (el) ((yk) this.f23119c.f23132h).a(el.class);
            ri riVar = new ri(this.f23119c.f23131g, blVar);
            if (!zIsEmpty) {
                riVar.f23200e = new oi(blVar, this.f23119c.f23131g, this);
            }
            if (z3) {
                qj.b<T> bVar3 = this.f23119c;
                riVar.f23199d = new ni(bVar3.f23127c, bVar3.f23131g, blVar, elVar);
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
            riVar.a(this.f23203h);
        }
    }

    @Override // com.kwai.network.a.xj
    @NonNull
    public View k() {
        return this.f23203h;
    }

    @Override // com.kwai.network.a.qj
    public void a(int i7, int i9) {
        nj njVar = this.f23118b;
        int i10 = this.f23119c.f23130f.f22092f;
        njVar.f22859a = u8.a(i10, i10, i7);
        nj njVar2 = this.f23118b;
        int i11 = this.f23119c.f23130f.f22091e;
        njVar2.f22860b = u8.a(i11, i11, i9);
        nj njVar3 = this.f23118b;
        njVar3.f22859a = u8.b(njVar3.f22859a, this.f23119c.f23130f.f22094h);
        nj njVar4 = this.f23118b;
        njVar4.f22860b = u8.b(njVar4.f22860b, this.f23119c.f23130f.f22093g);
    }

    @Override // com.kwai.network.a.ri.c
    public void b(boolean z3) {
        a((a) this.f23119c.f23125a);
    }

    public final void a(@Nullable a aVar) {
        if (aVar != null) {
            a(aVar.f23204f);
            this.f23203h.setScaleType(aVar.f23206h);
            this.f23203h.setAlpha(aVar.f21748b);
            bj bjVar = aVar.f21747a;
            if (bjVar != null) {
                this.f23203h.setRoundRadius(bjVar);
            }
            Drawable drawable = aVar.f21750d;
            if (drawable != null) {
                this.f23203h.setBackground(drawable);
            }
            int i7 = aVar.f23207i;
            if (i7 != 0) {
                this.f23203h.setColorFilter(i7);
            }
        }
    }

    @Override // com.kwai.network.a.ri.c
    public void a(boolean z3) {
        if (z3) {
            a((a) this.f23119c.f23126b);
        } else {
            a(((a) this.f23119c.f23125a).f23205g);
        }
    }

    @Override // com.kwai.network.a.qj
    public boolean a(@NonNull String str, @Nullable List<Integer> list, @Nullable g2 g2Var) {
        if (!a(list)) {
            return false;
        }
        qj.b<T> bVar = this.f23119c;
        a aVarA = u8.a(bVar.f23131g.f22311b, bVar.f23132h, (a) bVar.f23125a, g2Var);
        if (aVarA == null) {
            return false;
        }
        a(aVarA);
        this.f23119c.f23125a = aVarA;
        return true;
    }

    public final void a(@Nullable String str) {
        al alVar;
        if (TextUtils.isEmpty(str) || (alVar = (al) ((yk) this.f23119c.f23132h).a(al.class)) == null) {
            return;
        }
        kl klVar = this.f23203h;
        fj fjVar = this.f23119c.f23130f;
        alVar.a(str, klVar, fjVar.f22092f, fjVar.f22091e);
    }
}
