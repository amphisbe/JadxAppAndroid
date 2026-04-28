package com.kuaishou.weapon.p0;

import android.content.Context;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class k<T> implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f21404a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public JSONObject f21405b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public j f21406c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Context f21407d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f21408e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f21409f;

    public k(Context context, String str, String str2, String str3, JSONObject jSONObject, j jVar) {
        this.f21407d = context;
        this.f21404a = str3;
        this.f21405b = jSONObject;
        this.f21406c = jVar;
        this.f21408e = str;
        this.f21409f = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            l lVarA = l.a(this.f21407d);
            m mVar = new m(this.f21404a, this.f21405b);
            mVar.a(this.f21408e);
            mVar.b(this.f21409f);
            lVarA.b(mVar, new j() { // from class: com.kuaishou.weapon.p0.k.1
                @Override // com.kuaishou.weapon.p0.j
                public void a(String str) {
                    e.c("WeaponHttpTask sendLog response: --- " + str);
                    if (k.this.f21406c != null) {
                        k.this.f21406c.a(str);
                    }
                }

                @Override // com.kuaishou.weapon.p0.j
                public void b(String str) {
                    e.c("WeaponHttpTask sendLog errorMsg: --- " + str);
                    if (k.this.f21406c != null) {
                        k.this.f21406c.b(str);
                    }
                }
            });
        } catch (Throwable unused) {
        }
    }
}
