package o2;

import Pb.C0600h;
import Pb.I;
import Pb.J;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: o2.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4098a extends Lambda implements W9.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f35360e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C4099b f35361f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4098a(C4099b c4099b, int i7) {
        super(0);
        this.f35360e = i7;
        this.f35361f = c4099b;
    }

    @Override // W9.a
    public final Object invoke() {
        C4099b c4099b = this.f35361f;
        switch (this.f35360e) {
            case 0:
                C0600h c0600h = C0600h.f6588n;
                return C8.a.q(c4099b.f35367f);
            default:
                String strB = c4099b.f35367f.b(CommonGatewayClient.HEADER_CONTENT_TYPE);
                if (strB == null) {
                    return null;
                }
                Pattern pattern = J.f6422d;
                return I.b(strB);
        }
    }
}
