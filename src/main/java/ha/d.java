package Ha;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends com.bumptech.glide.d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f3854c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f3855d;

    public d(String name, String desc) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(desc, "desc");
        this.f3854c = name;
        this.f3855d = desc;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.areEqual(this.f3854c, dVar.f3854c) && Intrinsics.areEqual(this.f3855d, dVar.f3855d);
    }

    public final int hashCode() {
        return this.f3855d.hashCode() + (this.f3854c.hashCode() * 31);
    }

    @Override // com.bumptech.glide.d
    public final String k() {
        return this.f3854c + ':' + this.f3855d;
    }
}
