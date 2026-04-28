package com.kwai.network.a;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.kuaishou.commercial.utility.ioc.ServiceManager;
import com.kwai.network.a.c0;
import com.mbridge.msdk.foundation.download.Command;

/* JADX INFO: loaded from: classes3.dex */
public class bp {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final bp f21841b = new bp();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dp f21842a = new dp();

    public final synchronized void a() {
        try {
            gp gpVarA = this.f21842a.a();
            if (gpVarA == null) {
                return;
            }
            fp fpVar = gpVarA.f22219b;
            hp hpVar = new hp();
            if (fpVar == null) {
                throw null;
            }
            hpVar.f23371g = "POST";
            hpVar.f23368d = fpVar.a();
            String strD = n5.d();
            if (!TextUtils.isEmpty(strD)) {
                hpVar.f23365a.put(Command.HTTP_HEADER_USER_AGENT, strD);
            }
            gc.a("AllianceTrackManager", "联盟埋点链接上报的tackUrl.url: " + fpVar.a());
            c0 c0Var = (c0) ServiceManager.get(c0.class);
            if (c0Var == null) {
                return;
            }
            c0Var.a(hpVar, new a(String.class, gpVarA, fpVar));
        } catch (Throwable th) {
            throw th;
        }
    }

    public class a extends c0.a<String> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ gp f21843b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ fp f21844c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Class cls, gp gpVar, fp fpVar) {
            super(cls);
            this.f21843b = gpVar;
            this.f21844c = fpVar;
        }

        @Override // com.kwai.network.a.c0.b
        public void a(c0.c cVar, Exception exc, @NonNull c0.b.a aVar) {
            gc.a("AllianceTrackManager", "联盟埋点链接上报失败 tackUrl.url: " + this.f21844c.a() + " httpResponse： " + aVar.f21849a);
            cp cpVar = this.f21843b.f22220c;
            if (cpVar != null) {
                cpVar.a(this.f21844c, exc);
            }
            if (exc != null) {
                exc.getMessage();
            }
            bp bpVar = bp.this;
            this.f21844c.a();
            int i7 = aVar.f21849a;
            bpVar.getClass();
            if (i7 == -1) {
                bp.this.f21842a.a(this.f21843b.f22218a, cVar, aVar, exc);
            } else {
                bp.this.f21842a.a(true, this.f21843b.f22218a);
            }
            bp.this.a();
        }

        @Override // com.kwai.network.a.c0.b
        public void a(c0.c cVar, Object obj, @NonNull c0.b.a aVar) {
            cp cpVar = this.f21843b.f22220c;
            if (cpVar != null) {
                cpVar.a(this.f21844c);
            }
            gc.a("AllianceTrackManager", "联盟埋点链接上报成功 tackUrl.url: " + this.f21844c.a());
            int i7 = aVar.f21849a;
            bp.this.f21842a.a(true, this.f21843b.f22218a);
            bp.this.a();
            bp bpVar = bp.this;
            this.f21844c.a();
            bpVar.getClass();
        }
    }
}
