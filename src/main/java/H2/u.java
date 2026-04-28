package H2;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class u implements com.bumptech.glide.load.data.e, com.bumptech.glide.load.data.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f3772a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.facebook.applinks.a f3773b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3774c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.bumptech.glide.g f3775d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.bumptech.glide.load.data.d f3776e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public List f3777f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f3778g;

    public u(ArrayList arrayList, com.facebook.applinks.a aVar) {
        this.f3773b = aVar;
        if (arrayList.isEmpty()) {
            throw new IllegalArgumentException("Must not be empty.");
        }
        this.f3772a = arrayList;
        this.f3774c = 0;
    }

    @Override // com.bumptech.glide.load.data.e
    public final void a() {
        List list = this.f3777f;
        if (list != null) {
            this.f3773b.a(list);
        }
        this.f3777f = null;
        Iterator it = this.f3772a.iterator();
        while (it.hasNext()) {
            ((com.bumptech.glide.load.data.e) it.next()).a();
        }
    }

    @Override // com.bumptech.glide.load.data.e
    public final Class b() {
        return ((com.bumptech.glide.load.data.e) this.f3772a.get(0)).b();
    }

    @Override // com.bumptech.glide.load.data.e
    public final void c(com.bumptech.glide.g gVar, com.bumptech.glide.load.data.d dVar) {
        this.f3775d = gVar;
        this.f3776e = dVar;
        this.f3777f = (List) this.f3773b.c();
        ((com.bumptech.glide.load.data.e) this.f3772a.get(this.f3774c)).c(gVar, this);
        if (this.f3778g) {
            cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.e
    public final void cancel() {
        this.f3778g = true;
        Iterator it = this.f3772a.iterator();
        while (it.hasNext()) {
            ((com.bumptech.glide.load.data.e) it.next()).cancel();
        }
    }

    public final void d() {
        if (this.f3778g) {
            return;
        }
        if (this.f3774c < this.f3772a.size() - 1) {
            this.f3774c++;
            c(this.f3775d, this.f3776e);
        } else {
            X2.g.b(this.f3777f);
            this.f3776e.l(new D2.w("Fetch failed", new ArrayList(this.f3777f)));
        }
    }

    @Override // com.bumptech.glide.load.data.e
    public final int getDataSource() {
        return ((com.bumptech.glide.load.data.e) this.f3772a.get(0)).getDataSource();
    }

    @Override // com.bumptech.glide.load.data.d
    public final void l(Exception exc) {
        List list = this.f3777f;
        X2.g.c(list, "Argument must not be null");
        list.add(exc);
        d();
    }

    @Override // com.bumptech.glide.load.data.d
    public final void w0(Object obj) {
        if (obj != null) {
            this.f3776e.w0(obj);
        } else {
            d();
        }
    }
}
