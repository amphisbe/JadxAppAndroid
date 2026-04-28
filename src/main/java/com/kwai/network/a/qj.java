package com.kwai.network.a;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwai.network.a.aj;
import com.kwai.network.a.k2;
import com.kwai.network.a.ri;
import com.kwai.network.a.vi;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class qj<T extends aj> implements ri.c, vi {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final b<T> f23119c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Rect f23117a = new Rect();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final nj f23118b = new nj();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public fk<?> f23120d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public vi.a f23121e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public jl f23122f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public FrameLayout f23123g = null;

    public class a implements vi.a {
        public a() {
        }

        @Override // com.kwai.network.a.vi.a
        @NonNull
        public nj a() {
            qj qjVar = qj.this;
            return u8.a(qjVar.f23118b, qjVar.f23119c.f23125a.f21749c);
        }

        @Override // com.kwai.network.a.vi.a
        public float b() {
            return qj.this.f23119c.f23125a.f21748b;
        }

        @Override // com.kwai.network.a.vi.a
        @NonNull
        public Rect c() {
            qj qjVar = qj.this;
            return u8.a(qjVar.f23117a, qjVar.f23119c.f23125a.f21749c);
        }
    }

    public static class b<T extends aj> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NonNull
        public T f23125a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public T f23126b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public ej f23127c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Nullable
        public pj f23128d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @Nullable
        public gj f23129e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @NonNull
        public fj f23130f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @NonNull
        public hj f23131g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @NonNull
        public wi f23132h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @NonNull
        public final List<dj> f23133i = new ArrayList();

        public b(@NonNull T t10, @NonNull fj fjVar, @NonNull hj hjVar, @NonNull wi wiVar) {
            this.f23125a = t10;
            this.f23130f = fjVar;
            this.f23131g = hjVar;
            this.f23132h = wiVar;
        }
    }

    public qj(@NonNull b<T> bVar) {
        this.f23119c = bVar;
    }

    public <Service> Service a(@NonNull Class<Service> cls) {
        return (Service) ((yk) this.f23119c.f23132h).a(cls);
    }

    public abstract void a(int i7, int i9);

    public abstract void a(@NonNull ViewGroup viewGroup);

    @Override // com.kwai.network.a.vi
    @NonNull
    public vi.a b() {
        return new a();
    }

    @Override // com.kwai.network.a.vi
    @Nullable
    public vi.a c() {
        return this.f23121e;
    }

    @Nullable
    public View d() {
        return null;
    }

    public abstract void f();

    public abstract void g();

    public abstract void h();

    public void i() {
        nj njVar = this.f23118b;
        Rect rect = this.f23117a;
        fk<?> fkVar = null;
        qj qjVar = this;
        int i7 = 0;
        int i9 = 0;
        while (true) {
            fk<?> fkVar2 = qjVar.f23120d;
            if (fkVar2 == null) {
                break;
            }
            ij ijVar = fkVar2.k.get(qjVar);
            if (ijVar == null) {
                ijVar = new ij(0, 0);
            }
            i7 += ijVar.f22365b;
            i9 += ijVar.f22364a;
            if (fkVar2.j) {
                fkVar = fkVar2;
                break;
            } else {
                fkVar = fkVar2;
                qjVar = fkVar;
            }
        }
        rect.left = i7;
        rect.top = i9;
        if (fkVar != null) {
            rect.right = Math.max(fkVar.f23118b.f22859a - (i7 + njVar.f22859a), 0);
            rect.bottom = Math.max(fkVar.f23118b.f22860b - (rect.top + njVar.f22860b), 0);
        }
        b<T> bVar = this.f23119c;
        mj mjVar = bVar.f23125a.f21749c;
        Context context = bVar.f23131g.f22311b;
        if (mjVar == null) {
            u8.a((bl) ((yk) bVar.f23132h).a(bl.class), "key = " + this.f23119c.f23131g.f22310a + " 当前控件没有shadow，不需要创建shadow容器");
            return;
        }
        FrameLayout frameLayout = this.f23123g;
        if (frameLayout == null) {
            frameLayout = new FrameLayout(context);
        }
        this.f23123g = frameLayout;
        jl jlVar = this.f23122f;
        if (jlVar == null) {
            jlVar = new jl(context);
        }
        this.f23122f = jlVar;
        u8.a(this.f23123g, (jl.a(mjVar) * 2) + this.f23118b.f22859a, ((Math.abs(mjVar.f22742c) + mjVar.f22740a) * 2) + this.f23118b.f22860b);
        u8.a(this.f23122f);
        this.f23122f.setShadow(mjVar);
    }

    public void j() {
        View viewD = d();
        if (viewD != null) {
            viewD.setVisibility(this.f23119c.f23125a.f21751e ? 4 : 0);
        }
    }

    public void a(@Nullable vi.a aVar) {
        if (aVar != null) {
            this.f23119c.f23125a.f21748b = aVar.b();
            nj njVarA = aVar.a();
            Rect rectC = aVar.c();
            nj njVar = this.f23118b;
            njVar.f22859a = njVarA.f22859a;
            njVar.f22860b = njVarA.f22860b;
            Rect rect = this.f23117a;
            rect.left = rectC.left;
            rect.top = rectC.top;
            rect.right = rectC.right;
            rect.bottom = rectC.bottom;
        }
        this.f23121e = null;
    }

    public void b(@NonNull ViewGroup viewGroup) {
        jl jlVar = this.f23122f;
        if (jlVar != null) {
            u8.a((qj<?>) this, (ViewGroup) this.f23123g, (View) jlVar);
        }
    }

    public void c(@NonNull ViewGroup viewGroup) {
    }

    public final void d(@NonNull ViewGroup viewGroup) {
        b(viewGroup);
        a(viewGroup);
        c(viewGroup);
    }

    public boolean a(@NonNull String str, @Nullable List<Integer> list, @Nullable g2 g2Var) {
        return false;
    }

    public void b(@NonNull List<k2.a> list) {
    }

    public final boolean a(@Nullable List<Integer> list) {
        if (!u8.a(list)) {
            return false;
        }
        Iterator<Integer> it = list.iterator();
        while (it.hasNext()) {
            if (it.next().intValue() == this.f23119c.f23131g.f22310a) {
                return true;
            }
        }
        return false;
    }
}
