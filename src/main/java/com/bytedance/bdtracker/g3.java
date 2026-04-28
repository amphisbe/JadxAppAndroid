package com.bytedance.bdtracker;

import android.os.Handler;
import android.os.Looper;
import com.bytedance.applog.UriConfig;
import com.bytedance.applog.log.IAppLogLogger;
import com.bytedance.applog.oneid.IDBindCallback;
import com.bytedance.applog.oneid.IDBindResult;
import com.bytedance.bdtracker.l0;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.bytedance.vodsetting.Module;
import com.ss.texturerender.TextureRenderKeys;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J+\u0010\f\u001a\u00020\u000b2\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rJ%\u0010\u0011\u001a\u00020\u000b*\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0015\u001a\u00020\u000b*\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0019\u001a\n \u0018*\u0004\u0018\u00010\u00170\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001c\u0010\u001f\u001a\n \u0018*\u0004\u0018\u00010\u001e0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\"\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lcom/bytedance/applog/oneid/OneIDManager;", "", "Lcom/bytedance/applog/engine/Engine;", "engine", "<init>", "(Lcom/bytedance/applog/engine/Engine;)V", "", "", "identities", "Lcom/bytedance/applog/oneid/IDBindCallback;", TextureRenderKeys.KEY_IS_CALLBACK, "LJ9/A;", "bind", "(Ljava/util/Map;Lcom/bytedance/applog/oneid/IDBindCallback;)V", "", Module.ResponseKey.Code, PglCryptUtils.KEY_MESSAGE, "reportFail", "(Lcom/bytedance/applog/oneid/IDBindCallback;ILjava/lang/String;)V", "Lcom/bytedance/applog/oneid/IDBindResult;", "result", "reportSuccess", "(Lcom/bytedance/applog/oneid/IDBindCallback;Lcom/bytedance/applog/oneid/IDBindResult;)V", "Lcom/bytedance/applog/AppLogInstance;", "kotlin.jvm.PlatformType", "appLogInstance", "Lcom/bytedance/applog/AppLogInstance;", "Lcom/bytedance/applog/engine/Engine;", "getEngine", "()Lcom/bytedance/applog/engine/Engine;", "Lcom/bytedance/applog/log/IAppLogLogger;", "logger", "Lcom/bytedance/applog/log/IAppLogLogger;", "Landroid/os/Handler;", "mainHandler", "Landroid/os/Handler;", "agent_liteGlobalRelease"}, k = 1, mv = {1, 4, 0})
public final class g3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f17570a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f17571b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final IAppLogLogger f17572c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e0 f17573d;

    public static final class a implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Map f17575b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ IDBindCallback f17576c;

        public a(Map map, IDBindCallback iDBindCallback) {
            this.f17575b = map;
            this.f17576c = iDBindCallback;
        }

        @Override // java.lang.Runnable
        public final void run() throws JSONException {
            JSONObject jSONObjectA;
            String str;
            JSONObject jSONObject = new JSONObject();
            s1 s1Var = g3.this.f17573d.f17529i;
            Intrinsics.checkExpressionValueIsNotNull(s1Var, "engine.dm");
            l0.b.a(jSONObject, s1Var.e());
            g3.this.f17572c.debug(15, "BindID identities: {}", this.f17575b);
            Map map = this.f17575b;
            JSONObject jSONObject2 = new JSONObject();
            for (Map.Entry entry : map.entrySet()) {
                jSONObject2.put((String) entry.getKey(), entry.getValue());
            }
            jSONObject.put("identities", jSONObject2);
            JSONObject jSONObjectB = o3.b(jSONObject);
            UriConfig uriConfigE = g3.this.f17573d.e();
            Intrinsics.checkExpressionValueIsNotNull(uriConfigE, "engine.uriConfig");
            String iDBindUri = uriConfigE.getIDBindUri();
            if (iDBindUri != null) {
                d appLogInstance = g3.this.f17570a;
                Intrinsics.checkExpressionValueIsNotNull(appLogInstance, "appLogInstance");
                o3 o3Var = appLogInstance.k;
                o3Var.f17848b.f17455D.debug(11, "Start to bind id to uri:{} with request:{}...", iDBindUri, jSONObjectB);
                try {
                    str = new String(o3Var.f17848b.getNetClient().execute((byte) 1, o3Var.f17849c.a(iDBindUri), jSONObjectB, o3Var.a(), (byte) 0, true, 60000));
                    try {
                        o3Var.f17848b.f17455D.debug(11, "bindId success: {}", str);
                    } catch (Exception e2) {
                        e = e2;
                        o3Var.f17848b.f17455D.error(11, "bindId error", e, new Object[0]);
                    }
                } catch (Exception e10) {
                    e = e10;
                    str = null;
                }
                jSONObjectA = o3Var.a(str);
            } else {
                jSONObjectA = null;
            }
            if (jSONObjectA == null) {
                String strL = Z1.a.l("BindID http request error, url=", iDBindUri);
                g3.this.f17572c.warn(15, strL, new Object[0]);
                IDBindCallback iDBindCallback = this.f17576c;
                if (iDBindCallback != null) {
                    g3.this.f17571b.post(new h3(iDBindCallback, -2, strL));
                    return;
                }
                return;
            }
            int iOptInt = jSONObjectA.optInt("status_code");
            if (iOptInt != 200) {
                String strOptString = jSONObjectA.optString("status_message");
                g3.this.f17572c.warn(15, strOptString, new Object[0]);
                IDBindCallback iDBindCallback2 = this.f17576c;
                if (iDBindCallback2 != null) {
                    g3.this.f17571b.post(new h3(iDBindCallback2, iOptInt, strOptString));
                    return;
                }
                return;
            }
            JSONObject jSONObjectOptJSONObject = jSONObjectA.optJSONObject("data");
            IDBindResult iDBindResult = new IDBindResult(jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("ssid") : null, jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("failed_id_list") : null);
            g3.this.f17572c.debug(15, "BindID reportSuccess, result: {}", iDBindResult);
            IDBindCallback iDBindCallback3 = this.f17576c;
            if (iDBindCallback3 != null) {
                g3.this.f17571b.post(new i3(iDBindCallback3, iDBindResult));
            }
        }
    }

    public g3(e0 engine) {
        Intrinsics.checkParameterIsNotNull(engine, "engine");
        this.f17573d = engine;
        this.f17570a = engine.f17524d;
        this.f17571b = new Handler(Looper.getMainLooper());
        d dVar = engine.f17524d;
        Intrinsics.checkExpressionValueIsNotNull(dVar, "engine.appLog");
        this.f17572c = dVar.f17455D;
    }

    public final void a(Map<String, String> identities, IDBindCallback iDBindCallback) {
        Intrinsics.checkParameterIsNotNull(identities, "identities");
        x.f18048a.submit(new a(identities, iDBindCallback));
    }
}
