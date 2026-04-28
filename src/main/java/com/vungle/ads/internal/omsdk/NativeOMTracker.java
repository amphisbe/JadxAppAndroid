package com.vungle.ads.internal.omsdk;

import Ab.c;
import Fb.AbstractC0478b;
import Fb.f;
import Fb.p;
import J9.A;
import Q7.a;
import Q7.b;
import Q7.d;
import Q7.e;
import Q7.g;
import W9.l;
import Y1.h;
import a.AbstractC0687a;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import com.mbridge.msdk.MBridgeConstans;
import com.vungle.ads.BuildConfig;
import com.vungle.ads.internal.model.OmSdkData;
import com.vungle.ads.internal.util.Logger;
import java.net.URL;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import mb.AbstractC3930a;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\rR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/vungle/ads/internal/omsdk/NativeOMTracker;", "", "", "omSdkData", "omSdkJS", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "LJ9/A;", "start", "(Landroid/view/View;)V", "stop", "()V", "impressionOccurred", "LFb/b;", "json", "LFb/b;", "LQ7/b;", "adSession", "LQ7/b;", "LQ7/a;", "adEvents", "LQ7/a;", "vungle-ads_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class NativeOMTracker {
    private a adEvents;
    private b adSession;
    private final AbstractC0478b json;

    public NativeOMTracker(String omSdkData, String omSdkJS) {
        OmSdkData omSdkData2;
        Intrinsics.checkNotNullParameter(omSdkData, "omSdkData");
        Intrinsics.checkNotNullParameter(omSdkJS, "omSdkJS");
        p pVarA = AbstractC0687a.a(new l() { // from class: com.vungle.ads.internal.omsdk.NativeOMTracker$json$1
            @Override // W9.l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((f) obj);
                return A.f4453a;
            }

            public final void invoke(f Json) {
                Intrinsics.checkNotNullParameter(Json, "$this$Json");
                Json.f3092c = true;
                Json.f3090a = true;
                Json.f3091b = false;
            }
        });
        this.json = pVarA;
        try {
            h hVarP = h.p(d.NATIVE_DISPLAY, e.BEGIN_TO_RENDER, Q7.f.NATIVE, Q7.f.NONE);
            if (TextUtils.isEmpty(BuildConfig.OMSDK_PARTNER_NAME)) {
                throw new IllegalArgumentException("Name is null or empty");
            }
            if (TextUtils.isEmpty(BuildConfig.VERSION_NAME)) {
                throw new IllegalArgumentException("Version is null or empty");
            }
            N6.e eVar = new N6.e(13);
            byte[] bArrDecode = Base64.decode(omSdkData, 0);
            if (bArrDecode != null) {
                String str = new String(bArrDecode, AbstractC3930a.f34522a);
                c cVarC = M4.l.C(pVarA.f3082b, Reflection.typeOf(OmSdkData.class));
                Intrinsics.checkNotNull(cVarC, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
                omSdkData2 = (OmSdkData) pVarA.a(cVarC, str);
            } else {
                omSdkData2 = null;
            }
            String vendorKey = omSdkData2 != null ? omSdkData2.getVendorKey() : null;
            URL url = new URL(omSdkData2 != null ? omSdkData2.getVendorURL() : null);
            String params = omSdkData2 != null ? omSdkData2.getParams() : null;
            if (TextUtils.isEmpty(vendorKey)) {
                throw new IllegalArgumentException("VendorKey is null or empty");
            }
            if (TextUtils.isEmpty(params)) {
                throw new IllegalArgumentException("VerificationParameters is null or empty");
            }
            g verificationScriptResource = new g(vendorKey, url, params);
            Intrinsics.checkNotNullExpressionValue(verificationScriptResource, "verificationScriptResource");
            List listX = Yb.l.X(verificationScriptResource);
            S3.b.b(omSdkJS, "OM SDK JS script content is null");
            S3.b.b(listX, "VerificationScriptResources is null");
            this.adSession = b.a(hVarP, new Ba.d(eVar, null, omSdkJS, listX, Q7.c.NATIVE));
        } catch (Exception e2) {
            Logger.INSTANCE.e("NativeOMTracker", "error occured when create omsdk adSession:", e2);
        }
    }

    public final void impressionOccurred() {
        a aVar = this.adEvents;
        if (aVar != null) {
            Q7.h hVar = aVar.f6719a;
            boolean z3 = hVar.f6747g;
            if (z3) {
                throw new IllegalStateException("AdSession is finished");
            }
            if (Q7.f.NATIVE != ((Q7.f) hVar.f6742b.f8618b)) {
                throw new IllegalStateException("Impression event is not expected from the Native AdSession");
            }
            if (!hVar.f6746f || z3) {
                try {
                    hVar.d();
                } catch (Exception unused) {
                }
            }
            if (!hVar.f6746f || hVar.f6747g) {
                return;
            }
            if (hVar.f6749i) {
                throw new IllegalStateException("Impression event can only be sent once");
            }
            K7.a aVar2 = hVar.f6745e;
            S7.g.f7324a.a(aVar2.g(), "publishImpressionEvent", aVar2.f4732b);
            hVar.f6749i = true;
        }
    }

    public final void start(View view) {
        b bVar;
        Intrinsics.checkNotNullParameter(view, "view");
        if (!P7.a.f6379a.f27a || (bVar = this.adSession) == null) {
            return;
        }
        bVar.c(view);
        bVar.d();
        Q7.h hVar = (Q7.h) bVar;
        K7.a aVar = hVar.f6745e;
        if (((a) aVar.f4736f) != null) {
            throw new IllegalStateException("AdEvents already exists for AdSession");
        }
        boolean z3 = hVar.f6747g;
        if (z3) {
            throw new IllegalStateException("AdSession is finished");
        }
        a aVar2 = new a(hVar);
        aVar.f4736f = aVar2;
        this.adEvents = aVar2;
        if (!hVar.f6746f) {
            throw new IllegalStateException("AdSession is not started");
        }
        if (z3) {
            throw new IllegalStateException("AdSession is finished");
        }
        if (Q7.f.NATIVE != ((Q7.f) hVar.f6742b.f8618b)) {
            throw new IllegalStateException("Impression event is not expected from the Native AdSession");
        }
        if (hVar.j) {
            throw new IllegalStateException("Loaded event can only be sent once");
        }
        S7.g.f7324a.a(aVar.g(), "publishLoadedEvent", null, aVar.f4732b);
        hVar.j = true;
    }

    public final void stop() {
        b bVar = this.adSession;
        if (bVar != null) {
            bVar.b();
        }
        this.adSession = null;
    }
}
