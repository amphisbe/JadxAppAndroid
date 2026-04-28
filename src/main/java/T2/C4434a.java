package t2;

import I5.g;
import p2.i;
import p2.o;

/* JADX INFO: renamed from: t2.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4434a implements InterfaceC4437d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f37424b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f37425c = false;

    public C4434a(int i7) {
        this.f37424b = i7;
        if (i7 <= 0) {
            throw new IllegalArgumentException("durationMillis must be > 0.");
        }
    }

    @Override // t2.InterfaceC4437d
    public final InterfaceC4438e a(r2.a aVar, i iVar) {
        if ((iVar instanceof o) && ((o) iVar).f35911c != 1) {
            return new g(aVar, iVar, this.f37424b, this.f37425c);
        }
        return new C4436c(aVar, iVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C4434a) {
            C4434a c4434a = (C4434a) obj;
            if (this.f37424b == c4434a.f37424b && this.f37425c == c4434a.f37425c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f37425c) + (this.f37424b * 31);
    }
}
