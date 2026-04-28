package v7;

import java.net.URL;

/* JADX INFO: loaded from: classes3.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f38331a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final URL f38332b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f38333c;

    public h(String str, URL url, String str2) {
        this.f38331a = str;
        this.f38332b = url;
        this.f38333c = str2;
    }

    public static h a(String str, URL url, String str2) {
        android.support.v4.media.session.a.b(str, "VendorKey is null or empty");
        android.support.v4.media.session.a.b(str2, "VerificationParameters is null or empty");
        return new h(str, url, str2);
    }
}
