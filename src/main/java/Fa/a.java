package Fa;

import K9.AbstractC0528l;
import K9.C0526j;
import K9.t;
import K9.w;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f3029a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3030b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3031c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f3032d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f3033e;

    public a(int... numbers) {
        List listC1;
        Intrinsics.checkNotNullParameter(numbers, "numbers");
        this.f3029a = numbers;
        Integer numV0 = AbstractC0528l.v0(0, numbers);
        this.f3030b = numV0 != null ? numV0.intValue() : -1;
        Integer numV02 = AbstractC0528l.v0(1, numbers);
        this.f3031c = numV02 != null ? numV02.intValue() : -1;
        Integer numV03 = AbstractC0528l.v0(2, numbers);
        this.f3032d = numV03 != null ? numV03.intValue() : -1;
        if (numbers.length <= 3) {
            listC1 = w.f4882a;
        } else {
            if (numbers.length > 1024) {
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.h(new StringBuilder("BinaryVersion with length more than 1024 are not supported. Provided length "), numbers.length, '.'));
            }
            Intrinsics.checkNotNullParameter(numbers, "<this>");
            listC1 = t.c1(new C0526j(numbers).subList(3, numbers.length));
        }
        this.f3033e = listC1;
    }

    public final boolean a(int i7, int i9, int i10) {
        int i11 = this.f3030b;
        if (i11 > i7) {
            return true;
        }
        if (i11 < i7) {
            return false;
        }
        int i12 = this.f3031c;
        if (i12 > i9) {
            return true;
        }
        return i12 >= i9 && this.f3032d >= i10;
    }

    public final boolean equals(Object obj) {
        if (obj != null && Intrinsics.areEqual(getClass(), obj.getClass())) {
            a aVar = (a) obj;
            if (this.f3030b == aVar.f3030b && this.f3031c == aVar.f3031c && this.f3032d == aVar.f3032d && Intrinsics.areEqual(this.f3033e, aVar.f3033e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i7 = this.f3030b;
        int i9 = (i7 * 31) + this.f3031c + i7;
        int i10 = (i9 * 31) + this.f3032d + i9;
        return this.f3033e.hashCode() + (i10 * 31) + i10;
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        for (int i7 : this.f3029a) {
            if (i7 == -1) {
                break;
            }
            arrayList.add(Integer.valueOf(i7));
        }
        return arrayList.isEmpty() ? "unknown" : t.J0(arrayList, ".", null, null, null, 62);
    }
}
