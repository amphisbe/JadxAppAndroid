package com.unity3d.services.core.network.mapper;

import K9.t;
import M4.l;
import Pb.D;
import Pb.I;
import Pb.J;
import Pb.P;
import Pb.Q;
import Pb.V;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import com.unity3d.services.core.network.model.HttpRequest;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mb.u;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0019\u0010\u0005\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0002¢\u0006\u0004\b\u0005\u0010\u0004\u001a\u0013\u0010\b\u001a\u00020\u0007*\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\t\u001a\u0011\u0010\u000b\u001a\u00020\n*\u00020\u0006¢\u0006\u0004\b\u000b\u0010\f\u001a\u0011\u0010\r\u001a\u00020\n*\u00020\u0006¢\u0006\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"", TtmlNode.TAG_BODY, "LPb/V;", "generateOkHttpBody", "(Ljava/lang/Object;)LPb/V;", "generateOkHttpProtobufBody", "Lcom/unity3d/services/core/network/model/HttpRequest;", "LPb/D;", "generateOkHttpHeaders", "(Lcom/unity3d/services/core/network/model/HttpRequest;)LPb/D;", "LPb/Q;", "toOkHttpRequest", "(Lcom/unity3d/services/core/network/model/HttpRequest;)LPb/Q;", "toOkHttpProtoRequest", "unity-ads_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHttpRequestToOkHttpRequest.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HttpRequestToOkHttpRequest.kt\ncom/unity3d/services/core/network/mapper/HttpRequestToOkHttpRequestKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,37:1\n1#2:38\n215#3,2:39\n*S KotlinDebug\n*F\n+ 1 HttpRequestToOkHttpRequest.kt\ncom/unity3d/services/core/network/mapper/HttpRequestToOkHttpRequestKt\n*L\n23#1:39,2\n*E\n"})
public final class HttpRequestToOkHttpRequestKt {
    private static final V generateOkHttpBody(Object obj) {
        if (obj instanceof byte[]) {
            Pattern pattern = J.f6422d;
            V vCreate = V.create(I.b("text/plain;charset=utf-8"), (byte[]) obj);
            Intrinsics.checkNotNullExpressionValue(vCreate, "create(MediaType.parse(\"…in;charset=utf-8\"), body)");
            return vCreate;
        }
        if (obj instanceof String) {
            Pattern pattern2 = J.f6422d;
            V vCreate2 = V.create(I.b("text/plain;charset=utf-8"), (String) obj);
            Intrinsics.checkNotNullExpressionValue(vCreate2, "create(MediaType.parse(\"…in;charset=utf-8\"), body)");
            return vCreate2;
        }
        Pattern pattern3 = J.f6422d;
        V vCreate3 = V.create(I.b("text/plain;charset=utf-8"), "");
        Intrinsics.checkNotNullExpressionValue(vCreate3, "create(MediaType.parse(\"…lain;charset=utf-8\"), \"\")");
        return vCreate3;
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

    private static final V generateOkHttpProtobufBody(Object obj) {
        if (obj instanceof byte[]) {
            Pattern pattern = J.f6422d;
            V vCreate = V.create(I.b(CommonGatewayClient.HEADER_PROTOBUF), (byte[]) obj);
            Intrinsics.checkNotNullExpressionValue(vCreate, "create(MediaType.parse(\"…ation/x-protobuf\"), body)");
            return vCreate;
        }
        if (obj instanceof String) {
            Pattern pattern2 = J.f6422d;
            V vCreate2 = V.create(I.b(CommonGatewayClient.HEADER_PROTOBUF), (String) obj);
            Intrinsics.checkNotNullExpressionValue(vCreate2, "create(MediaType.parse(\"…ation/x-protobuf\"), body)");
            return vCreate2;
        }
        Pattern pattern3 = J.f6422d;
        V vCreate3 = V.create(I.b(CommonGatewayClient.HEADER_PROTOBUF), "");
        Intrinsics.checkNotNullExpressionValue(vCreate3, "create(MediaType.parse(\"…ication/x-protobuf\"), \"\")");
        return vCreate3;
    }

    public static final Q toOkHttpProtoRequest(HttpRequest httpRequest) {
        Intrinsics.checkNotNullParameter(httpRequest, "<this>");
        P p7 = new P();
        p7.j(u.Y(u.t0(httpRequest.getBaseURL(), '/') + '/' + u.t0(httpRequest.getPath(), '/'), "/"));
        String string = httpRequest.getMethod().toString();
        Object body = httpRequest.getBody();
        p7.f(string, body != null ? generateOkHttpProtobufBody(body) : null);
        p7.e(generateOkHttpHeaders(httpRequest));
        Q qB = p7.b();
        Intrinsics.checkNotNullExpressionValue(qB, "Builder()\n    .url(\"${ba…tpHeaders())\n    .build()");
        return qB;
    }

    public static final Q toOkHttpRequest(HttpRequest httpRequest) {
        Intrinsics.checkNotNullParameter(httpRequest, "<this>");
        P p7 = new P();
        p7.j(u.Y(u.t0(httpRequest.getBaseURL(), '/') + '/' + u.t0(httpRequest.getPath(), '/'), "/"));
        String string = httpRequest.getMethod().toString();
        Object body = httpRequest.getBody();
        p7.f(string, body != null ? generateOkHttpBody(body) : null);
        p7.e(generateOkHttpHeaders(httpRequest));
        Q qB = p7.b();
        Intrinsics.checkNotNullExpressionValue(qB, "Builder()\n    .url(\"${ba…tpHeaders())\n    .build()");
        return qB;
    }
}
