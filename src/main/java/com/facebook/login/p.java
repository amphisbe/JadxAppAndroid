package com.facebook.login;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.internal.AbstractC3003j;
import com.facebook.internal.EnumC3001h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class p extends E {
    public static final Parcelable.Creator<p> CREATOR = new C3017b(5);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f19873e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(u loginClient) {
        super(loginClient, 0);
        Intrinsics.checkNotNullParameter(loginClient, "loginClient");
        this.f19873e = "katana_proxy_auth";
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.facebook.login.B
    public final String e() {
        return this.f19873e;
    }

    @Override // com.facebook.login.B
    public final int r(r request) {
        boolean z3;
        p pVar = this;
        Intrinsics.checkNotNullParameter(request, "request");
        boolean z7 = com.facebook.v.f19962m && AbstractC3003j.c() != null && request.f19882a.f19880e;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("init", System.currentTimeMillis());
        } catch (JSONException unused) {
        }
        String e2e = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(e2e, "e2e.toString()");
        com.facebook.internal.G g10 = com.facebook.internal.G.f19629a;
        d().e();
        String applicationId = request.f19885d;
        Set set = request.f19883b;
        Set permissions = set;
        Iterator it = set.iterator();
        while (true) {
            if (!it.hasNext()) {
                z3 = false;
                break;
            }
            String str = (String) it.next();
            z zVar = A.f19784b;
            if (z.e(str)) {
                z3 = true;
                break;
            }
        }
        EnumC3020e enumC3020e = request.f19884c;
        if (enumC3020e == null) {
            enumC3020e = EnumC3020e.NONE;
        }
        EnumC3020e defaultAudience = enumC3020e;
        String clientState = pVar.c(request.f19886e);
        String authType = request.f19889h;
        String str2 = request.j;
        boolean z10 = request.k;
        boolean z11 = request.f19892m;
        boolean z12 = request.f19893n;
        String str3 = request.f19894o;
        EnumC3016a enumC3016a = request.f19897r;
        if (enumC3016a != null) {
            enumC3016a.name();
        }
        ArrayList<Intent> arrayList = null;
        if (!Y4.a.b(com.facebook.internal.G.class)) {
            try {
                Intrinsics.checkNotNullParameter(applicationId, "applicationId");
                Intrinsics.checkNotNullParameter(permissions, "permissions");
                Intrinsics.checkNotNullParameter(e2e, "e2e");
                Intrinsics.checkNotNullParameter(defaultAudience, "defaultAudience");
                Intrinsics.checkNotNullParameter(clientState, "clientState");
                Intrinsics.checkNotNullParameter(authType, "authType");
                ArrayList arrayList2 = com.facebook.internal.G.f19630b;
                ArrayList arrayList3 = new ArrayList();
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    String str4 = str3;
                    boolean z13 = z12;
                    boolean z14 = z11;
                    boolean z15 = z10;
                    String str5 = str2;
                    String str6 = authType;
                    String str7 = clientState;
                    EnumC3020e enumC3020e2 = defaultAudience;
                    Set set2 = permissions;
                    String str8 = applicationId;
                    Intent intentC = com.facebook.internal.G.f19629a.c((com.facebook.internal.F) it2.next(), applicationId, permissions, e2e, z3, defaultAudience, str7, str6, z7, str5, z15, D.FACEBOOK, z14, z13, str4);
                    if (intentC != null) {
                        arrayList3.add(intentC);
                    }
                    str3 = str4;
                    z12 = z13;
                    z11 = z14;
                    z10 = z15;
                    str2 = str5;
                    authType = str6;
                    clientState = str7;
                    defaultAudience = enumC3020e2;
                    permissions = set2;
                    applicationId = str8;
                }
                arrayList = arrayList3;
            } catch (Throwable th) {
                Y4.a.a(com.facebook.internal.G.class, th);
            }
            pVar = this;
        }
        pVar.a("e2e", e2e);
        int i7 = 0;
        for (Intent intent : arrayList) {
            i7++;
            EnumC3001h.Login.a();
            if (pVar.B(intent)) {
                return i7;
            }
        }
        return 0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(Parcel source) {
        super(source, 0);
        Intrinsics.checkNotNullParameter(source, "source");
        this.f19873e = "katana_proxy_auth";
    }
}
