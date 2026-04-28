package g1;

import C1.w;
import java.util.ArrayList;
import java.util.Arrays;
import m.AbstractC3879d;
import y0.AbstractC4653o;

/* JADX INFO: renamed from: g1.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3499a extends w {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f32028c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f32029d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f32030e;

    public C3499a(int i7, long j) {
        super(i7, 3);
        this.f32028c = j;
        this.f32029d = new ArrayList();
        this.f32030e = new ArrayList();
    }

    public final C3499a o(int i7) {
        ArrayList arrayList = this.f32030e;
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            C3499a c3499a = (C3499a) arrayList.get(i9);
            if (c3499a.f827b == i7) {
                return c3499a;
            }
        }
        return null;
    }

    public final C3500b p(int i7) {
        ArrayList arrayList = this.f32029d;
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            C3500b c3500b = (C3500b) arrayList.get(i9);
            if (c3500b.f827b == i7) {
                return c3500b;
            }
        }
        return null;
    }

    @Override // C1.w
    public final String toString() {
        String strE = w.e(this.f827b);
        String string = Arrays.toString(this.f32029d.toArray());
        String string2 = Arrays.toString(this.f32030e.toArray());
        StringBuilder sbB = AbstractC4653o.b(AbstractC3879d.g(AbstractC3879d.g(AbstractC3879d.g(22, strE), string), string2), strE, " leaves: ", string, " containers: ");
        sbB.append(string2);
        return sbB.toString();
    }
}
