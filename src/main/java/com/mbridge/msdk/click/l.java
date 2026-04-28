package com.mbridge.msdk.click;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.click.entity.JumpLoaderResult;
import com.mbridge.msdk.click.o;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.task.a;
import java.util.concurrent.Semaphore;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes3.dex */
public class l extends com.mbridge.msdk.foundation.same.task.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f24491b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f24492c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f24493d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f24494e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final CampaignEx f24495f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f24496g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f24497h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f24498i;
    private final boolean j;
    private com.mbridge.msdk.click.entity.a k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private JumpLoaderResult f24499l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private g f24500m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private k f24501n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Semaphore f24490a = new Semaphore(0);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final o.f f24502o = new a();

    public l(com.mbridge.msdk.click.entity.b bVar) {
        this.f24491b = bVar.c();
        this.f24492c = bVar.e();
        this.f24493d = bVar.b();
        this.f24494e = bVar.d();
        this.f24495f = bVar.a();
        this.f24496g = bVar.g();
        this.f24497h = bVar.i();
        this.f24498i = bVar.f();
        this.j = bVar.h();
    }

    @Override // com.mbridge.msdk.foundation.same.task.a
    public void cancelTask() {
    }

    @Override // com.mbridge.msdk.foundation.same.task.a
    public void pauseTask(boolean z3) {
    }

    @Override // com.mbridge.msdk.foundation.same.task.a
    public void runTask() {
        JumpLoaderResult jumpLoaderResult;
        g gVar = this.f24500m;
        if (gVar != null) {
            gVar.b(null);
        }
        JumpLoaderResult jumpLoaderResult2 = new JumpLoaderResult();
        this.f24499l = jumpLoaderResult2;
        jumpLoaderResult2.setUrl(this.f24492c);
        JumpLoaderResult jumpLoaderResultC = c(this.f24492c);
        this.f24499l = jumpLoaderResultC;
        if (jumpLoaderResultC != null && !TextUtils.isEmpty(jumpLoaderResultC.getExceptionMsg())) {
            this.f24499l.setSuccess(true);
        }
        if (this.mState != a.b.RUNNING) {
            k kVar = this.f24501n;
            if (kVar != null) {
                kVar.a(this.f24499l);
                return;
            }
            return;
        }
        JumpLoaderResult jumpLoaderResult3 = this.f24499l;
        if (jumpLoaderResult3 != null && !jumpLoaderResult3.isSuccess()) {
            k kVar2 = this.f24501n;
            if (kVar2 != null) {
                kVar2.a(this.f24499l);
                return;
            }
            return;
        }
        com.mbridge.msdk.click.entity.a aVar = this.k;
        if (aVar != null && (jumpLoaderResult = this.f24499l) != null) {
            jumpLoaderResult.setStatusCode(aVar.f24467f);
        }
        m.a(this.f24495f, this.f24499l, this.k, this.f24493d, this.f24494e, this.f24491b, this.f24502o, this.f24501n, this.f24490a);
    }

    public class a implements o.f {
        public a() {
        }

        @Override // com.mbridge.msdk.click.o.f
        public boolean a(String str) {
            boolean zB = l.this.b(str);
            if (zB) {
                a();
            }
            return zB;
        }

        @Override // com.mbridge.msdk.click.o.f
        public boolean b(String str) {
            return false;
        }

        @Override // com.mbridge.msdk.click.o.f
        public boolean c(String str) {
            boolean zB = l.this.b(str);
            if (zB) {
                a();
            }
            return zB;
        }

        @Override // com.mbridge.msdk.click.o.f
        public void a(String str, boolean z3, String str2) {
            l.this.b(str);
            l.this.f24499l.setContent(str2);
            a();
        }

        private void a() {
            synchronized (this) {
                try {
                    l.this.f24499l.setSuccess(true);
                    if (l.this.f24501n != null) {
                        l.this.f24501n.a(l.this.f24499l);
                    }
                    l.this.a();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.mbridge.msdk.click.o.f
        public void a(int i7, String str, String str2, String str3) {
            if (!TextUtils.isEmpty(str2)) {
                l.this.f24499l.setExceptionMsg(str2);
            }
            if (!TextUtils.isEmpty(str3)) {
                l.this.f24499l.setContent(str3);
            }
            l.this.b(str);
            a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean b(String str) {
        return m.a(str, this.f24495f, this.f24499l);
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x013d, code lost:
    
        r0.setjumpDone(true);
        r0.setUrl(r6);
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0151 A[LOOP:0: B:15:0x003e->B:65:0x0151, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0159 A[EDGE_INSN: B:71:0x0159->B:66:0x0159 BREAK  A[LOOP:0: B:15:0x003e->B:65:0x0151], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x014a A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private com.mbridge.msdk.click.entity.JumpLoaderResult c(java.lang.String r15) {
        /*
            Method dump skipped, instruction units count: 346
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.click.l.c(java.lang.String):com.mbridge.msdk.click.entity.JumpLoaderResult");
    }

    public void a(g gVar) {
        this.f24500m = gVar;
    }

    public void a(k kVar) {
        this.f24501n = kVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        this.f24490a.release();
    }

    private String a(String str) {
        if (this.j) {
            String strA = com.mbridge.msdk.setting.b.a(this.f24491b, str);
            if (!TextUtils.isEmpty(strA)) {
                str = AbstractC3879d.m(str, strA);
            }
        }
        return com.mbridge.msdk.util.b.a() ? m.a(this.f24495f, str) : str;
    }
}
