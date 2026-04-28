package com.unity3d.ads.core.data.manager;

import A0.e;
import B8.c;
import F2.f;
import G7.d;
import G7.g;
import G7.h;
import G7.i;
import G7.j;
import android.app.ActivityManager;
import android.app.Application;
import android.app.UiModeManager;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Handler;
import android.view.WindowManager;
import android.webkit.WebView;
import com.facebook.appevents.n;
import com.unity3d.services.ads.gmascar.bridges.mobileads.MobileAdsBridge;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ7\u0010\u0011\u001a\u00020\u00102\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J7\u0010\u0013\u001a\u00020\u00102\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0012J7\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010\"\u001a\u00020!2\u0006\u0010 \u001a\u00020\u001d2\u0006\u0010\u0005\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001a\u00020%2\u0006\u0010$\u001a\u00020!H\u0016¢\u0006\u0004\b&\u0010'R\u0014\u0010(\u001a\u00020\u001b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)R\u0014\u0010,\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b*\u0010+¨\u0006-"}, d2 = {"Lcom/unity3d/ads/core/data/manager/AndroidOmidManager;", "Lcom/unity3d/ads/core/data/manager/OmidManager;", "<init>", "()V", "Landroid/content/Context;", "context", "LJ9/A;", "activate", "(Landroid/content/Context;)V", "LG7/i;", "partner", "Landroid/webkit/WebView;", "adView", "", "contentUrl", "customReferenceData", "LG7/d;", "createHtmlAdSessionContext", "(LG7/i;Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;)LG7/d;", "createJavaScriptAdSessionContext", "LG7/f;", "creativeType", "LG7/g;", "impressionType", "LG7/h;", "owner", "mediaEventsOwner", "", "isolateVerificationScripts", "LG7/c;", "createAdSessionConfiguration", "(LG7/f;LG7/g;LG7/h;LG7/h;Z)LG7/c;", "adSessionConfiguration", "LG7/b;", "createAdSession", "(LG7/c;LG7/d;)LG7/b;", "adSession", "LG7/a;", "createAdEvents", "(LG7/b;)LG7/a;", "isActive", "()Z", MobileAdsBridge.versionMethodName, "()Ljava/lang/String;", "version", "unity-ads_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AndroidOmidManager implements OmidManager {
    @Override // com.unity3d.ads.core.data.manager.OmidManager
    public void activate(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        e eVar = F7.a.f3008a;
        Context applicationContext = context.getApplicationContext();
        n.a(applicationContext, "Application Context cannot be null");
        if (eVar.f27a) {
            return;
        }
        eVar.f27a = true;
        f fVarB = f.b();
        Object obj = fVarB.f2916c;
        fVarB.f2917d = new H7.a(new Handler(), applicationContext, new c(7), fVarB);
        I7.b bVar = I7.b.f4081e;
        boolean z3 = applicationContext instanceof Application;
        if (z3) {
            ((Application) applicationContext).registerActivityLifecycleCallbacks(bVar);
        }
        com.bumptech.glide.e.f16573a = (UiModeManager) applicationContext.getSystemService("uimode");
        WindowManager windowManager = L7.b.f5359a;
        L7.b.f5361c = applicationContext.getResources().getDisplayMetrics().density;
        L7.b.f5359a = (WindowManager) applicationContext.getSystemService("window");
        applicationContext.registerReceiver(new B7.c(1), new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"));
        I7.f.f4089b.f4090a = applicationContext.getApplicationContext();
        I7.a aVar = I7.a.f4075f;
        if (aVar.f4078c) {
            return;
        }
        I7.e eVar2 = aVar.f4079d;
        eVar2.getClass();
        if (z3) {
            ((Application) applicationContext).registerActivityLifecycleCallbacks(eVar2);
        }
        eVar2.f4088d = aVar;
        eVar2.f4086b = true;
        ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
        ActivityManager.getMyMemoryState(runningAppProcessInfo);
        eVar2.f4087c = runningAppProcessInfo.importance == 100;
        aVar.f4080e = eVar2.f4087c;
        aVar.f4078c = true;
    }

    @Override // com.unity3d.ads.core.data.manager.OmidManager
    public G7.a createAdEvents(G7.b adSession) {
        Intrinsics.checkNotNullParameter(adSession, "adSession");
        j jVar = (j) adSession;
        n.a(adSession, "AdSession is null");
        K7.a aVar = jVar.f3300e;
        if (((G7.a) aVar.f4736f) != null) {
            throw new IllegalStateException("AdEvents already exists for AdSession");
        }
        if (jVar.f3302g) {
            throw new IllegalStateException("AdSession is finished");
        }
        G7.a aVar2 = new G7.a(jVar);
        aVar.f4736f = aVar2;
        Intrinsics.checkNotNullExpressionValue(aVar2, "createAdEvents(adSession)");
        return aVar2;
    }

    @Override // com.unity3d.ads.core.data.manager.OmidManager
    public G7.b createAdSession(G7.c adSessionConfiguration, d context) {
        Intrinsics.checkNotNullParameter(adSessionConfiguration, "adSessionConfiguration");
        Intrinsics.checkNotNullParameter(context, "context");
        if (!F7.a.f3008a.f27a) {
            throw new IllegalStateException("Method called before OM SDK activation");
        }
        n.a(adSessionConfiguration, "AdSessionConfiguration is null");
        n.a(context, "AdSessionContext is null");
        j jVar = new j(adSessionConfiguration, context);
        Intrinsics.checkNotNullExpressionValue(jVar, "createAdSession(adSessionConfiguration, context)");
        return jVar;
    }

    @Override // com.unity3d.ads.core.data.manager.OmidManager
    public G7.c createAdSessionConfiguration(G7.f creativeType, g impressionType, h owner, h mediaEventsOwner, boolean isolateVerificationScripts) {
        Intrinsics.checkNotNullParameter(creativeType, "creativeType");
        Intrinsics.checkNotNullParameter(impressionType, "impressionType");
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(mediaEventsOwner, "mediaEventsOwner");
        n.a(creativeType, "CreativeType is null");
        n.a(impressionType, "ImpressionType is null");
        n.a(owner, "Impression owner is null");
        if (owner == h.NONE) {
            throw new IllegalArgumentException("Impression owner is none");
        }
        G7.f fVar = G7.f.DEFINED_BY_JAVASCRIPT;
        h hVar = h.NATIVE;
        if (creativeType == fVar && owner == hVar) {
            throw new IllegalArgumentException("ImpressionType/CreativeType can only be defined as DEFINED_BY_JAVASCRIPT if Impression Owner is JavaScript");
        }
        if (impressionType == g.DEFINED_BY_JAVASCRIPT && owner == hVar) {
            throw new IllegalArgumentException("ImpressionType/CreativeType can only be defined as DEFINED_BY_JAVASCRIPT if Impression Owner is JavaScript");
        }
        G7.c cVar = new G7.c(creativeType, impressionType, owner, mediaEventsOwner, isolateVerificationScripts);
        Intrinsics.checkNotNullExpressionValue(cVar, "createAdSessionConfigura…VerificationScripts\n    )");
        return cVar;
    }

    @Override // com.unity3d.ads.core.data.manager.OmidManager
    public d createHtmlAdSessionContext(i partner, WebView adView, String contentUrl, String customReferenceData) {
        n.a(partner, "Partner is null");
        n.a(adView, "WebView is null");
        if (customReferenceData != null && customReferenceData.length() > 256) {
            throw new IllegalArgumentException("CustomReferenceData is greater than 256 characters");
        }
        d dVar = new d(partner, adView, contentUrl, customReferenceData, G7.e.HTML);
        Intrinsics.checkNotNullExpressionValue(dVar, "createHtmlAdSessionConte…customReferenceData\n    )");
        return dVar;
    }

    @Override // com.unity3d.ads.core.data.manager.OmidManager
    public d createJavaScriptAdSessionContext(i partner, WebView adView, String contentUrl, String customReferenceData) {
        n.a(partner, "Partner is null");
        n.a(adView, "WebView is null");
        if (customReferenceData != null && customReferenceData.length() > 256) {
            throw new IllegalArgumentException("CustomReferenceData is greater than 256 characters");
        }
        d dVar = new d(partner, adView, contentUrl, customReferenceData, G7.e.JAVASCRIPT);
        Intrinsics.checkNotNullExpressionValue(dVar, "createJavascriptAdSessio…customReferenceData\n    )");
        return dVar;
    }

    @Override // com.unity3d.ads.core.data.manager.OmidManager
    public String getVersion() {
        Intrinsics.checkNotNullExpressionValue("1.4.9-Unity3d", "getVersion()");
        return "1.4.9-Unity3d";
    }

    @Override // com.unity3d.ads.core.data.manager.OmidManager
    public boolean isActive() {
        return F7.a.f3008a.f27a;
    }
}
