package com.applovin.impl;

import android.text.TextUtils;
import com.applovin.impl.C1108m0;
import com.applovin.impl.r5;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinErrorCodes;
import java.util.concurrent.TimeUnit;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes.dex */
public abstract class z5 extends w4 implements C1108m0.e {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.applovin.impl.sdk.network.a f16428g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final C1108m0.e f16429h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private r5.b f16430i;
    private l4 j;
    private l4 k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected C1108m0.b f16431l;

    public z5(com.applovin.impl.sdk.network.a aVar, com.applovin.impl.sdk.k kVar) {
        this(aVar, kVar, false);
    }

    public abstract void a(String str, int i7, String str2, Object obj);

    public abstract void a(String str, Object obj, int i7);

    @Override // java.lang.Runnable
    public void run() {
        C1108m0 c1108m0X = b().x();
        if (!b().E0() && !b().B0()) {
            com.applovin.impl.sdk.o.h("AppLovinSdk", "AppLovin SDK is disabled");
            a(this.f16428g.f(), -22, null, null);
        } else if (!StringUtils.isValidString(this.f16428g.f()) || this.f16428g.f().length() < 4) {
            if (com.applovin.impl.sdk.o.a()) {
                this.f16227c.b(this.f16226b, "Task has an invalid or null request endpoint.");
            }
            a(this.f16428g.f(), AppLovinErrorCodes.INVALID_URL, null, null);
        } else {
            if (TextUtils.isEmpty(this.f16428g.h())) {
                this.f16428g.b(this.f16428g.b() != null ? "POST" : "GET");
            }
            c1108m0X.a(this.f16428g, this.f16431l, this.f16429h);
        }
    }

    public class a implements C1108m0.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.applovin.impl.sdk.k f16432a;

        public a(com.applovin.impl.sdk.k kVar) {
            this.f16432a = kVar;
        }

        @Override // com.applovin.impl.C1108m0.e
        public void a(String str, Object obj, int i7) {
            z5.this.f16428g.a(0);
            z5.this.a(str, obj, i7);
        }

        @Override // com.applovin.impl.C1108m0.e
        public void a(String str, int i7, String str2, Object obj) {
            long millis;
            boolean z3 = false;
            boolean z7 = i7 < 200 || i7 >= 500;
            boolean z10 = i7 == 429;
            boolean z11 = i7 != -1009 || z5.this.f16428g.q();
            boolean z12 = (i7 == -900 || i7 == -1000) ? false : true;
            if (z11 && z12 && (z7 || z10 || z5.this.f16428g.p())) {
                String strA = z5.this.f16428g.a();
                if (z5.this.f16428g.j() <= 0) {
                    if (strA != null && strA.equals(z5.this.f16428g.f())) {
                        z5 z5Var = z5.this;
                        z5Var.a(z5Var.k);
                    } else {
                        z5 z5Var2 = z5.this;
                        z5Var2.a(z5Var2.j);
                    }
                    z5 z5Var3 = z5.this;
                    z5Var3.a(z5Var3.f16428g.f(), i7, str2, obj);
                    return;
                }
                com.applovin.impl.sdk.o oVar = z5.this.f16227c;
                if (com.applovin.impl.sdk.o.a()) {
                    z5 z5Var4 = z5.this;
                    com.applovin.impl.sdk.o oVar2 = z5Var4.f16227c;
                    String str3 = z5Var4.f16226b;
                    StringBuilder sbQ = AbstractC3879d.q(i7, "Unable to send request due to server failure (code ", "). ");
                    sbQ.append(z5.this.f16428g.j());
                    sbQ.append(" attempts left, retrying in ");
                    sbQ.append(TimeUnit.MILLISECONDS.toSeconds(z5.this.f16428g.k()));
                    sbQ.append(" seconds...");
                    oVar2.k(str3, sbQ.toString());
                }
                int iJ = z5.this.f16428g.j() - 1;
                z5.this.f16428g.a(iJ);
                if (iJ == 0) {
                    z5 z5Var5 = z5.this;
                    z5Var5.a(z5Var5.j);
                    if (StringUtils.isValidString(strA) && strA.length() >= 4) {
                        com.applovin.impl.sdk.o oVar3 = z5.this.f16227c;
                        if (com.applovin.impl.sdk.o.a()) {
                            z5 z5Var6 = z5.this;
                            z5Var6.f16227c.d(z5Var6.f16226b, "Switching to backup endpoint ".concat(strA));
                        }
                        z5.this.f16428g.a(strA);
                        z3 = true;
                    }
                }
                if (((Boolean) this.f16432a.a(l4.f14430Y2)).booleanValue() && z3) {
                    millis = 0;
                } else {
                    millis = z5.this.f16428g.n() ? TimeUnit.SECONDS.toMillis((long) Math.pow(2.0d, z5.this.f16428g.c())) : z5.this.f16428g.k();
                }
                r5 r5VarQ0 = this.f16432a.q0();
                z5 z5Var7 = z5.this;
                r5VarQ0.a(z5Var7, z5Var7.f16430i, millis);
                return;
            }
            z5 z5Var8 = z5.this;
            z5Var8.a(z5Var8.f16428g.f(), i7, str2, obj);
        }
    }

    public z5(com.applovin.impl.sdk.network.a aVar, com.applovin.impl.sdk.k kVar, boolean z3) {
        super("TaskRepeatRequest", kVar, z3);
        this.f16430i = r5.b.OTHER;
        if (aVar == null) {
            throw new IllegalArgumentException("No request specified");
        }
        a(aVar.f());
        this.f16428g = aVar;
        this.f16431l = new C1108m0.b();
        this.f16429h = new a(kVar);
    }

    public void b(l4 l4Var) {
        this.k = l4Var;
    }

    public void c(l4 l4Var) {
        this.j = l4Var;
    }

    public void a(r5.b bVar) {
        this.f16430i = bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(l4 l4Var) {
        if (l4Var != null) {
            b().o0().a(l4Var, l4Var.a());
        }
    }
}
