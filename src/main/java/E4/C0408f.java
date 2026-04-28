package E4;

import com.android.billingclient.api.Purchase;
import kotlin.jvm.internal.Intrinsics;
import ob.C4155k;

/* JADX INFO: renamed from: E4.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0408f implements W9.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2250a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C4155k f2251b;

    public /* synthetic */ C0408f(C4155k c4155k, int i7) {
        this.f2250a = i7;
        this.f2251b = c4155k;
    }

    @Override // W9.l
    public final Object invoke(Object obj) {
        switch (this.f2250a) {
            case 0:
                Purchase purchase = (Purchase) obj;
                Intrinsics.checkNotNullParameter(purchase, "purchase");
                try {
                    this.f2251b.resumeWith(purchase);
                    break;
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                return J9.A.f4453a;
            case 1:
                String msg = (String) obj;
                Intrinsics.checkNotNullParameter(msg, "msg");
                y2.g.a("openGooglePlay: " + msg);
                try {
                    this.f2251b.resumeWith(null);
                    break;
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
                return J9.A.f4453a;
            default:
                J9.A a3 = J9.A.f4453a;
                this.f2251b.resumeWith(a3);
                return a3;
        }
    }
}
