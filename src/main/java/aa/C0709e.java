package aa;

import K9.C;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: aa.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0709e extends C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9129a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f9130b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f9131c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f9132d;

    public C0709e(int i7, int i9, int i10) {
        this.f9129a = i10;
        this.f9130b = i9;
        boolean z3 = false;
        if (i10 <= 0 ? i7 >= i9 : i7 <= i9) {
            z3 = true;
        }
        this.f9131c = z3;
        this.f9132d = z3 ? i7 : i9;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f9131c;
    }

    @Override // K9.C
    public final int nextInt() {
        int i7 = this.f9132d;
        if (i7 != this.f9130b) {
            this.f9132d = this.f9129a + i7;
        } else {
            if (!this.f9131c) {
                throw new NoSuchElementException();
            }
            this.f9131c = false;
        }
        return i7;
    }
}
