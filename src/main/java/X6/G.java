package X6;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final O f8341a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0639b f8342b;

    public G(O sessionData, C0639b applicationInfo) {
        EnumC0648k eventType = EnumC0648k.SESSION_START;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(sessionData, "sessionData");
        Intrinsics.checkNotNullParameter(applicationInfo, "applicationInfo");
        this.f8341a = sessionData;
        this.f8342b = applicationInfo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof G)) {
            return false;
        }
        G g10 = (G) obj;
        g10.getClass();
        return Intrinsics.areEqual(this.f8341a, g10.f8341a) && Intrinsics.areEqual(this.f8342b, g10.f8342b);
    }

    public final int hashCode() {
        return this.f8342b.hashCode() + ((this.f8341a.hashCode() + (EnumC0648k.SESSION_START.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "SessionEvent(eventType=" + EnumC0648k.SESSION_START + ", sessionData=" + this.f8341a + ", applicationInfo=" + this.f8342b + ')';
    }
}
