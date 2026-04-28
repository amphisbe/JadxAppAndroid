package Ha;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class e extends com.bumptech.glide.d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f3856c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f3857d;

    public e(String name, String desc) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(desc, "desc");
        this.f3856c = name;
        this.f3857d = desc;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.areEqual(this.f3856c, eVar.f3856c) && Intrinsics.areEqual(this.f3857d, eVar.f3857d);
    }

    public final int hashCode() {
        return this.f3857d.hashCode() + (this.f3856c.hashCode() * 31);
    }

    @Override // com.bumptech.glide.d
    public final String k() {
        return this.f3856c + this.f3857d;
    }
}
