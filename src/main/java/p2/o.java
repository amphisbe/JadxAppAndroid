package p2;

import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;
import t.AbstractC4428f;

/* JADX INFO: loaded from: classes.dex */
public final class o extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Drawable f35909a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h f35910b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f35911c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final n2.b f35912d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f35913e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f35914f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f35915g;

    public o(Drawable drawable, h hVar, int i7, n2.b bVar, String str, boolean z3, boolean z7) {
        this.f35909a = drawable;
        this.f35910b = hVar;
        this.f35911c = i7;
        this.f35912d = bVar;
        this.f35913e = str;
        this.f35914f = z3;
        this.f35915g = z7;
    }

    @Override // p2.i
    public final Drawable a() {
        return this.f35909a;
    }

    @Override // p2.i
    public final h b() {
        return this.f35910b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof o) {
            o oVar = (o) obj;
            if (Intrinsics.areEqual(this.f35909a, oVar.f35909a) && Intrinsics.areEqual(this.f35910b, oVar.f35910b) && this.f35911c == oVar.f35911c && Intrinsics.areEqual(this.f35912d, oVar.f35912d) && Intrinsics.areEqual(this.f35913e, oVar.f35913e) && this.f35914f == oVar.f35914f && this.f35915g == oVar.f35915g) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iD = (AbstractC4428f.d(this.f35911c) + ((this.f35910b.hashCode() + (this.f35909a.hashCode() * 31)) * 31)) * 31;
        n2.b bVar = this.f35912d;
        int iHashCode = (iD + (bVar != null ? bVar.hashCode() : 0)) * 31;
        String str = this.f35913e;
        return Boolean.hashCode(this.f35915g) + com.mbridge.msdk.video.bt.component.e.b((iHashCode + (str != null ? str.hashCode() : 0)) * 31, 31, this.f35914f);
    }
}
