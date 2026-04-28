package com.kwai.network.a;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwai.network.a.qj;
import com.kwai.network.a.w2;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class sj extends xj<a> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NonNull
    public final ei f23256h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final lc f23257i;

    public static final class a extends aj {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public String f23258f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f23259g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f23260h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f23261i;
        public float j;
        public boolean k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public List<w2.c> f23262l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public List<w2.a> f23263m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public List<w2.b> f23264n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public ImageView.ScaleType f23265o;
    }

    public sj(@NonNull qj.b<a> bVar) {
        super(bVar);
        this.f23256h = new ei(this.f23119c.f23129e, this, (el) a(el.class));
        this.f23257i = new lc(this.f23119c.f23131g.f22311b);
    }

    @Override // com.kwai.network.a.vi
    @Nullable
    public View a() {
        return this.f23257i;
    }

    @Override // com.kwai.network.a.qj
    public void f() {
        a aVar = (a) this.f23119c.f23125a;
        this.f23257i.setScaleType(aVar.f23265o);
        this.f23257i.setMinProgress(0.0f);
        this.f23257i.setMaxProgress(1.0f);
        this.f23257i.setSpeed(aVar.f23259g);
        this.f23257i.setProgress(aVar.j);
        this.f23257i.setRepeatMode(aVar.f23261i);
        this.f23257i.setFontAssetDelegate(new yi());
        this.f23257i.setRepeatCount(aVar.f23260h ? -1 : 0);
        zi ziVar = new zi(this.f23257i);
        this.f23257i.setTextDelegate(ziVar);
        this.f23257i.f22603c.f22993c.f23403b.clear();
        this.f23257i.f22603c.f22993c.f23403b.add(this.f23256h);
        List<w2.c> list = ((a) this.f23119c.f23125a).f23262l;
        if (u8.a(list)) {
            for (w2.c cVar : list) {
                ziVar.f23799a.put(cVar.f23564a, cVar.f23565b);
                lc lcVar = ziVar.f23800b;
                if (lcVar != null) {
                    lcVar.invalidate();
                }
                pc pcVar = ziVar.f23801c;
                if (pcVar != null) {
                    pcVar.invalidateSelf();
                }
            }
        }
        lc lcVar2 = this.f23257i;
        qj.b<T> bVar = this.f23119c;
        new xi(lcVar2, ((a) bVar.f23125a).f23264n, bVar.f23132h).a();
        Drawable drawable = aVar.f21750d;
        if (drawable != null) {
            this.f23257i.setBackground(drawable);
        }
        if (!TextUtils.isEmpty(aVar.f23258f)) {
            this.f23257i.setAnimationFromUrl(aVar.f23258f);
            if (aVar.k) {
                this.f23257i.d();
            }
        }
        qj.b<T> bVar2 = this.f23119c;
        if (bVar2.f23127c != null) {
            ri riVar = new ri(bVar2.f23131g, (bl) ((yk) bVar2.f23132h).a(bl.class));
            el elVar = (el) ((yk) this.f23119c.f23132h).a(el.class);
            bl blVar = (bl) ((yk) this.f23119c.f23132h).a(bl.class);
            qj.b<T> bVar3 = this.f23119c;
            riVar.f23199d = new ni(bVar3.f23127c, bVar3.f23131g, blVar, elVar);
            riVar.a(this.f23257i);
        }
    }

    @Override // com.kwai.network.a.xj
    @NonNull
    public View k() {
        return this.f23257i;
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

    @Override // com.kwai.network.a.qj
    public boolean a(@NonNull String str, @Nullable List<Integer> list, @Nullable g2 g2Var) {
        w2 w2Var;
        p2 p2Var;
        if (!a(list)) {
            return false;
        }
        if (TextUtils.equals(str, "LOTTIE_PLAY")) {
            this.f23257i.d();
            return true;
        }
        if (TextUtils.equals(str, "LOTTIE_REPLAY")) {
            this.f23257i.setProgress(0.0f);
            this.f23257i.d();
            return true;
        }
        if (TextUtils.equals(str, "LOTTIE_RESET")) {
            this.f23257i.setProgress(0.0f);
            return true;
        }
        if (TextUtils.equals(str, "LOTTIE_PAUSE")) {
            lc lcVar = this.f23257i;
            pc pcVar = lcVar.f22603c;
            pcVar.f22995e.clear();
            pcVar.f22993c.e();
            lcVar.b();
            return true;
        }
        if (g2Var == null || (w2Var = g2Var.f22115d) == null || (p2Var = w2Var.f23550c) == null) {
            return false;
        }
        a aVar = (a) this.f23119c.f23125a;
        float f5 = p2Var.f22975a;
        aVar.j = f5;
        this.f23257i.setProgress(f5);
        return true;
    }
}
