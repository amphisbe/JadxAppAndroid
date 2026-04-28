package K9;

import java.util.RandomAccess;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: K9.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0526j extends AbstractC0520d implements RandomAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int[] f4878a;

    public C0526j(int[] iArr) {
        this.f4878a = iArr;
    }

    @Override // K9.AbstractC0520d
    public final int b() {
        return this.f4878a.length;
    }

    @Override // K9.AbstractC0520d, java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        if (!(obj instanceof Integer)) {
            return false;
        }
        int iIntValue = ((Number) obj).intValue();
        int[] iArr = this.f4878a;
        Intrinsics.checkNotNullParameter(iArr, "<this>");
        Intrinsics.checkNotNullParameter(iArr, "<this>");
        int length = iArr.length;
        int i7 = 0;
        while (true) {
            if (i7 >= length) {
                i7 = -1;
                break;
            }
            if (iIntValue == iArr[i7]) {
                break;
            }
            i7++;
        }
        return i7 >= 0;
    }

    @Override // java.util.List
    public final Object get(int i7) {
        return Integer.valueOf(this.f4878a[i7]);
    }

    @Override // K9.AbstractC0520d, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Number) obj).intValue();
        int[] iArr = this.f4878a;
        Intrinsics.checkNotNullParameter(iArr, "<this>");
        int length = iArr.length;
        for (int i7 = 0; i7 < length; i7++) {
            if (iIntValue == iArr[i7]) {
                return i7;
            }
        }
        return -1;
    }

    @Override // K9.AbstractC0520d, java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.f4878a.length == 0;
    }

    @Override // K9.AbstractC0520d, java.util.List
    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Number) obj).intValue();
        int[] iArr = this.f4878a;
        Intrinsics.checkNotNullParameter(iArr, "<this>");
        int length = iArr.length - 1;
        if (length < 0) {
            return -1;
        }
        while (true) {
            int i7 = length - 1;
            if (iIntValue == iArr[length]) {
                return length;
            }
            if (i7 < 0) {
                return -1;
            }
            length = i7;
        }
    }
}
