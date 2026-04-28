package A6;

import B8.d;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f235a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f236b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f237c;

    public a(int i7, String str) {
        this.f237c = i7;
        this.f236b = str;
    }

    public String toString() {
        switch (this.f235a) {
            case 1:
                StringBuilder sb2 = new StringBuilder("VodConfig{cacheDirPath='");
                sb2.append(this.f236b);
                sb2.append("', maxCacheSize=");
                return AbstractC3879d.p(sb2, this.f237c, ", loaderType=0}");
            default:
                return super.toString();
        }
    }

    public a(d dVar) {
        this.f236b = (String) dVar.f578d;
        this.f237c = dVar.f576b;
    }
}
