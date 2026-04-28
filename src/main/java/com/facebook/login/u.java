package com.facebook.login;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.fragment.app.N;
import com.facebook.CustomTabMainActivity;
import com.facebook.internal.L;
import com.formal.shortsky.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class u implements Parcelable {
    public static final Parcelable.Creator<u> CREATOR = new C3017b(6);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public B[] f19911a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f19912b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public v f19913c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public F0.r f19914d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Z6.a f19915e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f19916f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public r f19917g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Map f19918h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public LinkedHashMap f19919i;
    public w j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f19920l;

    public final void a(String str, String str2, boolean z3) {
        Map map = this.f19918h;
        if (map == null) {
            map = new HashMap();
        }
        if (this.f19918h == null) {
            this.f19918h = map;
        }
        if (map.containsKey(str) && z3) {
            str2 = map.get(str) + ',' + str2;
        }
        map.put(str, str2);
    }

    public final boolean b() {
        if (this.f19916f) {
            return true;
        }
        Intrinsics.checkNotNullParameter(com.kuaishou.weapon.p0.g.f21390a, "permission");
        N nE = e();
        if ((nE == null ? -1 : nE.checkCallingOrSelfPermission(com.kuaishou.weapon.p0.g.f21390a)) == 0) {
            this.f19916f = true;
            return true;
        }
        N nE2 = e();
        String string = nE2 == null ? null : nE2.getString(R.string.com_facebook_internet_permission_error_title);
        String string2 = nE2 != null ? nE2.getString(R.string.com_facebook_internet_permission_error_message) : null;
        r rVar = this.f19917g;
        ArrayList arrayList = new ArrayList();
        if (string != null) {
            arrayList.add(string);
        }
        if (string2 != null) {
            arrayList.add(string2);
        }
        c(new t(rVar, s.ERROR, null, TextUtils.join(": ", arrayList), null));
        return false;
    }

    public final void c(t outcome) {
        Intrinsics.checkNotNullParameter(outcome, "outcome");
        B bF = f();
        if (bF != null) {
            h(bF.e(), outcome.f19903a.f19902a, outcome.f19906d, outcome.f19907e, bF.f19789a);
        }
        Map map = this.f19918h;
        if (map != null) {
            outcome.f19909g = map;
        }
        LinkedHashMap linkedHashMap = this.f19919i;
        if (linkedHashMap != null) {
            outcome.f19910h = linkedHashMap;
        }
        this.f19911a = null;
        this.f19912b = -1;
        this.f19917g = null;
        this.f19918h = null;
        this.k = 0;
        this.f19920l = 0;
        F0.r rVar = this.f19914d;
        if (rVar == null) {
            return;
        }
        v this$0 = (v) rVar.f2839b;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(outcome, "outcome");
        this$0.f19922F = null;
        int i7 = outcome.f19903a == s.CANCEL ? 0 : -1;
        Bundle bundle = new Bundle();
        bundle.putParcelable("com.facebook.LoginFragment:Result", outcome);
        Intent intent = new Intent();
        intent.putExtras(bundle);
        N activity = this$0.getActivity();
        if (!this$0.isAdded() || activity == null) {
            return;
        }
        activity.setResult(i7, intent);
        activity.finish();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0041 A[Catch: Exception -> 0x003f, TryCatch #0 {Exception -> 0x003f, blocks: (B:10:0x0024, B:12:0x002e, B:16:0x005a, B:15:0x0041), top: B:26:0x0024 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d(com.facebook.login.t r11) {
        /*
            r10 = this;
            java.lang.String r0 = "outcome"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            com.facebook.a r0 = r11.f19904b
            if (r0 == 0) goto L8c
            java.util.Date r0 = com.facebook.C1135a.f19453l
            boolean r0 = android.support.v4.media.session.a.D()
            if (r0 == 0) goto L8c
            java.lang.String r0 = "pendingResult"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            com.facebook.a r0 = r11.f19904b
            if (r0 == 0) goto L84
            com.facebook.a r1 = android.support.v4.media.session.a.u()
            com.facebook.login.s r8 = com.facebook.login.s.ERROR
            java.lang.String r9 = ": "
            if (r1 == 0) goto L41
            java.lang.String r1 = r1.f19464i     // Catch: java.lang.Exception -> L3f
            java.lang.String r0 = r0.f19464i     // Catch: java.lang.Exception -> L3f
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)     // Catch: java.lang.Exception -> L3f
            if (r0 == 0) goto L41
            com.facebook.login.r r2 = r10.f19917g     // Catch: java.lang.Exception -> L3f
            com.facebook.a r4 = r11.f19904b     // Catch: java.lang.Exception -> L3f
            com.facebook.h r5 = r11.f19905c     // Catch: java.lang.Exception -> L3f
            com.facebook.login.t r11 = new com.facebook.login.t     // Catch: java.lang.Exception -> L3f
            com.facebook.login.s r3 = com.facebook.login.s.SUCCESS     // Catch: java.lang.Exception -> L3f
            r6 = 0
            r7 = 0
            r1 = r11
            r1.<init>(r2, r3, r4, r5, r6, r7)     // Catch: java.lang.Exception -> L3f
            goto L5a
        L3f:
            r11 = move-exception
            goto L5e
        L41:
            com.facebook.login.r r3 = r10.f19917g     // Catch: java.lang.Exception -> L3f
            java.lang.String r11 = "User logged in as different Facebook user."
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch: java.lang.Exception -> L3f
            r0.<init>()     // Catch: java.lang.Exception -> L3f
            r0.add(r11)     // Catch: java.lang.Exception -> L3f
            java.lang.String r6 = android.text.TextUtils.join(r9, r0)     // Catch: java.lang.Exception -> L3f
            com.facebook.login.t r11 = new com.facebook.login.t     // Catch: java.lang.Exception -> L3f
            r5 = 0
            r7 = 0
            r2 = r11
            r4 = r8
            r2.<init>(r3, r4, r5, r6, r7)     // Catch: java.lang.Exception -> L3f
        L5a:
            r10.c(r11)     // Catch: java.lang.Exception -> L3f
            goto L8f
        L5e:
            com.facebook.login.r r3 = r10.f19917g
            java.lang.String r11 = r11.getMessage()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.lang.String r1 = "Caught exception"
            r0.add(r1)
            if (r11 == 0) goto L73
            r0.add(r11)
        L73:
            java.lang.String r6 = android.text.TextUtils.join(r9, r0)
            com.facebook.login.t r11 = new com.facebook.login.t
            r5 = 0
            r7 = 0
            r2 = r11
            r4 = r8
            r2.<init>(r3, r4, r5, r6, r7)
            r10.c(r11)
            goto L8f
        L84:
            com.facebook.p r11 = new com.facebook.p
            java.lang.String r0 = "Can't validate without a token"
            r11.<init>(r0)
            throw r11
        L8c:
            r10.c(r11)
        L8f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.login.u.d(com.facebook.login.t):void");
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final N e() {
        v vVar = this.f19913c;
        if (vVar == null) {
            return null;
        }
        return vVar.getActivity();
    }

    public final B f() {
        B[] bArr;
        int i7 = this.f19912b;
        if (i7 < 0 || (bArr = this.f19911a) == null) {
            return null;
        }
        return bArr[i7];
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x001a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.facebook.login.w g() {
        /*
            r4 = this;
            com.facebook.login.w r0 = r4.j
            if (r0 == 0) goto L22
            boolean r1 = Y4.a.b(r0)
            r2 = 0
            if (r1 == 0) goto Ld
        Lb:
            r1 = r2
            goto L15
        Ld:
            java.lang.String r1 = r0.f19926a     // Catch: java.lang.Throwable -> L10
            goto L15
        L10:
            r1 = move-exception
            Y4.a.a(r0, r1)
            goto Lb
        L15:
            com.facebook.login.r r3 = r4.f19917g
            if (r3 != 0) goto L1a
            goto L1c
        L1a:
            java.lang.String r2 = r3.f19885d
        L1c:
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto L3e
        L22:
            com.facebook.login.w r0 = new com.facebook.login.w
            androidx.fragment.app.N r1 = r4.e()
            if (r1 != 0) goto L2e
            android.content.Context r1 = com.facebook.v.a()
        L2e:
            com.facebook.login.r r2 = r4.f19917g
            if (r2 != 0) goto L37
            java.lang.String r2 = com.facebook.v.b()
            goto L39
        L37:
            java.lang.String r2 = r2.f19885d
        L39:
            r0.<init>(r1, r2)
            r4.j = r0
        L3e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.login.u.g():com.facebook.login.w");
    }

    public final void h(String str, String str2, String str3, String str4, HashMap map) {
        r rVar = this.f19917g;
        if (rVar == null) {
            g().a("fb_mobile_login_method_complete", str);
            return;
        }
        w wVarG = g();
        String str5 = rVar.f19886e;
        String str6 = rVar.f19892m ? "foa_mobile_login_method_complete" : "fb_mobile_login_method_complete";
        if (Y4.a.b(wVarG)) {
            return;
        }
        try {
            ScheduledExecutorService scheduledExecutorService = w.f19925d;
            Bundle bundleB = z.b(str5);
            bundleB.putString("2_result", str2);
            if (str3 != null) {
                bundleB.putString("5_error_message", str3);
            }
            if (str4 != null) {
                bundleB.putString("4_error_code", str4);
            }
            if (map != null && !map.isEmpty()) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : map.entrySet()) {
                    if (((String) entry.getKey()) != null) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                bundleB.putString("6_extras", new JSONObject(linkedHashMap).toString());
            }
            bundleB.putString("3_method", str);
            wVarG.f19927b.G(bundleB, str6);
        } catch (Throwable th) {
            Y4.a.a(wVarG, th);
        }
    }

    public final void i(int i7, int i9, Intent intent) {
        this.k++;
        if (this.f19917g != null) {
            if (intent != null && intent.getBooleanExtra(CustomTabMainActivity.f19404i, false)) {
                j();
                return;
            }
            B bF = f();
            if (bF != null) {
                if ((bF instanceof p) && intent == null && this.k < this.f19920l) {
                    return;
                }
                bF.h(i7, i9, intent);
            }
        }
    }

    public final void j() {
        B bF = f();
        if (bF != null) {
            h(bF.e(), "skipped", null, null, bF.f19789a);
        }
        B[] bArr = this.f19911a;
        while (bArr != null) {
            int i7 = this.f19912b;
            if (i7 >= bArr.length - 1) {
                break;
            }
            this.f19912b = i7 + 1;
            B bF2 = f();
            if (bF2 != null) {
                if (!(bF2 instanceof G) || b()) {
                    r rVar = this.f19917g;
                    if (rVar == null) {
                        continue;
                    } else {
                        int iR = bF2.r(rVar);
                        this.k = 0;
                        String str = rVar.f19886e;
                        if (iR > 0) {
                            w wVarG = g();
                            String strE = bF2.e();
                            String str2 = rVar.f19892m ? "foa_mobile_login_method_start" : "fb_mobile_login_method_start";
                            if (!Y4.a.b(wVarG)) {
                                try {
                                    ScheduledExecutorService scheduledExecutorService = w.f19925d;
                                    Bundle bundleB = z.b(str);
                                    bundleB.putString("3_method", strE);
                                    wVarG.f19927b.G(bundleB, str2);
                                } catch (Throwable th) {
                                    Y4.a.a(wVarG, th);
                                }
                            }
                            this.f19920l = iR;
                        } else {
                            w wVarG2 = g();
                            String strE2 = bF2.e();
                            String str3 = rVar.f19892m ? "foa_mobile_login_method_not_tried" : "fb_mobile_login_method_not_tried";
                            if (!Y4.a.b(wVarG2)) {
                                try {
                                    ScheduledExecutorService scheduledExecutorService2 = w.f19925d;
                                    Bundle bundleB2 = z.b(str);
                                    bundleB2.putString("3_method", strE2);
                                    wVarG2.f19927b.G(bundleB2, str3);
                                } catch (Throwable th2) {
                                    Y4.a.a(wVarG2, th2);
                                }
                            }
                            a("not_tried", bF2.e(), true);
                        }
                        if (iR > 0) {
                            return;
                        }
                    }
                } else {
                    a("no_internet_permission", "1", false);
                }
            }
        }
        r rVar2 = this.f19917g;
        if (rVar2 != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add("Login attempt failed.");
            c(new t(rVar2, s.ERROR, null, TextUtils.join(": ", arrayList), null));
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i7) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelableArray(this.f19911a, i7);
        dest.writeInt(this.f19912b);
        dest.writeParcelable(this.f19917g, i7);
        L.Q(dest, this.f19918h);
        L.Q(dest, this.f19919i);
    }
}
