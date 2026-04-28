package com.vungle.ads.internal.network;

import Ab.c;
import Fb.AbstractC0478b;
import Fb.f;
import J9.A;
import K9.t;
import Pb.D;
import Pb.E;
import Pb.F;
import Pb.InterfaceC0601i;
import Pb.N;
import Pb.P;
import Pb.Q;
import Pb.U;
import Pb.V;
import W9.l;
import a.AbstractC0687a;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.Command;
import com.mbridge.msdk.foundation.entity.b;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.ss.ttvideoengine.log.IVideoEventLogger;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import com.vungle.ads.internal.model.AdPayload;
import com.vungle.ads.internal.model.CommonRequestBody;
import com.vungle.ads.internal.model.ConfigPayload;
import com.vungle.ads.internal.network.converters.EmptyResponseConverter;
import com.vungle.ads.internal.network.converters.JsonConverter;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import mb.u;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 .2\u00020\u0001:\u0001.B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JC\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J/\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00142\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J/\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00142\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0019\u0010\u0017J/\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00142\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001b\u0010\u0017JM\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00142\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u001d2\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\n2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b!\u0010\"J-\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00142\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b#\u0010$J-\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00142\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b%\u0010$J%\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00142\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b&\u0010'R\u001a\u0010\u0003\u001a\u00020\u00028\u0001X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010(\u001a\u0004\b)\u0010*R\u0014\u0010,\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-¨\u0006/"}, d2 = {"Lcom/vungle/ads/internal/network/VungleApiImpl;", "Lcom/vungle/ads/internal/network/VungleApi;", "LPb/i;", "okHttpClient", "<init>", "(LPb/i;)V", "", "ua", MBridgeConstans.DYNAMIC_VIEW_WX_PATH, "placementReferenceId", "", IVideoEventLogger.GEAR_STRATEGY_KEY_HEADERS, "LPb/P;", "defaultBuilder", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)LPb/P;", "LPb/F;", "defaultProtoBufBuilder", "(Ljava/lang/String;LPb/F;)LPb/P;", "Lcom/vungle/ads/internal/model/CommonRequestBody;", TtmlNode.TAG_BODY, "Lcom/vungle/ads/internal/network/Call;", "Lcom/vungle/ads/internal/model/ConfigPayload;", "config", "(Ljava/lang/String;Ljava/lang/String;Lcom/vungle/ads/internal/model/CommonRequestBody;)Lcom/vungle/ads/internal/network/Call;", "Lcom/vungle/ads/internal/model/AdPayload;", b.JSON_KEY_ADS, "Ljava/lang/Void;", "ri", "url", "Lcom/vungle/ads/internal/network/HttpMethod;", "requestType", "LPb/V;", "requestBody", "pingTPAT", "(Ljava/lang/String;Ljava/lang/String;Lcom/vungle/ads/internal/network/HttpMethod;Ljava/util/Map;LPb/V;)Lcom/vungle/ads/internal/network/Call;", "sendMetrics", "(Ljava/lang/String;Ljava/lang/String;LPb/V;)Lcom/vungle/ads/internal/network/Call;", "sendErrors", "sendAdMarkup", "(Ljava/lang/String;LPb/V;)Lcom/vungle/ads/internal/network/Call;", "LPb/i;", "getOkHttpClient$vungle_ads_release", "()LPb/i;", "Lcom/vungle/ads/internal/network/converters/EmptyResponseConverter;", "emptyResponseConverter", "Lcom/vungle/ads/internal/network/converters/EmptyResponseConverter;", "Companion", "vungle-ads_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class VungleApiImpl implements VungleApi {
    private static final String VUNGLE_VERSION = "7.1.0";
    private final EmptyResponseConverter emptyResponseConverter;
    private final InterfaceC0601i okHttpClient;
    private static final AbstractC0478b json = AbstractC0687a.a(new l() { // from class: com.vungle.ads.internal.network.VungleApiImpl$Companion$json$1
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
            Json.f3094e = true;
        }
    });

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[HttpMethod.values().length];
            iArr[HttpMethod.GET.ordinal()] = 1;
            iArr[HttpMethod.POST.ordinal()] = 2;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public VungleApiImpl(InterfaceC0601i okHttpClient) {
        Intrinsics.checkNotNullParameter(okHttpClient, "okHttpClient");
        this.okHttpClient = okHttpClient;
        this.emptyResponseConverter = new EmptyResponseConverter();
    }

    private final P defaultBuilder(String ua2, String path, String placementReferenceId, Map<String, String> headers) {
        P p7 = new P();
        p7.j(path);
        p7.a(Command.HTTP_HEADER_USER_AGENT, ua2);
        p7.a("Vungle-Version", VUNGLE_VERSION);
        p7.a(CommonGatewayClient.HEADER_CONTENT_TYPE, "application/json");
        if (headers != null) {
            Intrinsics.checkNotNullParameter(headers, "<this>");
            String[] strArr = new String[headers.size() * 2];
            int i7 = 0;
            for (Map.Entry<String, String> entry : headers.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                String string = u.s0(key).toString();
                String string2 = u.s0(value).toString();
                M4.l.c(string);
                M4.l.d(string2, string);
                strArr[i7] = string;
                strArr[i7 + 1] = string2;
                i7 += 2;
            }
            p7.e(new D(strArr));
        }
        if (placementReferenceId != null) {
            p7.a("X-Vungle-Placement-Ref-Id", placementReferenceId);
        }
        VungleHeader vungleHeader = VungleHeader.INSTANCE;
        String appVersion = vungleHeader.getAppVersion();
        if (appVersion != null) {
            p7.a("X-VUNGLE-APP-VERSION", appVersion);
        }
        String appId = vungleHeader.getAppId();
        if (appId != null) {
            p7.a("X-Vungle-App-Id", appId);
        }
        return p7;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ P defaultBuilder$default(VungleApiImpl vungleApiImpl, String str, String str2, String str3, Map map, int i7, Object obj) {
        if ((i7 & 4) != 0) {
            str3 = null;
        }
        if ((i7 & 8) != 0) {
            map = null;
        }
        return vungleApiImpl.defaultBuilder(str, str2, str3, map);
    }

    private final P defaultProtoBufBuilder(String ua2, F path) {
        P p7 = new P();
        Intrinsics.checkNotNullParameter(path, "url");
        p7.f6499a = path;
        p7.a(Command.HTTP_HEADER_USER_AGENT, ua2);
        p7.a("Vungle-Version", VUNGLE_VERSION);
        p7.a(CommonGatewayClient.HEADER_CONTENT_TYPE, CommonGatewayClient.HEADER_PROTOBUF);
        VungleHeader vungleHeader = VungleHeader.INSTANCE;
        String appId = vungleHeader.getAppId();
        if (appId != null) {
            p7.a("X-Vungle-App-Id", appId);
        }
        String appVersion = vungleHeader.getAppVersion();
        if (appVersion != null) {
            p7.a("X-VUNGLE-APP-VERSION", appVersion);
        }
        return p7;
    }

    @Override // com.vungle.ads.internal.network.VungleApi
    public Call<AdPayload> ads(String ua2, String path, CommonRequestBody body) {
        List<String> placements;
        Intrinsics.checkNotNullParameter(ua2, "ua");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(body, "body");
        try {
            AbstractC0478b abstractC0478b = json;
            c cVarC = M4.l.C(abstractC0478b.f3082b, Reflection.typeOf(CommonRequestBody.class));
            Intrinsics.checkNotNull(cVarC, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
            String strB = abstractC0478b.b(cVarC, body);
            CommonRequestBody.RequestParam request = body.getRequest();
            P pDefaultBuilder$default = defaultBuilder$default(this, ua2, path, (request == null || (placements = request.getPlacements()) == null) ? null : (String) t.E0(placements), null, 8, null);
            V.Companion.getClass();
            pDefaultBuilder$default.g(U.b(strB, null));
            return new OkHttpCall(((N) this.okHttpClient).b(pDefaultBuilder$default.b()), new JsonConverter(Reflection.typeOf(AdPayload.class)));
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.vungle.ads.internal.network.VungleApi
    public Call<ConfigPayload> config(String ua2, String path, CommonRequestBody body) {
        Intrinsics.checkNotNullParameter(ua2, "ua");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(body, "body");
        try {
            AbstractC0478b abstractC0478b = json;
            c cVarC = M4.l.C(abstractC0478b.f3082b, Reflection.typeOf(CommonRequestBody.class));
            Intrinsics.checkNotNull(cVarC, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
            String strB = abstractC0478b.b(cVarC, body);
            P pDefaultBuilder$default = defaultBuilder$default(this, ua2, path, null, null, 12, null);
            V.Companion.getClass();
            pDefaultBuilder$default.g(U.b(strB, null));
            return new OkHttpCall(((N) this.okHttpClient).b(pDefaultBuilder$default.b()), new JsonConverter(Reflection.typeOf(ConfigPayload.class)));
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: getOkHttpClient$vungle_ads_release, reason: from getter */
    public final InterfaceC0601i getOkHttpClient() {
        return this.okHttpClient;
    }

    @Override // com.vungle.ads.internal.network.VungleApi
    public Call<Void> pingTPAT(String ua2, String url, HttpMethod requestType, Map<String, String> headers, V requestBody) {
        Q qB;
        Intrinsics.checkNotNullParameter(ua2, "ua");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        P pDefaultBuilder$default = defaultBuilder$default(this, ua2, url, null, headers, 4, null);
        int i7 = WhenMappings.$EnumSwitchMapping$0[requestType.ordinal()];
        if (i7 == 1) {
            pDefaultBuilder$default.f("GET", null);
            qB = pDefaultBuilder$default.b();
        } else {
            if (i7 != 2) {
                throw new A0.f();
            }
            if (requestBody == null) {
                requestBody = U.d(V.Companion, new byte[0], null, 0, 6);
            }
            pDefaultBuilder$default.g(requestBody);
            qB = pDefaultBuilder$default.b();
        }
        return new OkHttpCall(((N) this.okHttpClient).b(qB), this.emptyResponseConverter);
    }

    @Override // com.vungle.ads.internal.network.VungleApi
    public Call<Void> ri(String ua2, String path, CommonRequestBody body) {
        Intrinsics.checkNotNullParameter(ua2, "ua");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(body, "body");
        try {
            AbstractC0478b abstractC0478b = json;
            c cVarC = M4.l.C(abstractC0478b.f3082b, Reflection.typeOf(CommonRequestBody.class));
            Intrinsics.checkNotNull(cVarC, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
            String strB = abstractC0478b.b(cVarC, body);
            P pDefaultBuilder$default = defaultBuilder$default(this, ua2, path, null, null, 12, null);
            V.Companion.getClass();
            pDefaultBuilder$default.g(U.b(strB, null));
            return new OkHttpCall(((N) this.okHttpClient).b(pDefaultBuilder$default.b()), this.emptyResponseConverter);
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.vungle.ads.internal.network.VungleApi
    public Call<Void> sendAdMarkup(String path, V requestBody) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(requestBody, "requestBody");
        Intrinsics.checkNotNullParameter(path, "<this>");
        E e2 = new E();
        e2.d(path, null);
        P pDefaultBuilder$default = defaultBuilder$default(this, "debug", e2.a().f().a().f6421i, null, null, 12, null);
        pDefaultBuilder$default.g(requestBody);
        return new OkHttpCall(((N) this.okHttpClient).b(pDefaultBuilder$default.b()), this.emptyResponseConverter);
    }

    @Override // com.vungle.ads.internal.network.VungleApi
    public Call<Void> sendErrors(String ua2, String path, V requestBody) {
        Intrinsics.checkNotNullParameter(ua2, "ua");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(requestBody, "requestBody");
        Intrinsics.checkNotNullParameter(path, "<this>");
        E e2 = new E();
        e2.d(path, null);
        P pDefaultProtoBufBuilder = defaultProtoBufBuilder(ua2, e2.a().f().a());
        pDefaultProtoBufBuilder.g(requestBody);
        return new OkHttpCall(((N) this.okHttpClient).b(pDefaultProtoBufBuilder.b()), this.emptyResponseConverter);
    }

    @Override // com.vungle.ads.internal.network.VungleApi
    public Call<Void> sendMetrics(String ua2, String path, V requestBody) {
        Intrinsics.checkNotNullParameter(ua2, "ua");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(requestBody, "requestBody");
        Intrinsics.checkNotNullParameter(path, "<this>");
        E e2 = new E();
        e2.d(path, null);
        P pDefaultProtoBufBuilder = defaultProtoBufBuilder(ua2, e2.a().f().a());
        pDefaultProtoBufBuilder.g(requestBody);
        return new OkHttpCall(((N) this.okHttpClient).b(pDefaultProtoBufBuilder.b()), this.emptyResponseConverter);
    }
}
