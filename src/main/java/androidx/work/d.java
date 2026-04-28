package androidx.work;

import android.net.Uri;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uri f10374a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f10375b;

    public d(Uri uri, boolean z3) {
        this.f10374a = uri;
        this.f10375b = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || d.class != obj.getClass()) {
            return false;
        }
        d dVar = (d) obj;
        return this.f10375b == dVar.f10375b && this.f10374a.equals(dVar.f10374a);
    }

    public final int hashCode() {
        return (this.f10374a.hashCode() * 31) + (this.f10375b ? 1 : 0);
    }
}
