package com.facebook.login;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.fragment.app.N;
import com.facebook.EnumC2991g;
import com.facebook.internal.AbstractC3003j;
import com.facebook.internal.C3005l;
import com.facebook.internal.L;
import com.facebook.internal.T;
import com.ss.texturerender.TextureRenderKeys;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class G extends E {
    public static final Parcelable.Creator<G> CREATOR = new C3017b(9);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public T f19810e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f19811f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f19812g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final EnumC2991g f19813h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G(u loginClient) {
        super(loginClient, 1);
        Intrinsics.checkNotNullParameter(loginClient, "loginClient");
        Intrinsics.checkNotNullParameter(loginClient, "loginClient");
        this.f19812g = "web_view";
        this.f19813h = EnumC2991g.WEB_VIEW;
    }

    @Override // com.facebook.login.B
    public final void b() {
        T t10 = this.f19810e;
        if (t10 != null) {
            if (t10 != null) {
                t10.cancel();
            }
            this.f19810e = null;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.facebook.login.B
    public final String e() {
        return this.f19812g;
    }

    @Override // com.facebook.login.B
    public final int r(r request) {
        Intrinsics.checkNotNullParameter(request, "request");
        Bundle parameters = v(request);
        androidx.viewpager.widget.b bVar = new androidx.viewpager.widget.b(3, this, request);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("init", System.currentTimeMillis());
        } catch (JSONException unused) {
        }
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "e2e.toString()");
        this.f19811f = string;
        a("e2e", string);
        N context = d().e();
        if (context == null) {
            return 0;
        }
        boolean zA = L.A(context);
        Intrinsics.checkNotNullParameter(this, "this$0");
        Intrinsics.checkNotNullParameter(context, "context");
        String applicationId = request.f19885d;
        Intrinsics.checkNotNullParameter(applicationId, "applicationId");
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter("oauth", TextureRenderKeys.KEY_IS_ACTION);
        F f5 = new F();
        if (applicationId == null) {
            AbstractC3003j.j(context, "context");
            applicationId = com.facebook.v.b();
        }
        AbstractC3003j.k(applicationId, "applicationId");
        f5.f19802b = applicationId;
        f5.f19801a = context;
        f5.f19804d = parameters;
        f5.f19805e = "fbconnect://success";
        f5.f19806f = q.NATIVE_WITH_FALLBACK;
        f5.f19807g = D.FACEBOOK;
        String e2e = this.f19811f;
        if (e2e == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        }
        Intrinsics.checkNotNullParameter(e2e, "e2e");
        Intrinsics.checkNotNullParameter(e2e, "<set-?>");
        f5.j = e2e;
        f5.f19805e = zA ? "fbconnect://chrome_os_success" : "fbconnect://success";
        String authType = request.f19889h;
        Intrinsics.checkNotNullParameter(authType, "authType");
        Intrinsics.checkNotNullParameter(authType, "<set-?>");
        f5.k = authType;
        q loginBehavior = request.f19882a;
        Intrinsics.checkNotNullParameter(loginBehavior, "loginBehavior");
        f5.f19806f = loginBehavior;
        D targetApp = request.f19891l;
        Intrinsics.checkNotNullParameter(targetApp, "targetApp");
        f5.f19807g = targetApp;
        f5.f19808h = request.f19892m;
        f5.f19809i = request.f19893n;
        f5.f19803c = bVar;
        Bundle bundle = f5.f19804d;
        if (bundle == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.os.Bundle");
        }
        bundle.putString("redirect_uri", f5.f19805e);
        bundle.putString("client_id", f5.f19802b);
        String str = f5.j;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("e2e");
            throw null;
        }
        bundle.putString("e2e", str);
        bundle.putString("response_type", f5.f19807g == D.INSTAGRAM ? "token,signed_request,graph_domain,granted_scopes" : "token,signed_request,graph_domain");
        bundle.putString("return_scopes", "true");
        String str2 = f5.k;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("authType");
            throw null;
        }
        bundle.putString("auth_type", str2);
        bundle.putString("login_behavior", f5.f19806f.name());
        if (f5.f19808h) {
            bundle.putString("fx_app", f5.f19807g.f19798a);
        }
        if (f5.f19809i) {
            bundle.putString("skip_dedupe", "true");
        }
        int i7 = T.f19660m;
        N context2 = f5.f19801a;
        if (context2 == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.content.Context");
        }
        D targetApp2 = f5.f19807g;
        com.facebook.internal.N n10 = f5.f19803c;
        Intrinsics.checkNotNullParameter(context2, "context");
        Intrinsics.checkNotNullParameter(targetApp2, "targetApp");
        T.b(context2);
        this.f19810e = new T(context2, "oauth", bundle, targetApp2, n10);
        C3005l c3005l = new C3005l();
        c3005l.setRetainInstance(true);
        c3005l.f19695E = this.f19810e;
        c3005l.show(context.getSupportFragmentManager(), "FacebookDialogFragment");
        return 1;
    }

    @Override // com.facebook.login.B, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i7) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        super.writeToParcel(dest, i7);
        dest.writeString(this.f19811f);
    }

    @Override // com.facebook.login.E
    public final EnumC2991g x() {
        return this.f19813h;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G(Parcel source) {
        super(source, 1);
        Intrinsics.checkNotNullParameter(source, "source");
        this.f19812g = "web_view";
        this.f19813h = EnumC2991g.WEB_VIEW;
        this.f19811f = source.readString();
    }
}
