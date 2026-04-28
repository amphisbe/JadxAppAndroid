package com.kwai.network.a;

import com.kwai.network.framework.adCommon.model.KNAdInfo;
import com.kwai.network.framework.adCommon.model.KNPackInfo;
import com.vungle.ads.internal.ui.AdActivity;
import j8.C3711b;
import j8.C3712c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001d\u0010%\u001a\u0004\u0018\u00010 8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010'\u001a\u00020&8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*¨\u0006+"}, d2 = {"Lcom/kwai/network/feature/interstitial/model/KwaiInterstitialData;", "", "Lcom/kwai/network/framework/adCommon/model/KNAdInfo;", "knAdInfo", "Lj8/b;", "config", "Lj8/c;", AdActivity.REQUEST_KEY_EXTRA, "<init>", "(Lcom/kwai/network/framework/adCommon/model/KNAdInfo;Lj8/b;Lj8/c;)V", "", "alreadyShowed", "Z", "getAlreadyShowed", "()Z", "setAlreadyShowed", "(Z)V", "Lj8/b;", "getConfig", "()Lj8/b;", "setConfig", "(Lj8/b;)V", "Lcom/kwai/network/framework/adCommon/model/KNAdInfo;", "getKnAdInfo", "()Lcom/kwai/network/framework/adCommon/model/KNAdInfo;", "setKnAdInfo", "(Lcom/kwai/network/framework/adCommon/model/KNAdInfo;)V", "Lj8/c;", "getRequest", "()Lj8/c;", "setRequest", "(Lj8/c;)V", "Lcom/kuaishou/riaid/proto/nano/RiaidModel;", "riaidModel$delegate", "LJ9/g;", "getRiaidModel", "()Lcom/kuaishou/riaid/proto/nano/RiaidModel;", "riaidModel", "", "trackId", "Ljava/lang/String;", "getTrackId", "()Ljava/lang/String;", "interstitial_release"}, k = 1, mv = {1, 4, 1})
public final class h4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f22241a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f22242b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final J9.g f22243c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public KNAdInfo f22244d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public C3711b f22245e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C3712c f22246f;

    public static final class a extends Lambda implements W9.a {
        public a() {
            super(0);
        }

        @Override // W9.a
        public Object invoke() {
            KNPackInfo kNPackInfo = h4.this.f22244d.knPackInfo;
            return C3139f.f(kNPackInfo != null ? kNPackInfo.riaidBase64Str : null);
        }
    }

    public h4(KNAdInfo knAdInfo, C3711b config, C3712c adRequest) {
        Intrinsics.checkNotNullParameter(knAdInfo, "knAdInfo");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(adRequest, "request");
        this.f22244d = knAdInfo;
        this.f22245e = config;
        this.f22246f = adRequest;
        Intrinsics.checkNotNullParameter(adRequest, "adRequest");
        String str = (String) adRequest.f35037b.get(String.valueOf(adRequest.hashCode()));
        this.f22242b = str == null ? "" : str;
        this.f22243c = C8.a.l(new a());
    }
}
