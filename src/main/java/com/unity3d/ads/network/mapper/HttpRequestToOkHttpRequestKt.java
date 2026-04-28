package com.unity3d.ads.network.mapper;

import A0.f;
import K9.t;
import M4.l;
import Pb.D;
import Pb.I;
import Pb.J;
import Pb.P;
import Pb.Q;
import Pb.V;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.unity3d.ads.network.model.HttpBody;
import com.unity3d.ads.network.model.HttpRequest;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mb.u;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0013\u0010\u0007\u001a\u00020\u0006*\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\b\u001a\u0011\u0010\n\u001a\u00020\t*\u00020\u0005¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/unity3d/ads/network/model/HttpBody;", TtmlNode.TAG_BODY, "LPb/V;", "generateOkHttpBody", "(Lcom/unity3d/ads/network/model/HttpBody;)LPb/V;", "Lcom/unity3d/ads/network/model/HttpRequest;", "LPb/D;", "generateOkHttpHeaders", "(Lcom/unity3d/ads/network/model/HttpRequest;)LPb/D;", "LPb/Q;", "toOkHttpRequest", "(Lcom/unity3d/ads/network/model/HttpRequest;)LPb/Q;", "unity-ads_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHttpRequestToOkHttpRequest.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HttpRequestToOkHttpRequest.kt\ncom/unity3d/ads/network/mapper/HttpRequestToOkHttpRequestKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,25:1\n1#2:26\n215#3,2:27\n*S KotlinDebug\n*F\n+ 1 HttpRequestToOkHttpRequest.kt\ncom/unity3d/ads/network/mapper/HttpRequestToOkHttpRequestKt\n*L\n17#1:27,2\n*E\n"})
public final class HttpRequestToOkHttpRequestKt {
    private static final V generateOkHttpBody(HttpBody httpBody) {
        if (httpBody instanceof HttpBody.StringBody) {
            Pattern pattern = J.f6422d;
            return V.create(I.b("text/plain;charset=utf-8"), ((HttpBody.StringBody) httpBody).getContent());
        }
        if (httpBody instanceof HttpBody.ByteArrayBody) {
            Pattern pattern2 = J.f6422d;
            return V.create(I.b("text/plain;charset=utf-8"), ((HttpBody.ByteArrayBody) httpBody).getContent());
        }
        if (httpBody instanceof HttpBody.EmptyBody) {
            return null;
        }
        throw new f();
    }

    private static final D generateOkHttpHeaders(HttpRequest httpRequest) {
        ArrayList arrayList = new ArrayList(20);
        for (Map.Entry<String, List<String>> entry : httpRequest.getHeaders().entrySet()) {
            String name = entry.getKey();
            String value = t.J0(entry.getValue(), ",", null, null, null, 62);
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(value, "value");
            l.c(name);
            l.d(value, name);
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(value, "value");
            arrayList.add(name);
            arrayList.add(u.s0(value).toString());
        }
        D d9 = new D((String[]) arrayList.toArray(new String[0]));
        Intrinsics.checkNotNullExpressionValue(d9, "Builder()\n    .also { he…ng(\",\")) } }\n    .build()");
        return d9;
    }

    public static final Q toOkHttpRequest(HttpRequest httpRequest) {
        Intrinsics.checkNotNullParameter(httpRequest, "<this>");
        P p7 = new P();
        p7.j(u.Y(u.t0(httpRequest.getBaseURL(), '/') + '/' + u.t0(httpRequest.getPath(), '/'), "/"));
        p7.f(httpRequest.getMethod().toString(), generateOkHttpBody(httpRequest.getBody()));
        p7.e(generateOkHttpHeaders(httpRequest));
        Q qB = p7.b();
        Intrinsics.checkNotNullExpressionValue(qB, "Builder()\n    .url(\"${ba…tpHeaders())\n    .build()");
        return qB;
    }
}
