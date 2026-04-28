package X6;

import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes3.dex */
public final class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8337a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f8338b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f8339c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f8340d;

    public F(String sessionId, String firstSessionId, int i7, long j) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(firstSessionId, "firstSessionId");
        this.f8337a = sessionId;
        this.f8338b = firstSessionId;
        this.f8339c = i7;
        this.f8340d = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof F)) {
            return false;
        }
        F f5 = (F) obj;
        return Intrinsics.areEqual(this.f8337a, f5.f8337a) && Intrinsics.areEqual(this.f8338b, f5.f8338b) && this.f8339c == f5.f8339c && this.f8340d == f5.f8340d;
    }

    public final int hashCode() {
        return Long.hashCode(this.f8340d) + com.mbridge.msdk.video.bt.component.e.a(this.f8339c, AbstractC3879d.f(this.f8337a.hashCode() * 31, 31, this.f8338b), 31);
    }

    public final String toString() {
        return "SessionDetails(sessionId=" + this.f8337a + ", firstSessionId=" + this.f8338b + ", sessionIndex=" + this.f8339c + ", sessionStartTimestampUs=" + this.f8340d + ')';
    }
}
