package com.unity3d.services.ads.gmascar.adapters;

import a9.C0704a;
import c9.C1081b;
import com.unity3d.scar.adapter.common.a;
import com.unity3d.scar.adapter.common.b;
import com.unity3d.scar.adapter.common.c;
import com.unity3d.scar.adapter.common.e;
import com.unity3d.services.ads.gmascar.finder.ScarAdapterVersion;
import com.unity3d.services.core.log.DeviceLog;
import com.unity3d.services.core.properties.SdkProperties;
import e9.C3378a;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes4.dex */
public class ScarAdapterFactory {

    /* JADX INFO: renamed from: com.unity3d.services.ads.gmascar.adapters.ScarAdapterFactory$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$unity3d$services$ads$gmascar$finder$ScarAdapterVersion;

        static {
            int[] iArr = new int[ScarAdapterVersion.values().length];
            $SwitchMap$com$unity3d$services$ads$gmascar$finder$ScarAdapterVersion = iArr;
            try {
                iArr[ScarAdapterVersion.V21.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$unity3d$services$ads$gmascar$finder$ScarAdapterVersion[ScarAdapterVersion.V23.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$unity3d$services$ads$gmascar$finder$ScarAdapterVersion[ScarAdapterVersion.NA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private void reportAdapterFailure(ScarAdapterVersion scarAdapterVersion, c cVar) {
        String strG = AbstractC4549a.g("SCAR version ", scarAdapterVersion.name(), " is not supported.");
        cVar.handleError(new a(b.f30822g, strG, new Object[0]));
        DeviceLog.debug(strG);
    }

    public e createScarAdapter(ScarAdapterVersion scarAdapterVersion, c cVar) {
        int i7 = AnonymousClass1.$SwitchMap$com$unity3d$services$ads$gmascar$finder$ScarAdapterVersion[scarAdapterVersion.ordinal()];
        if (i7 == 1) {
            String versionName = SdkProperties.getVersionName();
            Z8.a aVar = new Z8.a(cVar, 0);
            D6.b bVar = new D6.b(versionName, 2);
            C0704a c0704a = new C0704a();
            c0704a.f9118a = bVar;
            aVar.f8920f = c0704a;
            C1081b c1081b = new C1081b();
            c1081b.f12223c = c0704a;
            aVar.f8915a = c1081b;
            return aVar;
        }
        if (i7 != 2) {
            reportAdapterFailure(scarAdapterVersion, cVar);
            return null;
        }
        String versionName2 = SdkProperties.getVersionName();
        Z8.a aVar2 = new Z8.a(cVar, 1);
        D6.b bVar2 = new D6.b(versionName2, 2);
        C3378a c3378a = new C3378a();
        c3378a.f31471a = bVar2;
        aVar2.f8920f = c3378a;
        g9.a aVar3 = new g9.a();
        aVar3.f32387c = c3378a;
        aVar2.f8915a = aVar3;
        return aVar2;
    }
}
