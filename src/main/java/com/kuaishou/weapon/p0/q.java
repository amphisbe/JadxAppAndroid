package com.kuaishou.weapon.p0;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.kuaishou.weapon.p0.jni.Engine;
import java.io.File;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes3.dex */
public class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f21440a = 3;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static q f21441b = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f21442g = "1";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile boolean f21443c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public dn f21444d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Context f21445e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public t f21446f;

    public q(Context context) {
        this.f21445e = context;
        this.f21444d = dn.a(context);
        this.f21446f = t.a(context);
    }

    public static void d() {
        try {
            dn dnVarA = dn.a();
            if (dnVarA != null) {
                dnVarA.b("W_S_V", "1");
            }
        } catch (Exception unused) {
        }
    }

    public void c() {
        for (s sVar : this.f21446f.a()) {
            r rVarA = r.a();
            if ((rVarA != null ? rVarA.d(sVar.f21462c) : null) == null) {
                a(sVar.f21460a, sVar.f21463d, (PackageInfo) null);
            }
        }
    }

    public static synchronized q a(Context context) {
        try {
            if (f21441b == null) {
                f21441b = new q(context);
            }
        } catch (Exception unused) {
            return null;
        } catch (Throwable th) {
            throw th;
        }
        return f21441b;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public synchronized void b() {
        String canonicalPath;
        try {
            if (this.f21443c) {
                return;
            }
            this.f21443c = true;
            for (s sVar : this.f21446f.a()) {
                try {
                    canonicalPath = this.f21445e.getFilesDir().getCanonicalPath();
                } catch (Throwable unused) {
                    canonicalPath = null;
                }
                if (canonicalPath != null) {
                    sVar.f21470m = canonicalPath + bg.j + sVar.f21460a;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(sVar.f21470m);
                    sb2.append("/lib");
                    dl.c(sb2.toString());
                    dl.c(sVar.f21470m);
                }
            }
            this.f21446f.b();
            if (this.f21444d.b(dn.f21375d)) {
                this.f21446f.c();
            } else {
                this.f21444d.a(dn.f21375d, Boolean.TRUE, true);
            }
            n.a().a(new u(this.f21445e, 1, false));
        } catch (Throwable unused2) {
        }
    }

    public void a() {
        d();
        Engine.getInstance(this.f21445e);
        WeaponHI.iD();
    }

    public void b(String str) {
        r rVarA;
        try {
            if (TextUtils.isEmpty(str) || (rVarA = r.a()) == null) {
                return;
            }
            rVarA.b(str);
        } catch (Throwable unused) {
        }
    }

    public void a(final String str) {
        try {
            n.a().a(new Runnable() { // from class: com.kuaishou.weapon.p0.q.1
                @Override // java.lang.Runnable
                public void run() {
                    final r rVarA;
                    try {
                        if (TextUtils.isEmpty(str) || (rVarA = r.a(q.this.f21445e.getApplicationContext(), true)) == null) {
                            return;
                        }
                        final s sVarD = rVarA.d(str);
                        if (sVarD == null) {
                            s sVarB = q.this.f21446f.b(str);
                            if (sVarB != null) {
                                q.this.a(str, sVarB.f21464e);
                                return;
                            }
                            return;
                        }
                        new Timer().schedule(new TimerTask() { // from class: com.kuaishou.weapon.p0.q.1.1
                            @Override // java.util.TimerTask, java.lang.Runnable
                            public void run() {
                                rVarA.b(str);
                                q.this.f21446f.a(str);
                                File file = new File(sVarD.f21464e);
                                if (file.exists()) {
                                    file.delete();
                                }
                            }
                        }, TTAdConstant.AD_MAX_EVENT_TIME);
                        rVarA.b(str);
                        q.this.f21446f.a(str);
                        File file = new File(sVarD.f21464e);
                        if (file.exists()) {
                            file.delete();
                        }
                    } catch (Throwable unused) {
                    }
                }
            });
        } catch (Throwable unused) {
        }
    }

    public void a(String str, String str2) {
        this.f21446f.a(str);
        File file = new File(str2);
        if (file.exists()) {
            file.delete();
        }
    }

    public synchronized boolean a(int i7, String str, PackageInfo packageInfo) {
        return a(i7, str, null, false, packageInfo);
    }

    private synchronized boolean a(int i7, String str, String str2, boolean z3, PackageInfo packageInfo) {
        if (z3) {
            if (this.f21446f.c(i7) != 1) {
                return false;
            }
        }
        s sVarA = this.f21446f.a(i7);
        if (sVarA == null) {
            this.f21446f.b(i7, -1);
            return false;
        }
        if (!dl.a(new File(sVarA.f21464e))) {
            this.f21446f.b(i7, -1);
            return false;
        }
        if (packageInfo != null) {
            sVarA.f21475r = packageInfo;
        }
        r rVarA = r.a(this.f21445e.getApplicationContext(), true);
        if (!rVarA.a(sVarA, false)) {
            this.f21446f.b(i7, -1);
            rVarA.a(sVarA.f21464e);
            return false;
        }
        s sVarC = rVarA.c(sVarA.f21464e);
        sVarC.f21461b = 1;
        sVarC.f21473p = 1;
        this.f21446f.a(sVarC);
        return true;
    }

    public boolean a(s sVar, String str, String str2) {
        r rVarA;
        if (sVar == null) {
            return false;
        }
        File file = new File(sVar.f21464e);
        if (!dl.a(file)) {
            return false;
        }
        try {
            if (!this.f21446f.b(sVar.f21460a)) {
                this.f21446f.a(sVar);
            }
            rVarA = r.a(this.f21445e.getApplicationContext(), true);
            this.f21446f.a(sVar.f21460a, 1);
            b(sVar.f21462c);
        } catch (Throwable unused) {
        }
        if (!rVarA.a(sVar, true)) {
            file.delete();
            a(sVar.f21460a, sVar.f21463d, null, true, null);
            this.f21446f.a(sVar.f21460a, 0);
            return false;
        }
        sVar = rVarA.c(sVar.f21464e);
        if (sVar == null) {
            this.f21446f.a(sVar.f21460a, 0);
            return false;
        }
        try {
            s sVarA = this.f21446f.a(sVar.f21460a);
            File file2 = (sVarA == null || sVarA.f21463d.equals(sVar.f21463d)) ? null : new File(sVarA.f21464e);
            sVar.f21461b = 1;
            sVar.f21473p = 1;
            if (this.f21446f.a(sVar) > 0 && file2 != null && file2.exists()) {
                file2.delete();
            }
            this.f21446f.a(sVar.f21460a, 0);
            return true;
        } catch (Throwable unused2) {
            return false;
        }
    }
}
