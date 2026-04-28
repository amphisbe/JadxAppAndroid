package B8;

import android.content.Context;
import com.pandora.ttlicense2.LicenseManager;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f566a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f567b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f568c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f569d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f570e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LicenseManager.Callback f571f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final A6.a f572g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final c f573h;

    public b(a aVar) {
        this.f566a = aVar.f558a;
        this.f567b = aVar.f559b;
        this.f568c = aVar.f560c;
        this.f569d = aVar.f561d;
        this.f570e = aVar.f562e;
        this.f571f = aVar.f563f;
        this.f572g = aVar.f564g;
        this.f573h = aVar.f565h;
    }

    public final String toString() {
        return "Config{applicationContext=" + this.f566a + ", appID='" + this.f567b + "', appName='" + this.f568c + "', appVersion='null', appChannel='" + this.f569d + "', appRegion='singapore', licenseUri='" + this.f570e + "', licenseCallback='" + this.f571f + "', securityDeviceId=true, vodConfig=" + this.f572g + '}';
    }
}
