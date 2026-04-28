package com.bytedance.bdtracker;

import android.net.Uri;
import com.bytedance.applog.InitConfig;
import com.bytedance.applog.network.INetworkClient;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import mb.AbstractC3930a;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d f17877a;

    public q(d appLogInstance) {
        Intrinsics.checkParameterIsNotNull(appLogInstance, "appLogInstance");
        this.f17877a = appLogInstance;
    }

    public final String a(String str, JSONObject jSONObject) {
        Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            String strOptString = jSONObject.optString(next);
            if (strOptString != null && strOptString.length() != 0) {
                builderBuildUpon.appendQueryParameter(next, jSONObject.optString(next));
            }
        }
        return builderBuildUpon.build().toString();
    }

    public final HashMap<String, String> a() {
        Map<String, String> httpHeaders;
        HashMap map = new HashMap(2);
        InitConfig initConfig = this.f17877a.getInitConfig();
        if (initConfig != null && (httpHeaders = initConfig.getHttpHeaders()) != null && !httpHeaders.isEmpty()) {
            map.putAll(httpHeaders);
        }
        return o4.a((HashMap<String, String>) map, this.f17877a);
    }

    public final m<k> a(String uri, l queryParam) {
        Intrinsics.checkParameterIsNotNull(uri, "uri");
        Intrinsics.checkParameterIsNotNull(queryParam, "queryParam");
        try {
            INetworkClient netClient = this.f17877a.getNetClient();
            o3 o3Var = this.f17877a.k;
            Intrinsics.checkExpressionValueIsNotNull(o3Var, "appLogInstance.api");
            byte[] bArrExecute = netClient.execute((byte) 0, o3Var.f17849c.a(a(uri, queryParam.a())), null, a(), (byte) 0, true, 60000);
            Intrinsics.checkExpressionValueIsNotNull(bArrExecute, "appLogInstance.netClient…TIMEOUT\n                )");
            return m.f17752c.a(new String(bArrExecute, AbstractC3930a.f34522a), k.class);
        } catch (Throwable unused) {
            return null;
        }
    }

    public final m<n> a(String uri, o request, l queryParam) {
        Intrinsics.checkParameterIsNotNull(uri, "uri");
        Intrinsics.checkParameterIsNotNull(request, "request");
        Intrinsics.checkParameterIsNotNull(queryParam, "queryParam");
        try {
            INetworkClient netClient = this.f17877a.getNetClient();
            o3 o3Var = this.f17877a.k;
            Intrinsics.checkExpressionValueIsNotNull(o3Var, "appLogInstance.api");
            byte[] bArrExecute = netClient.execute((byte) 1, o3Var.f17849c.a(a(uri, queryParam.a())), request.a(), a(), (byte) 0, true, 60000);
            Intrinsics.checkExpressionValueIsNotNull(bArrExecute, "appLogInstance.netClient…OUT\n                    )");
            return m.f17752c.a(new String(bArrExecute, AbstractC3930a.f34522a), n.class);
        } catch (Throwable th) {
            return m.f17752c.a(th);
        }
    }
}
