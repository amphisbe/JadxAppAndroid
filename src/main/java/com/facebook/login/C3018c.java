package com.facebook.login;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import androidx.fragment.app.N;
import b.C0821b;
import com.facebook.CustomTabMainActivity;
import com.facebook.EnumC2991g;
import com.facebook.internal.AbstractC3003j;
import com.facebook.internal.L;
import com.google.android.gms.common.Scopes;
import com.mbridge.msdk.MBridgeConstans;
import com.ss.texturerender.TextureRenderKeys;
import com.unity3d.services.core.di.ServiceProvider;
import java.math.BigInteger;
import java.util.Random;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.login.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3018c extends E {
    public static final Parcelable.Creator<C3018c> CREATOR = new C3017b(0);
    public static boolean j;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f19818e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f19819f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f19820g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f19821h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final EnumC2991g f19822i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3018c(u loginClient) {
        super(loginClient, 1);
        Intrinsics.checkNotNullParameter(loginClient, "loginClient");
        Intrinsics.checkNotNullParameter(loginClient, "loginClient");
        this.f19821h = "custom_tab";
        this.f19822i = EnumC2991g.CHROME_CUSTOM_TAB;
        String string = new BigInteger(100, new Random()).toString(32);
        Intrinsics.checkNotNullExpressionValue(string, "BigInteger(length * 5, r).toString(32)");
        this.f19819f = string;
        j = false;
        this.f19820g = AbstractC3003j.e(super.f());
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.facebook.login.B
    public final String e() {
        return this.f19821h;
    }

    @Override // com.facebook.login.B
    public final String f() {
        return this.f19820g;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00d6  */
    @Override // com.facebook.login.E, com.facebook.login.B
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean h(int r7, int r8, android.content.Intent r9) {
        /*
            Method dump skipped, instruction units count: 277
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.login.C3018c.h(int, int, android.content.Intent):boolean");
    }

    @Override // com.facebook.login.B
    public final void j(JSONObject param) throws JSONException {
        Intrinsics.checkNotNullParameter(param, "param");
        param.put("7_challenge", this.f19819f);
    }

    @Override // com.facebook.login.B
    public final int r(r request) {
        o.n nVar;
        Uri url;
        o.n nVar2;
        String str = this.f19820g;
        Intrinsics.checkNotNullParameter(request, "request");
        u uVarD = d();
        if (str.length() == 0) {
            return 0;
        }
        Bundle parameters = v(request);
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        Intrinsics.checkNotNullParameter(request, "request");
        parameters.putString("redirect_uri", str);
        boolean zA = request.a();
        String str2 = request.f19885d;
        if (zA) {
            parameters.putString(MBridgeConstans.APP_ID, str2);
        } else {
            parameters.putString("client_id", str2);
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("init", System.currentTimeMillis());
        } catch (JSONException unused) {
        }
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "e2e.toString()");
        parameters.putString("e2e", string);
        if (request.a()) {
            parameters.putString("response_type", "token,signed_request,graph_domain,granted_scopes");
        } else {
            if (request.f19883b.contains(Scopes.OPEN_ID)) {
                parameters.putString("nonce", request.f19894o);
            }
            parameters.putString("response_type", "id_token,token,signed_request,graph_domain");
        }
        parameters.putString("code_challenge", request.f19896q);
        EnumC3016a enumC3016a = request.f19897r;
        parameters.putString("code_challenge_method", enumC3016a == null ? null : enumC3016a.name());
        parameters.putString("return_scopes", "true");
        parameters.putString("auth_type", request.f19889h);
        parameters.putString("login_behavior", request.f19882a.name());
        com.facebook.v vVar = com.facebook.v.f19952a;
        parameters.putString(ServiceProvider.NAMED_SDK, Intrinsics.stringPlus("android-", "17.0.1"));
        parameters.putString("sso", "chrome_custom_tab");
        parameters.putString("cct_prefetching", com.facebook.v.f19961l ? "1" : "0");
        boolean z3 = request.f19892m;
        D d9 = request.f19891l;
        if (z3) {
            parameters.putString("fx_app", d9.f19798a);
        }
        if (request.f19893n) {
            parameters.putString("skip_dedupe", "true");
        }
        String str3 = request.j;
        if (str3 != null) {
            parameters.putString("messenger_page_id", str3);
            parameters.putString("reset_messenger_state", request.k ? "1" : "0");
        }
        if (j) {
            parameters.putString("cct_over_app_switch", "1");
        }
        if (com.facebook.v.f19961l) {
            if (request.a()) {
                o.n nVar3 = C3019d.f19823b;
                Intrinsics.checkNotNullParameter("oauth", TextureRenderKeys.KEY_IS_ACTION);
                if (Intrinsics.areEqual("oauth", "oauth")) {
                    url = L.b(L.s(), "oauth/authorize", parameters);
                } else {
                    url = L.b(L.s(), com.facebook.v.d() + "/dialog/oauth", parameters);
                }
                Intrinsics.checkNotNullParameter(url, "url");
                ReentrantLock reentrantLock = C3019d.f19825d;
                reentrantLock.lock();
                if (C3019d.f19824c == null && (nVar2 = C3019d.f19823b) != null) {
                    C3019d.f19824c = nVar2.c(null);
                }
                reentrantLock.unlock();
                reentrantLock.lock();
                o.r rVar = C3019d.f19824c;
                if (rVar != null) {
                    try {
                        ((C0821b) rVar.f35262b).c(rVar.f35263c, url, rVar.a(null), null);
                    } catch (RemoteException unused2) {
                    }
                }
                reentrantLock.unlock();
            } else {
                o.n nVar4 = C3019d.f19823b;
                Intrinsics.checkNotNullParameter("oauth", TextureRenderKeys.KEY_IS_ACTION);
                Uri url2 = L.b(L.q(), com.facebook.v.d() + "/dialog/oauth", parameters);
                Intrinsics.checkNotNullParameter(url2, "url");
                ReentrantLock reentrantLock2 = C3019d.f19825d;
                reentrantLock2.lock();
                if (C3019d.f19824c == null && (nVar = C3019d.f19823b) != null) {
                    C3019d.f19824c = nVar.c(null);
                }
                reentrantLock2.unlock();
                reentrantLock2.lock();
                o.r rVar2 = C3019d.f19824c;
                if (rVar2 != null) {
                    try {
                        ((C0821b) rVar2.f35262b).c(rVar2.f35263c, url2, rVar2.a(null), null);
                    } catch (RemoteException unused3) {
                    }
                }
                reentrantLock2.unlock();
            }
        }
        N nE = uVarD.e();
        if (nE == null) {
            return 0;
        }
        Intent intent = new Intent(nE, (Class<?>) CustomTabMainActivity.class);
        intent.putExtra(CustomTabMainActivity.f19398c, "oauth");
        intent.putExtra(CustomTabMainActivity.f19399d, parameters);
        String str4 = CustomTabMainActivity.f19400e;
        String strC = this.f19818e;
        if (strC == null) {
            strC = AbstractC3003j.c();
            this.f19818e = strC;
        }
        intent.putExtra(str4, strC);
        intent.putExtra(CustomTabMainActivity.f19402g, d9.f19798a);
        v vVar2 = uVarD.f19913c;
        if (vVar2 != null) {
            vVar2.startActivityForResult(intent, 1);
        }
        return 1;
    }

    @Override // com.facebook.login.B, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i7) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        super.writeToParcel(dest, i7);
        dest.writeString(this.f19819f);
    }

    @Override // com.facebook.login.E
    public final EnumC2991g x() {
        return this.f19822i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3018c(Parcel source) {
        super(source, 1);
        Intrinsics.checkNotNullParameter(source, "source");
        this.f19821h = "custom_tab";
        this.f19822i = EnumC2991g.CHROME_CUSTOM_TAB;
        this.f19819f = source.readString();
        this.f19820g = AbstractC3003j.e(super.f());
    }
}
