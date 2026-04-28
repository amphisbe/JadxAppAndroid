package com.facebook.login;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.EnumC2991g;
import com.facebook.internal.AbstractC3008o;
import com.facebook.internal.EnumC3001h;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class o extends E {
    public static final Parcelable.Creator<o> CREATOR = new C3017b(4);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f19871e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final EnumC2991g f19872f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(u loginClient) {
        super(loginClient, 0);
        Intrinsics.checkNotNullParameter(loginClient, "loginClient");
        this.f19871e = "instagram_login";
        this.f19872f = EnumC2991g.INSTAGRAM_APPLICATION_WEB;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.facebook.login.B
    public final String e() {
        return this.f19871e;
    }

    @Override // com.facebook.login.B
    public final int r(r request) {
        boolean z3;
        String str;
        String str2;
        o oVar;
        String str3;
        Intent intent;
        String str4;
        ResolveInfo resolveInfoResolveActivity;
        Intrinsics.checkNotNullParameter(request, "request");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("init", System.currentTimeMillis());
        } catch (JSONException unused) {
        }
        String e2e = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(e2e, "e2e.toString()");
        com.facebook.internal.G g10 = com.facebook.internal.G.f19629a;
        Context context = d().e();
        if (context == null) {
            context = com.facebook.v.a();
        }
        String applicationId = request.f19885d;
        Set set = request.f19883b;
        Set permissions = set;
        Iterator it = set.iterator();
        while (true) {
            if (!it.hasNext()) {
                z3 = false;
                break;
            }
            String str5 = (String) it.next();
            z zVar = A.f19784b;
            if (z.e(str5)) {
                z3 = true;
                break;
            }
        }
        EnumC3020e enumC3020e = request.f19884c;
        if (enumC3020e == null) {
            enumC3020e = EnumC3020e.NONE;
        }
        EnumC3020e defaultAudience = enumC3020e;
        String clientState = c(request.f19886e);
        String authType = request.f19889h;
        String str6 = request.j;
        boolean z7 = request.k;
        boolean z10 = request.f19892m;
        boolean z11 = request.f19893n;
        Intent intent2 = null;
        if (Y4.a.b(com.facebook.internal.G.class)) {
            str4 = e2e;
            intent = null;
            str3 = "e2e";
            oVar = this;
        } else {
            try {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(applicationId, "applicationId");
                Intrinsics.checkNotNullParameter(permissions, "permissions");
                Intrinsics.checkNotNullParameter(e2e, "e2e");
                Intrinsics.checkNotNullParameter(defaultAudience, "defaultAudience");
                Intrinsics.checkNotNullParameter(clientState, "clientState");
                Intrinsics.checkNotNullParameter(authType, "authType");
                str = "e2e";
            } catch (Throwable th) {
                th = th;
                str = "e2e";
            }
            try {
                str2 = e2e;
            } catch (Throwable th2) {
                th = th2;
                str2 = e2e;
                Y4.a.a(com.facebook.internal.G.class, th);
                oVar = this;
                str3 = str;
                intent = intent2;
                str4 = str2;
                oVar.a(str3, str4);
                EnumC3001h.Login.a();
                return oVar.B(intent) ? 1 : 0;
            }
            try {
                Intent intentC = com.facebook.internal.G.f19629a.c(new com.facebook.internal.F(1), applicationId, permissions, e2e, z3, defaultAudience, clientState, authType, false, str6, z7, D.INSTAGRAM, z10, z11, "");
                if (!Y4.a.b(com.facebook.internal.G.class)) {
                    try {
                        Intrinsics.checkNotNullParameter(context, "context");
                        if (intentC != null && (resolveInfoResolveActivity = context.getPackageManager().resolveActivity(intentC, 0)) != null) {
                            HashSet hashSet = AbstractC3008o.f19702a;
                            String str7 = resolveInfoResolveActivity.activityInfo.packageName;
                            Intrinsics.checkNotNullExpressionValue(str7, "resolveInfo.activityInfo.packageName");
                            if (AbstractC3008o.a(context, str7)) {
                                intent2 = intentC;
                            }
                        }
                    } catch (Throwable th3) {
                        Y4.a.a(com.facebook.internal.G.class, th3);
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                Y4.a.a(com.facebook.internal.G.class, th);
            }
            oVar = this;
            str3 = str;
            intent = intent2;
            str4 = str2;
        }
        oVar.a(str3, str4);
        EnumC3001h.Login.a();
        return oVar.B(intent) ? 1 : 0;
    }

    @Override // com.facebook.login.B, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i7) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        super.writeToParcel(dest, i7);
    }

    @Override // com.facebook.login.E
    public final EnumC2991g x() {
        return this.f19872f;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(Parcel source) {
        super(source, 0);
        Intrinsics.checkNotNullParameter(source, "source");
        this.f19871e = "instagram_login";
        this.f19872f = EnumC2991g.INSTAGRAM_APPLICATION_WEB;
    }
}
