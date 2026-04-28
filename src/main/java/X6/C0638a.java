package X6;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;

/* JADX INFO: renamed from: X6.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C0638a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8392a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f8393b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f8394c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f8395d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0655s f8396e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f8397f;

    public C0638a(String packageName, String versionName, String appBuildVersion, String deviceManufacturer, C0655s currentProcessDetails, ArrayList appProcessDetails) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(versionName, "versionName");
        Intrinsics.checkNotNullParameter(appBuildVersion, "appBuildVersion");
        Intrinsics.checkNotNullParameter(deviceManufacturer, "deviceManufacturer");
        Intrinsics.checkNotNullParameter(currentProcessDetails, "currentProcessDetails");
        Intrinsics.checkNotNullParameter(appProcessDetails, "appProcessDetails");
        this.f8392a = packageName;
        this.f8393b = versionName;
        this.f8394c = appBuildVersion;
        this.f8395d = deviceManufacturer;
        this.f8396e = currentProcessDetails;
        this.f8397f = appProcessDetails;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0638a)) {
            return false;
        }
        C0638a c0638a = (C0638a) obj;
        return Intrinsics.areEqual(this.f8392a, c0638a.f8392a) && Intrinsics.areEqual(this.f8393b, c0638a.f8393b) && Intrinsics.areEqual(this.f8394c, c0638a.f8394c) && Intrinsics.areEqual(this.f8395d, c0638a.f8395d) && Intrinsics.areEqual(this.f8396e, c0638a.f8396e) && Intrinsics.areEqual(this.f8397f, c0638a.f8397f);
    }

    public final int hashCode() {
        return this.f8397f.hashCode() + ((this.f8396e.hashCode() + AbstractC3879d.f(AbstractC3879d.f(AbstractC3879d.f(this.f8392a.hashCode() * 31, 31, this.f8393b), 31, this.f8394c), 31, this.f8395d)) * 31);
    }

    public final String toString() {
        return "AndroidApplicationInfo(packageName=" + this.f8392a + ", versionName=" + this.f8393b + ", appBuildVersion=" + this.f8394c + ", deviceManufacturer=" + this.f8395d + ", currentProcessDetails=" + this.f8396e + ", appProcessDetails=" + this.f8397f + ')';
    }
}
