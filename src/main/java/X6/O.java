package X6;

import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes3.dex */
public final class O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8371a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f8372b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f8373c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f8374d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0647j f8375e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f8376f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f8377g;

    public O(String sessionId, String firstSessionId, int i7, long j, C0647j dataCollectionStatus, String firebaseInstallationId, String firebaseAuthenticationToken) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(firstSessionId, "firstSessionId");
        Intrinsics.checkNotNullParameter(dataCollectionStatus, "dataCollectionStatus");
        Intrinsics.checkNotNullParameter(firebaseInstallationId, "firebaseInstallationId");
        Intrinsics.checkNotNullParameter(firebaseAuthenticationToken, "firebaseAuthenticationToken");
        this.f8371a = sessionId;
        this.f8372b = firstSessionId;
        this.f8373c = i7;
        this.f8374d = j;
        this.f8375e = dataCollectionStatus;
        this.f8376f = firebaseInstallationId;
        this.f8377g = firebaseAuthenticationToken;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof O)) {
            return false;
        }
        O o9 = (O) obj;
        return Intrinsics.areEqual(this.f8371a, o9.f8371a) && Intrinsics.areEqual(this.f8372b, o9.f8372b) && this.f8373c == o9.f8373c && this.f8374d == o9.f8374d && Intrinsics.areEqual(this.f8375e, o9.f8375e) && Intrinsics.areEqual(this.f8376f, o9.f8376f) && Intrinsics.areEqual(this.f8377g, o9.f8377g);
    }

    public final int hashCode() {
        return this.f8377g.hashCode() + AbstractC3879d.f((this.f8375e.hashCode() + AbstractC4549a.c(this.f8374d, com.mbridge.msdk.video.bt.component.e.a(this.f8373c, AbstractC3879d.f(this.f8371a.hashCode() * 31, 31, this.f8372b), 31), 31)) * 31, 31, this.f8376f);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SessionInfo(sessionId=");
        sb2.append(this.f8371a);
        sb2.append(", firstSessionId=");
        sb2.append(this.f8372b);
        sb2.append(", sessionIndex=");
        sb2.append(this.f8373c);
        sb2.append(", eventTimestampUs=");
        sb2.append(this.f8374d);
        sb2.append(", dataCollectionStatus=");
        sb2.append(this.f8375e);
        sb2.append(", firebaseInstallationId=");
        sb2.append(this.f8376f);
        sb2.append(", firebaseAuthenticationToken=");
        return com.applovin.impl.N.n(sb2, this.f8377g, ')');
    }
}
