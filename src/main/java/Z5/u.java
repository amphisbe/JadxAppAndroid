package Z5;

import android.graphics.Matrix;
import android.graphics.Path;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f8854a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f8855b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f8856c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f8857d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f8858e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f8859f = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f8860g = new ArrayList();

    public u() {
        d(0.0f, 270.0f, 0.0f);
    }

    public final void a(float f5) {
        float f10 = this.f8857d;
        if (f10 == f5) {
            return;
        }
        float f11 = ((f5 - f10) + 360.0f) % 360.0f;
        if (f11 > 180.0f) {
            return;
        }
        float f12 = this.f8855b;
        float f13 = this.f8856c;
        q qVar = new q(f12, f13, f12, f13);
        qVar.f8847f = this.f8857d;
        qVar.f8848g = f11;
        this.f8860g.add(new o(qVar));
        this.f8857d = f5;
    }

    public final void b(Matrix matrix, Path path) {
        ArrayList arrayList = this.f8859f;
        int size = arrayList.size();
        for (int i7 = 0; i7 < size; i7++) {
            ((s) arrayList.get(i7)).a(matrix, path);
        }
    }

    public final void c(float f5, float f10) {
        r rVar = new r();
        rVar.f8849b = f5;
        rVar.f8850c = f10;
        this.f8859f.add(rVar);
        p pVar = new p(rVar, this.f8855b, this.f8856c);
        float fB = pVar.b() + 270.0f;
        float fB2 = pVar.b() + 270.0f;
        a(fB);
        this.f8860g.add(pVar);
        this.f8857d = fB2;
        this.f8855b = f5;
        this.f8856c = f10;
    }

    public final void d(float f5, float f10, float f11) {
        this.f8854a = f5;
        this.f8855b = 0.0f;
        this.f8856c = f5;
        this.f8857d = f10;
        this.f8858e = (f10 + f11) % 360.0f;
        this.f8859f.clear();
        this.f8860g.clear();
    }
}
