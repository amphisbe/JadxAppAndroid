package aa;

import K9.o;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: aa.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0706b extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9122a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f9123b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f9124c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f9125d;

    public C0706b(char c5, char c8, int i7) {
        this.f9122a = i7;
        this.f9123b = c8;
        boolean z3 = false;
        if (i7 <= 0 ? Intrinsics.compare((int) c5, (int) c8) >= 0 : Intrinsics.compare((int) c5, (int) c8) <= 0) {
            z3 = true;
        }
        this.f9124c = z3;
        this.f9125d = z3 ? c5 : c8;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f9124c;
    }

    @Override // K9.o
    public final char nextChar() {
        int i7 = this.f9125d;
        if (i7 != this.f9123b) {
            this.f9125d = this.f9122a + i7;
        } else {
            if (!this.f9124c) {
                throw new NoSuchElementException();
            }
            this.f9124c = false;
        }
        return (char) i7;
    }
}
