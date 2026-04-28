package H2;

import K2.C0512c;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;

/* JADX INFO: loaded from: classes.dex */
public final class x implements r, P2.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3788a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Resources f3789b;

    public /* synthetic */ x(Resources resources, int i7) {
        this.f3788a = i7;
        this.f3789b = resources;
    }

    @Override // P2.a
    public D2.B l(D2.B b8, B2.h hVar) {
        if (b8 == null) {
            return null;
        }
        return new C0512c(this.f3789b, b8);
    }

    @Override // H2.r
    public q q0(w wVar) {
        switch (this.f3788a) {
            case 0:
                return new C0489b(this.f3789b, wVar.a(Uri.class, AssetFileDescriptor.class));
            default:
                return new C0489b(this.f3789b, A.f3731b);
        }
    }
}
