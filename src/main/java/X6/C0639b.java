package X6;

import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;

/* JADX INFO: renamed from: X6.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C0639b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8398a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f8399b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f8400c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0638a f8401d;

    public C0639b(String appId, String deviceModel, String osVersion, C0638a androidAppInfo) {
        r logEnvironment = r.LOG_ENVIRONMENT_PROD;
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(deviceModel, "deviceModel");
        Intrinsics.checkNotNullParameter("2.0.7", "sessionSdkVersion");
        Intrinsics.checkNotNullParameter(osVersion, "osVersion");
        Intrinsics.checkNotNullParameter(logEnvironment, "logEnvironment");
        Intrinsics.checkNotNullParameter(androidAppInfo, "androidAppInfo");
        this.f8398a = appId;
        this.f8399b = deviceModel;
        this.f8400c = osVersion;
        this.f8401d = androidAppInfo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0639b)) {
            return false;
        }
        C0639b c0639b = (C0639b) obj;
        return Intrinsics.areEqual(this.f8398a, c0639b.f8398a) && Intrinsics.areEqual(this.f8399b, c0639b.f8399b) && Intrinsics.areEqual("2.0.7", "2.0.7") && Intrinsics.areEqual(this.f8400c, c0639b.f8400c) && Intrinsics.areEqual(this.f8401d, c0639b.f8401d);
    }

    public final int hashCode() {
        return this.f8401d.hashCode() + ((r.LOG_ENVIRONMENT_PROD.hashCode() + AbstractC3879d.f((((this.f8399b.hashCode() + (this.f8398a.hashCode() * 31)) * 31) + 47594045) * 31, 31, this.f8400c)) * 31);
    }

    public final String toString() {
        return "ApplicationInfo(appId=" + this.f8398a + ", deviceModel=" + this.f8399b + ", sessionSdkVersion=2.0.7, osVersion=" + this.f8400c + ", logEnvironment=" + r.LOG_ENVIRONMENT_PROD + ", androidAppInfo=" + this.f8401d + ')';
    }
}
