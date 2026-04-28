package E4;

import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import kotlin.jvm.internal.Intrinsics;
import ob.InterfaceC4131A;

/* JADX INFO: loaded from: classes2.dex */
public final class U extends P9.j implements W9.p {
    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new U(2, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((U) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(J9.A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        String str = "";
        O9.a aVar = O9.a.f6161a;
        I4.d.u(obj);
        try {
            AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(com.example.shortsky.b.a());
            Intrinsics.checkNotNullExpressionValue(advertisingIdInfo, "getAdvertisingIdInfo(...)");
            String id = advertisingIdInfo.getId();
            if (id != null) {
                str = id;
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        y2.g.b("advertisingId-->".concat(str));
        return str;
    }
}
