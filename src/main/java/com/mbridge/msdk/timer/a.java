package com.mbridge.msdk.timer;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.db.e;
import com.mbridge.msdk.foundation.db.g;
import com.mbridge.msdk.foundation.db.l;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.i;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.foundation.tools.u0;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f28779a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f28780b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private LinkedList<i> f28781c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private LinkedList<i> f28782d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f28783e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f28784f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private e f28785g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private com.mbridge.msdk.videocommon.setting.a f28786h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private l f28787i;
    private g j;
    private Handler k;

    /* JADX INFO: renamed from: com.mbridge.msdk.timer.a$a, reason: collision with other inner class name */
    public class HandlerC0282a extends Handler {
        public HandlerC0282a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            synchronized (a.this) {
                try {
                    int i7 = message.what;
                    if (i7 != 1) {
                        if (i7 == 2) {
                            a.this.c();
                        }
                    } else {
                        if (a.this.f28780b) {
                            return;
                        }
                        a aVar = a.this;
                        aVar.a(aVar.f28779a);
                        sendMessageDelayed(obtainMessage(1), a.this.f28779a);
                    }
                } finally {
                }
            }
        }
    }

    public class b implements com.mbridge.msdk.reward.adapter.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.mbridge.msdk.reward.adapter.c f28789a;

        public b(com.mbridge.msdk.reward.adapter.c cVar) {
            this.f28789a = cVar;
        }

        @Override // com.mbridge.msdk.reward.adapter.a
        public void a(List<CampaignEx> list, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
        }

        @Override // com.mbridge.msdk.reward.adapter.a
        public void a(List<CampaignEx> list, com.mbridge.msdk.foundation.error.b bVar, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
            a.this.k.sendMessage(a.this.k.obtainMessage(2));
            this.f28789a.a((com.mbridge.msdk.reward.adapter.a) null);
        }

        @Override // com.mbridge.msdk.reward.adapter.a
        public void a(String str, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
            a.this.k.sendMessage(a.this.k.obtainMessage(2));
            this.f28789a.a((com.mbridge.msdk.reward.adapter.a) null);
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static a f28791a = new a(null);
    }

    public /* synthetic */ a(HandlerC0282a handlerC0282a) {
        this();
    }

    private a() {
        this.f28780b = false;
        this.f28781c = new LinkedList<>();
        this.f28782d = new LinkedList<>();
        this.f28783e = 0;
        this.f28784f = 0;
        this.k = new HandlerC0282a();
    }

    private void b() {
        if (this.j == null) {
            this.j = g.a(com.mbridge.msdk.foundation.controller.c.m().d());
        }
        if (this.f28787i == null) {
            this.f28787i = l.a(this.j);
        }
        List<i> listA = this.f28787i.a(287);
        if (listA != null) {
            this.f28782d.addAll(listA);
            for (i iVar : listA) {
                a(iVar.a(), iVar.b());
            }
        }
        List<i> listA2 = this.f28787i.a(94);
        if (listA2 != null) {
            this.f28781c.addAll(listA2);
            for (i iVar2 : listA2) {
                b(iVar2.a(), iVar2.b());
            }
        }
        if (this.f28785g == null) {
            this.f28785g = e.a(this.j);
        }
        if (this.f28786h == null) {
            this.f28786h = com.mbridge.msdk.videocommon.setting.b.b().c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        try {
            LinkedList<i> linkedList = this.f28781c;
            if (linkedList == null || linkedList.size() <= 0 || this.f28783e >= this.f28781c.size()) {
                LinkedList<i> linkedList2 = this.f28782d;
                if (linkedList2 != null && linkedList2.size() > 0 && this.f28784f < this.f28782d.size()) {
                    i iVar = this.f28782d.get(this.f28784f);
                    this.f28784f++;
                    if (a(iVar)) {
                        c(iVar.a(), iVar.b());
                    }
                }
            } else {
                i iVar2 = this.f28781c.get(this.f28783e);
                this.f28783e++;
                if (a(iVar2)) {
                    a(iVar2.a(), iVar2.b(), false);
                }
            }
        } catch (Throwable th) {
            p0.b("LoopTimer", th.getMessage(), th);
        }
    }

    public static a a() {
        return c.f28791a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(long j) {
        LinkedList<i> linkedList = this.f28781c;
        if (linkedList == null || linkedList.size() <= 0 || this.f28783e == 0 || this.f28781c.size() <= this.f28783e) {
            LinkedList<i> linkedList2 = this.f28782d;
            if (linkedList2 == null || linkedList2.size() <= 0 || this.f28784f == 0 || this.f28782d.size() == this.f28784f) {
                this.f28784f = 0;
                this.f28783e = 0;
                Handler handler = this.k;
                handler.sendMessage(handler.obtainMessage(2));
            }
        }
    }

    private boolean a(i iVar) {
        boolean z3 = false;
        if (iVar == null || TextUtils.isEmpty(iVar.b())) {
            return false;
        }
        String strB = iVar.b();
        try {
            if (this.f28785g != null) {
                com.mbridge.msdk.videocommon.setting.a aVar = this.f28786h;
                int iA = this.f28785g.a(strB, aVar != null ? aVar.e() : 0L);
                if (iA == -1) {
                    a(strB);
                } else if (iA != 1) {
                }
                try {
                    Handler handler = this.k;
                    handler.sendMessage(handler.obtainMessage(2));
                    return false;
                } catch (Throwable th) {
                    th = th;
                    p0.b("LoopTimer", th.getMessage(), th);
                    return z3;
                }
            }
            return true;
        } catch (Throwable th2) {
            th = th2;
            z3 = true;
        }
    }

    private void c(String str, String str2) {
        a(str, str2, true);
    }

    private void a(String str, String str2, boolean z3) {
        try {
            Context contextD = com.mbridge.msdk.foundation.controller.c.m().d();
            if (contextD == null) {
                return;
            }
            com.mbridge.msdk.reward.adapter.c cVar = new com.mbridge.msdk.reward.adapter.c(contextD, str, str2);
            cVar.d(z3);
            cVar.a(new b(cVar));
            com.mbridge.msdk.foundation.same.report.metrics.c cVar2 = new com.mbridge.msdk.foundation.same.report.metrics.c();
            cVar2.i(SameMD5.getMD5(u0.d()));
            cVar2.n(str2);
            if (z3) {
                cVar2.a(287);
            } else {
                cVar2.a(94);
            }
            cVar2.h("0");
            cVar2.f("1");
            cVar.a(1, 8000, false, cVar2);
        } catch (Exception e2) {
            p0.b("LoopTimer", e2.getMessage(), e2);
        }
    }

    public void b(long j) {
        b();
        this.f28779a = j;
        this.f28780b = false;
        Handler handler = this.k;
        handler.sendMessageDelayed(handler.obtainMessage(1), this.f28779a);
    }

    public void b(String str, String str2) {
        if (this.f28781c.contains(str2)) {
            return;
        }
        this.f28781c.add(new i(str, str2, 94));
        l lVar = this.f28787i;
        if (lVar != null) {
            lVar.a(str, str2, 94);
        }
    }

    private void b(String str) {
        l lVar = this.f28787i;
        if (lVar != null) {
            lVar.a(str);
        }
    }

    public void a(String str, String str2) {
        if (this.f28782d.contains(str2)) {
            return;
        }
        this.f28782d.add(new i(str, str2, 287));
        l lVar = this.f28787i;
        if (lVar != null) {
            lVar.a(str, str2, 287);
        }
    }

    public void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        LinkedList<i> linkedList = this.f28781c;
        if (linkedList != null && linkedList.contains(str)) {
            this.f28781c.remove(str);
        } else {
            LinkedList<i> linkedList2 = this.f28782d;
            if (linkedList2 != null && linkedList2.contains(str)) {
                this.f28782d.remove(str);
            }
        }
        b(str);
    }
}
