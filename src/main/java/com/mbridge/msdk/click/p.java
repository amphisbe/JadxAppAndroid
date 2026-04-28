package com.mbridge.msdk.click;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.mbridge.msdk.click.entity.JumpLoaderResult;
import com.mbridge.msdk.click.o;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.task.a;
import com.mbridge.msdk.foundation.tools.t0;
import java.util.concurrent.Semaphore;

/* JADX INFO: loaded from: classes3.dex */
public class p extends f implements a.InterfaceC0221a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private g f24535b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private JumpLoaderResult f24536c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f24538e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Context f24539f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private com.mbridge.msdk.foundation.same.task.b f24540g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private com.mbridge.msdk.click.entity.a f24541h;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f24537d = true;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Handler f24542i = new Handler(Looper.getMainLooper());

    public class a implements k {
        public a() {
        }

        @Override // com.mbridge.msdk.click.k
        public void a(JumpLoaderResult jumpLoaderResult) {
            p.this.f24536c = jumpLoaderResult;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (p.this.f24535b != null) {
                if (p.this.f24536c.isSuccess()) {
                    p.this.f24535b.a(p.this.f24536c);
                } else {
                    p.this.f24535b.a(p.this.f24536c, p.this.f24536c.getMsg());
                }
            }
        }
    }

    public class c extends com.mbridge.msdk.foundation.same.task.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Context f24546b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f24547c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f24548d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f24549e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private CampaignEx f24550f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f24551g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f24552h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f24553i;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Semaphore f24545a = new Semaphore(0);
        private o.f j = new a();

        public c(Context context, String str, String str2, String str3, CampaignEx campaignEx, boolean z3, boolean z7, int i7) {
            this.f24546b = context;
            this.f24547c = str;
            this.f24548d = str2;
            this.f24549e = str3;
            this.f24550f = campaignEx;
            this.f24551g = z3;
            this.f24552h = z7;
            this.f24553i = i7;
        }

        private boolean a(int i7) {
            return i7 == 200;
        }

        private boolean b(int i7) {
            return i7 == 301 || i7 == 302 || i7 == 307;
        }

        private boolean c(String str) {
            return str.startsWith("/");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean d(String str) {
            return q.a(str, this.f24550f, p.this.f24536c);
        }

        @Override // com.mbridge.msdk.foundation.same.task.a
        public void cancelTask() {
        }

        @Override // com.mbridge.msdk.foundation.same.task.a
        public void pauseTask(boolean z3) {
        }

        @Override // com.mbridge.msdk.foundation.same.task.a
        public void runTask() {
            if (p.this.f24535b != null) {
                p.this.f24535b.b(null);
            }
            p.this.f24536c = new JumpLoaderResult();
            p.this.f24536c.setUrl(this.f24547c);
            p.this.f24536c = a(this.f24547c, this.f24551g, this.f24552h, this.f24550f, this.f24553i);
            if (!TextUtils.isEmpty(p.this.f24536c.getExceptionMsg())) {
                p.this.f24536c.setSuccess(true);
            }
            if (p.this.f24537d && p.this.f24536c.isSuccess()) {
                if (p.this.f24541h != null) {
                    p.this.f24536c.setStatusCode(p.this.f24541h.f24467f);
                }
                q.a(this.f24550f, p.this.f24536c, p.this.f24541h, this.f24548d, this.f24549e, this.f24546b, this.j, this.f24545a);
            }
        }

        public class a implements o.f {
            public a() {
            }

            @Override // com.mbridge.msdk.click.o.f
            public boolean a(String str) {
                boolean zD = c.this.d(str);
                if (zD) {
                    a();
                }
                return zD;
            }

            @Override // com.mbridge.msdk.click.o.f
            public boolean b(String str) {
                return false;
            }

            @Override // com.mbridge.msdk.click.o.f
            public boolean c(String str) {
                boolean zD = c.this.d(str);
                if (zD) {
                    a();
                }
                return zD;
            }

            @Override // com.mbridge.msdk.click.o.f
            public void a(String str, boolean z3, String str2) {
                c.this.d(str);
                p.this.f24536c.setContent(str2);
                a();
            }

            @Override // com.mbridge.msdk.click.o.f
            public void a(int i7, String str, String str2, String str3) {
                if (!TextUtils.isEmpty(str2)) {
                    p.this.f24536c.setExceptionMsg(str2);
                }
                if (!TextUtils.isEmpty(str3)) {
                    p.this.f24536c.setContent(str3);
                }
                c.this.d(str);
                a();
            }

            private void a() {
                synchronized (p.this) {
                    p.this.f24536c.setSuccess(true);
                    c.this.a();
                }
            }
        }

        private boolean b(String str) {
            return !URLUtil.isNetworkUrl(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a() {
            this.f24545a.release();
        }

        /* JADX WARN: Code restructure failed: missing block: B:50:0x012b, code lost:
        
            r4.setjumpDone(true);
            r4.setUrl(r8);
         */
        /* JADX WARN: Removed duplicated region for block: B:25:0x005d  */
        /* JADX WARN: Removed duplicated region for block: B:82:0x01d1 A[EDGE_INSN: B:82:0x01d1->B:75:0x01d1 BREAK  A[LOOP:0: B:23:0x0059->B:68:0x017e], SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private com.mbridge.msdk.click.entity.JumpLoaderResult a(java.lang.String r16, boolean r17, boolean r18, com.mbridge.msdk.foundation.entity.CampaignEx r19, int r20) {
            /*
                Method dump skipped, instruction units count: 466
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.click.p.c.a(java.lang.String, boolean, boolean, com.mbridge.msdk.foundation.entity.CampaignEx, int):com.mbridge.msdk.click.entity.JumpLoaderResult");
        }

        private boolean a(String str) {
            return t0.a.b(str);
        }
    }

    public p(Context context) {
        this.f24539f = context;
        this.f24540g = new com.mbridge.msdk.foundation.same.task.b(context, 2);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void a(String str, g gVar, boolean z3, String str2, String str3, CampaignEx campaignEx, boolean z7, boolean z10, int i7) {
        com.mbridge.msdk.foundation.same.task.a cVar;
        this.f24535b = gVar;
        this.f24538e = z3;
        com.mbridge.msdk.click.entity.b bVar = new com.mbridge.msdk.click.entity.b();
        bVar.a(this.f24539f);
        bVar.c(str);
        bVar.b(z3);
        bVar.a(str2);
        bVar.b(str3);
        bVar.a(campaignEx);
        bVar.a(z7);
        bVar.c(z10);
        bVar.a(i7);
        if (str.startsWith("tcp")) {
            l lVar = new l(bVar);
            lVar.a(this.f24535b);
            lVar.a(new a());
            cVar = lVar;
        } else {
            cVar = new c(this.f24539f, str, str2, str3, campaignEx, z7, z10, i7);
        }
        this.f24540g.b(cVar, this);
    }

    @Override // com.mbridge.msdk.foundation.same.task.a.InterfaceC0221a
    public void a(a.b bVar) {
        if (bVar == a.b.FINISH && this.f24537d) {
            this.f24542i.post(new b());
        }
    }
}
