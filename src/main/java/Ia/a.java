package Ia;

import com.ss.ttvideoengine.TTVideoEngineInterface;
import kotlin.jvm.internal.Intrinsics;
import mb.u;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f4100a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f4101b;

    static {
        Intrinsics.checkNotNullExpressionValue(c.j(h.f4124f), "topLevel(...)");
    }

    public a(c packageName, f callableName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(callableName, "callableName");
        this.f4100a = packageName;
        this.f4101b = callableName;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (Intrinsics.areEqual(this.f4100a, aVar.f4100a) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual(this.f4101b, aVar.f4101b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f4101b.hashCode() + ((this.f4100a.hashCode() + TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER) * 961);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        String strB = this.f4100a.b();
        Intrinsics.checkNotNullExpressionValue(strB, "asString(...)");
        sb2.append(u.Z(strB, '.', '/'));
        sb2.append("/");
        sb2.append(this.f4101b);
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
