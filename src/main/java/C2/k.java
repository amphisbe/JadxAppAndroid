package c2;

/* JADX INFO: loaded from: classes.dex */
public final class k extends i {
    public final boolean i(Object obj) {
        if (obj == null) {
            obj = i.f11971g;
        }
        if (!i.f11970f.h(this, null, obj)) {
            return false;
        }
        i.b(this);
        return true;
    }

    public final boolean j(Throwable th) {
        if (!i.f11970f.h(this, null, new C1031c(th))) {
            return false;
        }
        i.b(this);
        return true;
    }

    public final boolean k(j6.c cVar) {
        C1031c c1031c;
        cVar.getClass();
        Object obj = this.f11972a;
        if (obj == null) {
            if (cVar.isDone()) {
                if (!i.f11970f.h(this, null, i.e(cVar))) {
                    return false;
                }
                i.b(this);
            } else {
                f fVar = new f(this, cVar);
                if (i.f11970f.h(this, null, fVar)) {
                    try {
                        cVar.addListener(fVar, j.f11975a);
                    } catch (Throwable th) {
                        try {
                            c1031c = new C1031c(th);
                        } catch (Throwable unused) {
                            c1031c = C1031c.f11952b;
                        }
                        i.f11970f.h(this, fVar, c1031c);
                    }
                } else {
                    obj = this.f11972a;
                }
            }
            return true;
        }
        if (!(obj instanceof C1029a)) {
            return false;
        }
        cVar.cancel(((C1029a) obj).f11949a);
        return false;
    }
}
