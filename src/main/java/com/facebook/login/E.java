package com.facebook.login;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.os.Parcel;
import android.text.TextUtils;
import android.webkit.CookieSyncManager;
import com.bytedance.vodsetting.Module;
import com.facebook.C1135a;
import com.facebook.EnumC2991g;
import com.facebook.internal.L;
import com.ss.ttvideoengine.selector.strategy.GearStrategy;
import f.AbstractC3412c;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public abstract class E extends B {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f19799c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f19800d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E(Parcel source, int i7) {
        super(source);
        this.f19799c = i7;
        switch (i7) {
            case 1:
                Intrinsics.checkNotNullParameter(source, "source");
                super(source);
                break;
            default:
                Intrinsics.checkNotNullParameter(source, "source");
                this.f19800d = EnumC2991g.FACEBOOK_APPLICATION_WEB;
                break;
        }
    }

    public void A(r request, Bundle bundle, com.facebook.p pVar) {
        t tVar;
        Intrinsics.checkNotNullParameter(request, "request");
        u uVarD = d();
        String strValueOf = null;
        this.f19800d = null;
        s sVar = s.ERROR;
        if (bundle != null) {
            if (bundle.containsKey("e2e")) {
                this.f19800d = bundle.getString("e2e");
            }
            try {
                C1135a c1135aG = com.facebook.appevents.g.g(request.f19883b, bundle, x(), request.f19885d);
                tVar = new t(uVarD.f19917g, s.SUCCESS, c1135aG, com.facebook.appevents.g.i(bundle, request.f19894o), null, null);
                if (uVarD.e() != null) {
                    try {
                        CookieSyncManager.createInstance(uVarD.e()).sync();
                    } catch (Exception unused) {
                    }
                    if (c1135aG != null) {
                        String str = c1135aG.f19460e;
                        Context contextE = d().e();
                        if (contextE == null) {
                            contextE = com.facebook.v.a();
                        }
                        contextE.getSharedPreferences("com.facebook.login.AuthorizationClient.WebViewAuthHandler.TOKEN_STORE_KEY", 0).edit().putString("TOKEN", str).apply();
                    }
                }
            } catch (com.facebook.p e2) {
                r rVar = uVarD.f19917g;
                String message = e2.getMessage();
                ArrayList arrayList = new ArrayList();
                if (message != null) {
                    arrayList.add(message);
                }
                tVar = new t(rVar, sVar, null, TextUtils.join(": ", arrayList), null);
            }
        } else if (pVar instanceof com.facebook.r) {
            tVar = new t(uVarD.f19917g, s.CANCEL, null, "User canceled log in.", null);
        } else {
            this.f19800d = null;
            String message2 = pVar == null ? null : pVar.getMessage();
            if (pVar instanceof com.facebook.x) {
                com.facebook.t tVar2 = ((com.facebook.x) pVar).f19969a;
                strValueOf = String.valueOf(tVar2.f19943b);
                message2 = tVar2.toString();
            }
            String str2 = strValueOf;
            r rVar2 = uVarD.f19917g;
            ArrayList arrayList2 = new ArrayList();
            if (message2 != null) {
                arrayList2.add(message2);
            }
            tVar = new t(rVar2, sVar, null, TextUtils.join(": ", arrayList2), str2);
        }
        if (!L.D((String) this.f19800d)) {
            g((String) this.f19800d);
        }
        uVarD.d(tVar);
    }

    public boolean B(Intent intent) {
        if (intent != null) {
            List<ResolveInfo> listQueryIntentActivities = com.facebook.v.a().getPackageManager().queryIntentActivities(intent, 65536);
            Intrinsics.checkNotNullExpressionValue(listQueryIntentActivities, "FacebookSdk.getApplicationContext()\n            .packageManager\n            .queryIntentActivities(intent, PackageManager.MATCH_DEFAULT_ONLY)");
            if (!listQueryIntentActivities.isEmpty()) {
                v vVar = d().f19913c;
                J9.A a3 = null;
                if (vVar == null) {
                    vVar = null;
                }
                if (vVar != null) {
                    AbstractC3412c abstractC3412c = vVar.H;
                    if (abstractC3412c == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("launcher");
                        throw null;
                    }
                    abstractC3412c.a(intent);
                    a3 = J9.A.f4453a;
                }
                return a3 != null;
            }
        }
        return false;
    }

    @Override // com.facebook.login.B
    public boolean h(int i7, int i9, Intent data) {
        Object obj;
        switch (this.f19799c) {
            case 0:
                r rVar = d().f19917g;
                s sVar = s.CANCEL;
                if (data == null) {
                    t(new t(rVar, sVar, null, "Operation canceled", null));
                } else {
                    s sVar2 = s.ERROR;
                    if (i9 == 0) {
                        Intrinsics.checkNotNullParameter(data, "data");
                        Bundle extras = data.getExtras();
                        String string = extras == null ? null : extras.getString("error");
                        if (string == null) {
                            string = extras == null ? null : extras.getString("error_type");
                        }
                        String string2 = (extras == null || (obj = extras.get(GearStrategy.GEAR_STRATEGY_KEY_ERROR_CODE)) == null) ? null : obj.toString();
                        if (Intrinsics.areEqual("CONNECTION_FAILURE", string2)) {
                            String string3 = extras == null ? null : extras.getString("error_message");
                            if (string3 != null) {
                                string = string3;
                            } else if (extras != null) {
                                string = extras.getString("error_description");
                            }
                            ArrayList arrayList = new ArrayList();
                            if (string != null) {
                                arrayList.add(string);
                            }
                            if (string != null) {
                                arrayList.add(string);
                            }
                            t(new t(rVar, sVar2, null, TextUtils.join(": ", arrayList), string2));
                        } else {
                            t(new t(rVar, sVar, null, string, null));
                        }
                    } else if (i9 != -1) {
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add("Unexpected resultCode from authorization.");
                        t(new t(rVar, sVar2, null, TextUtils.join(": ", arrayList2), null));
                    } else {
                        Bundle extras2 = data.getExtras();
                        if (extras2 == null) {
                            ArrayList arrayList3 = new ArrayList();
                            arrayList3.add("Unexpected null from returned authorization data.");
                            t(new t(rVar, sVar2, null, TextUtils.join(": ", arrayList3), null));
                        } else {
                            String string4 = extras2.getString("error");
                            if (string4 == null) {
                                string4 = extras2.getString("error_type");
                            }
                            Object obj2 = extras2.get(GearStrategy.GEAR_STRATEGY_KEY_ERROR_CODE);
                            string = obj2 != null ? obj2.toString() : null;
                            String string5 = extras2.getString("error_message");
                            if (string5 == null) {
                                string5 = extras2.getString("error_description");
                            }
                            String string6 = extras2.getString("e2e");
                            if (!L.D(string6)) {
                                g(string6);
                            }
                            if (string4 != null || string != null || string5 != null || rVar == null) {
                                y(rVar, string4, string5, string);
                            } else if (!extras2.containsKey(Module.ResponseKey.Code) || L.D(extras2.getString(Module.ResponseKey.Code))) {
                                z(rVar, extras2);
                            } else {
                                com.facebook.v.c().execute(new F0.F(26, this, rVar, extras2));
                            }
                        }
                    }
                }
                return true;
            default:
                return super.h(i7, i9, data);
        }
    }

    public void t(t tVar) {
        if (tVar != null) {
            d().d(tVar);
        } else {
            d().j();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.os.Bundle v(com.facebook.login.r r8) {
        /*
            r7 = this;
            java.lang.String r0 = "request"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.util.Set r1 = r8.f19883b
            java.util.Collection r1 = (java.util.Collection) r1
            if (r1 == 0) goto L29
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L17
            goto L29
        L17:
            java.util.Set r1 = r8.f19883b
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.lang.String r2 = ","
            java.lang.String r1 = android.text.TextUtils.join(r2, r1)
            java.lang.String r2 = "scope"
            r0.putString(r2, r1)
            r7.a(r2, r1)
        L29:
            com.facebook.login.e r1 = r8.f19884c
            if (r1 != 0) goto L2f
            com.facebook.login.e r1 = com.facebook.login.EnumC3020e.NONE
        L2f:
            java.lang.String r2 = "default_audience"
            java.lang.String r1 = r1.f19829a
            r0.putString(r2, r1)
            java.lang.String r8 = r8.f19886e
            java.lang.String r8 = r7.c(r8)
            java.lang.String r1 = "state"
            r0.putString(r1, r8)
            java.util.Date r8 = com.facebook.C1135a.f19453l
            com.facebook.a r8 = android.support.v4.media.session.a.u()
            if (r8 != 0) goto L4b
            r8 = 0
            goto L4d
        L4b:
            java.lang.String r8 = r8.f19460e
        L4d:
            java.lang.String r1 = "0"
            java.lang.String r2 = "1"
            java.lang.String r3 = "access_token"
            if (r8 == 0) goto L7f
            com.facebook.login.u r4 = r7.d()
            androidx.fragment.app.N r4 = r4.e()
            if (r4 != 0) goto L63
            android.content.Context r4 = com.facebook.v.a()
        L63:
            java.lang.String r5 = "com.facebook.login.AuthorizationClient.WebViewAuthHandler.TOKEN_STORE_KEY"
            r6 = 0
            android.content.SharedPreferences r4 = r4.getSharedPreferences(r5, r6)
            java.lang.String r5 = "TOKEN"
            java.lang.String r6 = ""
            java.lang.String r4 = r4.getString(r5, r6)
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r4)
            if (r4 == 0) goto L7f
            r0.putString(r3, r8)
            r7.a(r3, r2)
            goto L90
        L7f:
            com.facebook.login.u r8 = r7.d()
            androidx.fragment.app.N r8 = r8.e()
            if (r8 != 0) goto L8a
            goto L8d
        L8a:
            com.facebook.internal.L.d(r8)
        L8d:
            r7.a(r3, r1)
        L90:
            long r3 = java.lang.System.currentTimeMillis()
            java.lang.String r8 = java.lang.String.valueOf(r3)
            java.lang.String r3 = "cbt"
            r0.putString(r3, r8)
            com.facebook.v r8 = com.facebook.v.f19952a
            boolean r8 = com.facebook.L.c()
            if (r8 == 0) goto La6
            r1 = r2
        La6:
            java.lang.String r8 = "ies"
            r0.putString(r8, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.login.E.v(com.facebook.login.r):android.os.Bundle");
    }

    public EnumC2991g x() {
        return (EnumC2991g) this.f19800d;
    }

    public void y(r rVar, String str, String str2, String str3) {
        if (str != null && Intrinsics.areEqual(str, "logged_out")) {
            C3018c.j = true;
            t(null);
            return;
        }
        if (K9.t.v0(K9.p.f0("service_disabled", "AndroidAuthKillSwitchException"), str)) {
            t(null);
            return;
        }
        if (K9.t.v0(K9.p.f0("access_denied", "OAuthAccessDeniedException"), str)) {
            t(new t(rVar, s.CANCEL, null, null, null));
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (str != null) {
            arrayList.add(str);
        }
        if (str2 != null) {
            arrayList.add(str2);
        }
        t(new t(rVar, s.ERROR, null, TextUtils.join(": ", arrayList), str3));
    }

    public void z(r request, Bundle extras) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(extras, "extras");
        try {
            t(new t(request, s.SUCCESS, com.facebook.appevents.g.g(request.f19883b, extras, x(), request.f19885d), com.facebook.appevents.g.i(extras, request.f19894o), null, null));
        } catch (com.facebook.p e2) {
            String message = e2.getMessage();
            ArrayList arrayList = new ArrayList();
            if (message != null) {
                arrayList.add(message);
            }
            t(new t(request, s.ERROR, null, TextUtils.join(": ", arrayList), null));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E(u loginClient, int i7) {
        super(loginClient);
        this.f19799c = i7;
        switch (i7) {
            case 1:
                super(loginClient);
                break;
            default:
                Intrinsics.checkNotNullParameter(loginClient, "loginClient");
                this.f19800d = EnumC2991g.FACEBOOK_APPLICATION_WEB;
                break;
        }
    }
}
