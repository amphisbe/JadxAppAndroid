package com.kwai.network.a;

import com.kwai.network.framework.adCommon.model.KNAdInfo;
import com.kwai.network.framework.adCommon.model.KNPackInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import l8.C3852b;
import l8.C3853c;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001d\u0010#\u001a\u0004\u0018\u00010\u001e8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010%\u001a\u00020$8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(¨\u0006)"}, d2 = {"Lcom/kwai/network/feature/reward/model/KwaiRewardData;", "", "Lcom/kwai/network/framework/adCommon/model/KNAdInfo;", "rewardResponse", "Ll8/b;", "rewardConfig", "Ll8/c;", "rewardRequest", "<init>", "(Lcom/kwai/network/framework/adCommon/model/KNAdInfo;Ll8/b;Ll8/c;)V", "", "alreadyShowed", "Z", "getAlreadyShowed", "()Z", "setAlreadyShowed", "(Z)V", "Ll8/b;", "getRewardConfig", "()Ll8/b;", "setRewardConfig", "(Ll8/b;)V", "Ll8/c;", "getRewardRequest", "()Ll8/c;", "setRewardRequest", "(Ll8/c;)V", "Lcom/kwai/network/framework/adCommon/model/KNAdInfo;", "getRewardResponse", "()Lcom/kwai/network/framework/adCommon/model/KNAdInfo;", "Lcom/kuaishou/riaid/proto/nano/RiaidModel;", "riaidModel$delegate", "LJ9/g;", "getRiaidModel", "()Lcom/kuaishou/riaid/proto/nano/RiaidModel;", "riaidModel", "", "trackId", "Ljava/lang/String;", "getTrackId", "()Ljava/lang/String;", "reward_release"}, k = 1, mv = {1, 4, 1})
public final class b5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f21772a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f21773b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final J9.g f21774c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final KNAdInfo f21775d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public C3852b f21776e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C3853c f21777f;

    public static final class a extends Lambda implements W9.a {
        public a() {
            super(0);
        }

        @Override // W9.a
        public Object invoke() {
            KNPackInfo kNPackInfo = b5.this.f21775d.knPackInfo;
            return C3139f.f(kNPackInfo != null ? kNPackInfo.riaidBase64Str : null);
        }
    }

    public b5(KNAdInfo rewardResponse, C3852b rewardConfig, C3853c adRequest) {
        Intrinsics.checkNotNullParameter(rewardResponse, "rewardResponse");
        Intrinsics.checkNotNullParameter(rewardConfig, "rewardConfig");
        Intrinsics.checkNotNullParameter(adRequest, "rewardRequest");
        this.f21775d = rewardResponse;
        this.f21776e = rewardConfig;
        this.f21777f = adRequest;
        Intrinsics.checkNotNullParameter(adRequest, "adRequest");
        String str = (String) adRequest.f35037b.get(String.valueOf(adRequest.hashCode()));
        this.f21773b = str == null ? "" : str;
        this.f21774c = C8.a.l(new a());
    }
}
