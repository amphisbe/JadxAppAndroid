package r;

import com.applovin.impl.sdk.utils.JsonUtils;

/* JADX INFO: loaded from: classes.dex */
public final class l implements Cloneable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Object f36574d = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f36575a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object[] f36576b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f36577c;

    public l() {
        int i7;
        int i9 = 4;
        while (true) {
            i7 = 40;
            if (i9 >= 32) {
                break;
            }
            int i10 = (1 << i9) - 12;
            if (40 <= i10) {
                i7 = i10;
                break;
            }
            i9++;
        }
        int i11 = i7 / 4;
        this.f36575a = new int[i11];
        this.f36576b = new Object[i11];
    }

    public final void a(int i7, Object obj) {
        int i9 = this.f36577c;
        if (i9 != 0 && i7 <= this.f36575a[i9 - 1]) {
            c(i7, obj);
            return;
        }
        if (i9 >= this.f36575a.length) {
            int i10 = (i9 + 1) * 4;
            int i11 = 4;
            while (true) {
                if (i11 >= 32) {
                    break;
                }
                int i12 = (1 << i11) - 12;
                if (i10 <= i12) {
                    i10 = i12;
                    break;
                }
                i11++;
            }
            int i13 = i10 / 4;
            int[] iArr = new int[i13];
            Object[] objArr = new Object[i13];
            int[] iArr2 = this.f36575a;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            Object[] objArr2 = this.f36576b;
            System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
            this.f36575a = iArr;
            this.f36576b = objArr;
        }
        this.f36575a[i9] = i7;
        this.f36576b[i9] = obj;
        this.f36577c = i9 + 1;
    }

    public final Object b(int i7, Integer num) {
        Object obj;
        int iA = h.a(this.f36577c, i7, this.f36575a);
        return (iA < 0 || (obj = this.f36576b[iA]) == f36574d) ? num : obj;
    }

    public final void c(int i7, Object obj) {
        int iA = h.a(this.f36577c, i7, this.f36575a);
        if (iA >= 0) {
            this.f36576b[iA] = obj;
            return;
        }
        int i9 = ~iA;
        int i10 = this.f36577c;
        if (i9 < i10) {
            Object[] objArr = this.f36576b;
            if (objArr[i9] == f36574d) {
                this.f36575a[i9] = i7;
                objArr[i9] = obj;
                return;
            }
        }
        if (i10 >= this.f36575a.length) {
            int i11 = (i10 + 1) * 4;
            int i12 = 4;
            while (true) {
                if (i12 >= 32) {
                    break;
                }
                int i13 = (1 << i12) - 12;
                if (i11 <= i13) {
                    i11 = i13;
                    break;
                }
                i12++;
            }
            int i14 = i11 / 4;
            int[] iArr = new int[i14];
            Object[] objArr2 = new Object[i14];
            int[] iArr2 = this.f36575a;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            Object[] objArr3 = this.f36576b;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.f36575a = iArr;
            this.f36576b = objArr2;
        }
        int i15 = this.f36577c - i9;
        if (i15 != 0) {
            int[] iArr3 = this.f36575a;
            int i16 = i9 + 1;
            System.arraycopy(iArr3, i9, iArr3, i16, i15);
            Object[] objArr4 = this.f36576b;
            System.arraycopy(objArr4, i9, objArr4, i16, this.f36577c - i9);
        }
        this.f36575a[i9] = i7;
        this.f36576b[i9] = obj;
        this.f36577c++;
    }

    public final Object clone() {
        try {
            l lVar = (l) super.clone();
            lVar.f36575a = (int[]) this.f36575a.clone();
            lVar.f36576b = (Object[]) this.f36576b.clone();
            return lVar;
        } catch (CloneNotSupportedException e2) {
            throw new AssertionError(e2);
        }
    }

    public final String toString() {
        int i7 = this.f36577c;
        if (i7 <= 0) {
            return JsonUtils.EMPTY_JSON;
        }
        StringBuilder sb2 = new StringBuilder(i7 * 28);
        sb2.append('{');
        for (int i9 = 0; i9 < this.f36577c; i9++) {
            if (i9 > 0) {
                sb2.append(", ");
            }
            sb2.append(this.f36575a[i9]);
            sb2.append('=');
            Object obj = this.f36576b[i9];
            if (obj != this) {
                sb2.append(obj);
            } else {
                sb2.append("(this Map)");
            }
        }
        sb2.append('}');
        return sb2.toString();
    }
}
