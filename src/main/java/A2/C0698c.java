package a2;

/* JADX INFO: renamed from: a2.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0698c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9069a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Long f9070b;

    public C0698c(String str, long j) {
        this.f9069a = str;
        this.f9070b = Long.valueOf(j);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0698c)) {
            return false;
        }
        C0698c c0698c = (C0698c) obj;
        if (!this.f9069a.equals(c0698c.f9069a)) {
            return false;
        }
        Long l9 = c0698c.f9070b;
        Long l10 = this.f9070b;
        return l10 != null ? l10.equals(l9) : l9 == null;
    }

    public final int hashCode() {
        int iHashCode = this.f9069a.hashCode() * 31;
        Long l9 = this.f9070b;
        return iHashCode + (l9 != null ? l9.hashCode() : 0);
    }
}
