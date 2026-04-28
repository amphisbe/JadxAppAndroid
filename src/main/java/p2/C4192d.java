package p2;

import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: p2.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4192d extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Drawable f35843a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h f35844b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Throwable f35845c;

    public C4192d(Drawable drawable, h hVar, Throwable th) {
        this.f35843a = drawable;
        this.f35844b = hVar;
        this.f35845c = th;
    }

    @Override // p2.i
    public final Drawable a() {
        return this.f35843a;
    }

    @Override // p2.i
    public final h b() {
        return this.f35844b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C4192d) {
            C4192d c4192d = (C4192d) obj;
            if (Intrinsics.areEqual(this.f35843a, c4192d.f35843a)) {
                if (Intrinsics.areEqual(this.f35844b, c4192d.f35844b) && Intrinsics.areEqual(this.f35845c, c4192d.f35845c)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        Drawable drawable = this.f35843a;
        return this.f35845c.hashCode() + ((this.f35844b.hashCode() + ((drawable != null ? drawable.hashCode() : 0) * 31)) * 31);
    }
}
