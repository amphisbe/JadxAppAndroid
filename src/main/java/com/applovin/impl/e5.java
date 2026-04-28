package com.applovin.impl;

import android.text.TextUtils;
import com.applovin.impl.r5;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinErrorCodes;
import com.applovin.sdk.AppLovinPostbackListener;
import m.AbstractC3879d;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class e5 extends w4 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.applovin.impl.sdk.network.e f13898g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final AppLovinPostbackListener f13899h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final r5.b f13900i;

    public class a implements AppLovinPostbackListener {
        public a() {
        }

        @Override // com.applovin.sdk.AppLovinPostbackListener
        public void onPostbackFailure(String str, int i7) {
            e5.this.e();
        }

        @Override // com.applovin.sdk.AppLovinPostbackListener
        public void onPostbackSuccess(String str) {
            if (e5.this.f13899h != null) {
                e5.this.f13899h.onPostbackSuccess(e5.this.f13898g.f());
            }
        }
    }

    public e5(com.applovin.impl.sdk.network.e eVar, r5.b bVar, com.applovin.impl.sdk.k kVar, AppLovinPostbackListener appLovinPostbackListener) {
        super("TaskDispatchPostback", kVar);
        if (eVar == null) {
            throw new IllegalArgumentException("No request specified");
        }
        this.f13898g = eVar;
        this.f13899h = appLovinPostbackListener;
        this.f13900i = bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        b bVar = new b(this.f13898g, b());
        bVar.a(this.f13900i);
        b().q0().a(bVar);
    }

    @Override // java.lang.Runnable
    public void run() {
        if (StringUtils.isValidString(this.f13898g.f())) {
            if (this.f13898g.u()) {
                b().x0().a(this.f13898g, new a());
                return;
            } else {
                e();
                return;
            }
        }
        if (com.applovin.impl.sdk.o.a()) {
            this.f16227c.d(this.f16226b, "Requested URL is not valid; nothing to do...");
        }
        AppLovinPostbackListener appLovinPostbackListener = this.f13899h;
        if (appLovinPostbackListener != null) {
            appLovinPostbackListener.onPostbackFailure(this.f13898g.f(), AppLovinErrorCodes.INVALID_URL);
        }
    }

    public class b extends z5 {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final String f13902m;

        public b(com.applovin.impl.sdk.network.a aVar, com.applovin.impl.sdk.k kVar) {
            super(aVar, kVar);
            this.f13902m = e5.this.f13898g.f();
        }

        @Override // com.applovin.impl.z5, com.applovin.impl.C1108m0.e
        public void a(String str, Object obj, int i7) {
            if (obj instanceof String) {
                for (String str2 : this.f16225a.c(l4.f14528m0)) {
                    if (str2.startsWith(str2)) {
                        String str3 = (String) obj;
                        if (TextUtils.isEmpty(str3)) {
                            continue;
                        } else {
                            try {
                                JSONObject jSONObject = new JSONObject(str3);
                                AbstractC1110n0.c(jSONObject, this.f16225a);
                                AbstractC1110n0.b(jSONObject, this.f16225a);
                                AbstractC1110n0.a(jSONObject, this.f16225a);
                                break;
                            } catch (JSONException unused) {
                                continue;
                            }
                        }
                    }
                }
            }
            if (e5.this.f13899h != null) {
                e5.this.f13899h.onPostbackSuccess(this.f13902m);
            }
            if (e5.this.f13898g.t()) {
                this.f16225a.u().a(e5.this.f13898g.s(), this.f13902m, i7, obj, null, true);
            }
        }

        @Override // com.applovin.impl.z5, com.applovin.impl.C1108m0.e
        public void a(String str, int i7, String str2, Object obj) {
            if (com.applovin.impl.sdk.o.a()) {
                com.applovin.impl.sdk.o oVar = this.f16227c;
                String str3 = this.f16226b;
                StringBuilder sbQ = AbstractC3879d.q(i7, "Failed to dispatch postback. Error code: ", " URL: ");
                sbQ.append(this.f13902m);
                oVar.b(str3, sbQ.toString());
            }
            if (e5.this.f13899h != null) {
                e5.this.f13899h.onPostbackFailure(this.f13902m, i7);
            }
            if (e5.this.f13898g.t()) {
                this.f16225a.u().a(e5.this.f13898g.s(), this.f13902m, i7, obj, str2, false);
            }
        }
    }
}
