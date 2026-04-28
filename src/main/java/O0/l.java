package O0;

import java.util.ArrayList;
import java.util.Collections;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final B6.a f6047h = new B6.a(6);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final B6.a f6048i = new B6.a(7);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6049a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f6053e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f6054f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f6055g;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k[] f6051c = new k[5];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f6050b = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f6052d = -1;

    public l(int i7) {
        this.f6049a = i7;
    }

    public final void a(int i7, float f5) {
        k kVar;
        int i9 = this.f6052d;
        ArrayList arrayList = this.f6050b;
        if (i9 != 1) {
            Collections.sort(arrayList, f6047h);
            this.f6052d = 1;
        }
        int i10 = this.f6055g;
        k[] kVarArr = this.f6051c;
        if (i10 > 0) {
            int i11 = i10 - 1;
            this.f6055g = i11;
            kVar = kVarArr[i11];
        } else {
            kVar = new k();
        }
        int i12 = this.f6053e;
        this.f6053e = i12 + 1;
        kVar.f6044a = i12;
        kVar.f6045b = i7;
        kVar.f6046c = f5;
        arrayList.add(kVar);
        this.f6054f += i7;
        while (true) {
            int i13 = this.f6054f;
            int i14 = this.f6049a;
            if (i13 <= i14) {
                return;
            }
            int i15 = i13 - i14;
            k kVar2 = (k) arrayList.get(0);
            int i16 = kVar2.f6045b;
            if (i16 <= i15) {
                this.f6054f -= i16;
                arrayList.remove(0);
                int i17 = this.f6055g;
                if (i17 < 5) {
                    this.f6055g = i17 + 1;
                    kVarArr[i17] = kVar2;
                }
            } else {
                kVar2.f6045b = i16 - i15;
                this.f6054f -= i15;
            }
        }
    }

    public final float b() {
        int i7 = this.f6052d;
        ArrayList arrayList = this.f6050b;
        if (i7 != 0) {
            Collections.sort(arrayList, f6048i);
            this.f6052d = 0;
        }
        float f5 = 0.5f * this.f6054f;
        int i9 = 0;
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            k kVar = (k) arrayList.get(i10);
            i9 += kVar.f6045b;
            if (i9 >= f5) {
                return kVar.f6046c;
            }
        }
        if (arrayList.isEmpty()) {
            return Float.NaN;
        }
        return ((k) AbstractC3879d.j(1, arrayList)).f6046c;
    }
}
