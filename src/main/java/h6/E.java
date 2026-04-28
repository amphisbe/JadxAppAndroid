package h6;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public abstract class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object[] f32659a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f32660b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f32661c;

    public E() {
        AbstractC3622t.d(4, "initialCapacity");
        this.f32659a = new Object[4];
        this.f32660b = 0;
    }

    public static int d(int i7, int i9) {
        if (i9 < 0) {
            throw new AssertionError("cannot store more than MAX_VALUE elements");
        }
        int iHighestOneBit = i7 + (i7 >> 1) + 1;
        if (iHighestOneBit < i9) {
            iHighestOneBit = Integer.highestOneBit(i9 - 1) << 1;
        }
        if (iHighestOneBit < 0) {
            return Integer.MAX_VALUE;
        }
        return iHighestOneBit;
    }

    public final void a(Object obj) {
        obj.getClass();
        e(this.f32660b + 1);
        Object[] objArr = this.f32659a;
        int i7 = this.f32660b;
        this.f32660b = i7 + 1;
        objArr[i7] = obj;
    }

    public final void b(Object... objArr) {
        int length = objArr.length;
        AbstractC3622t.b(length, objArr);
        e(this.f32660b + length);
        System.arraycopy(objArr, 0, this.f32659a, this.f32660b, length);
        this.f32660b += length;
    }

    public void c(Object obj) {
        a(obj);
    }

    public final void e(int i7) {
        Object[] objArr = this.f32659a;
        if (objArr.length < i7) {
            this.f32659a = Arrays.copyOf(objArr, d(objArr.length, i7));
            this.f32661c = false;
        } else if (this.f32661c) {
            this.f32659a = (Object[]) objArr.clone();
            this.f32661c = false;
        }
    }
}
