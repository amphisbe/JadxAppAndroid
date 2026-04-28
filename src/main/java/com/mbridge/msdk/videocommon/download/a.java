package com.mbridge.msdk.videocommon.download;

import android.content.Context;
import android.text.TextUtils;
import com.applovin.impl.N;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.db.m;
import com.mbridge.msdk.foundation.download.DownloadError;
import com.mbridge.msdk.foundation.download.DownloadMessage;
import com.mbridge.msdk.foundation.download.DownloadPriority;
import com.mbridge.msdk.foundation.download.DownloadProgress;
import com.mbridge.msdk.foundation.download.DownloadResourceType;
import com.mbridge.msdk.foundation.download.DownloadStatus;
import com.mbridge.msdk.foundation.download.MBDownloadManager;
import com.mbridge.msdk.foundation.download.OnDownloadStateListener;
import com.mbridge.msdk.foundation.download.OnProgressStateListener;
import com.mbridge.msdk.foundation.download.core.DownloadRequest;
import com.mbridge.msdk.foundation.download.utils.Objects;
import com.mbridge.msdk.foundation.download.utils.Utils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.n;
import com.mbridge.msdk.foundation.tools.n0;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.foundation.tools.r0;
import com.mbridge.msdk.foundation.tools.u0;
import com.ss.ttvideoengine.model.BarrageMaskInfo;
import java.io.File;
import java.io.Serializable;
import java.net.URL;
import java.util.concurrent.CopyOnWriteArrayList;
import m.AbstractC3879d;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes3.dex */
public class a implements Serializable {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private int f30337A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private File f30338B;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private int f30340D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private int f30341E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private int f30342F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private boolean f30343G;
    private com.mbridge.msdk.setting.l H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private com.mbridge.msdk.videocommon.setting.c f30344I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private com.mbridge.msdk.setting.l f30345J;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f30356b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f30357c;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private com.mbridge.msdk.videocommon.listener.a f30361g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private com.mbridge.msdk.videocommon.listener.a f30362h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private CampaignEx f30363i;
    private String j;
    private Context k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f30364l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String f30365m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private String f30366n;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private String f30368p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f30370r;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private m f30373u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private String f30375w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private DownloadRequest f30376x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f30377y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f30378z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f30355a = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f30358d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile int f30359e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private CopyOnWriteArrayList<c> f30360f = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f30367o = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f30369q = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f30371s = 100;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f30372t = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f30374v = false;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private int f30339C = 1;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private boolean f30346K = false;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private boolean f30347L = false;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private boolean f30348M = false;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private boolean f30349N = false;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private boolean f30350O = false;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private boolean f30351P = false;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private boolean f30352Q = false;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private OnDownloadStateListener f30353R = new C0303a();

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private OnProgressStateListener f30354S = new b();

    /* JADX INFO: renamed from: com.mbridge.msdk.videocommon.download.a$a, reason: collision with other inner class name */
    public class C0303a implements OnDownloadStateListener {
        public C0303a() {
        }

        @Override // com.mbridge.msdk.foundation.download.OnDownloadStateListener
        public void onCancelDownload(DownloadMessage downloadMessage) {
        }

        @Override // com.mbridge.msdk.foundation.download.OnDownloadStateListener
        public void onDownloadComplete(DownloadMessage downloadMessage) {
            String str;
            try {
                p0.b("CampaignDownLoadTask", "onDownloadComplete callback : " + a.this.f30367o + "    " + a.this.f30364l);
                if (a.this.f30373u == null) {
                    a.this.f30373u = m.a(com.mbridge.msdk.foundation.db.g.a(com.mbridge.msdk.foundation.controller.c.m().d()));
                }
                a.this.f30373u.a(a.this.f30365m, a.this.f30367o, 5);
                if (downloadMessage != null) {
                    try {
                        str = (String) downloadMessage.getExtra("responseHeaders");
                    } catch (Throwable th) {
                        p0.b("CampaignDownLoadTask", th.getMessage());
                        str = "";
                    }
                } else {
                    str = "";
                }
                a aVar = a.this;
                aVar.a(aVar.f30367o, true, str);
                a.this.f30373u.a(a.this.f30365m, a.this.f30367o, 5);
                a aVar2 = a.this;
                aVar2.a(aVar2.f30367o, true, "");
                a.this.a(1, true, "");
            } catch (Exception e2) {
                p0.b("CampaignDownLoadTask", e2.getMessage());
            }
        }

        @Override // com.mbridge.msdk.foundation.download.OnDownloadStateListener
        public void onDownloadError(DownloadMessage downloadMessage, DownloadError downloadError) {
            if (a.this.f30376x == null || a.this.f30376x.getStatus() == DownloadStatus.CANCELLED) {
                return;
            }
            com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
            eVar.a("cache", a.this.f30376x.get("cache", "2"));
            a aVar = a.this;
            aVar.a(aVar.f30363i, eVar);
            String message = (downloadError == null || downloadError.getException() == null) ? "Video Download Error" : downloadError.getException().getMessage();
            a.this.m();
            a.this.a(3, message, "");
            a.this.b(message);
            a aVar2 = a.this;
            aVar2.a(3, aVar2.f30378z, message);
        }

        @Override // com.mbridge.msdk.foundation.download.OnDownloadStateListener
        public void onDownloadStart(DownloadMessage downloadMessage) {
            a.this.f30359e = 1;
            if (a.this.f30373u == null) {
                a.this.f30373u = m.a(com.mbridge.msdk.foundation.db.g.a(com.mbridge.msdk.foundation.controller.c.m().d()));
            }
            a.this.f30373u.a(a.this.f30363i, a.this.f30364l, a.this.f30368p, a.this.f30359e);
        }
    }

    public class b implements OnProgressStateListener {
        public b() {
        }

        @Override // com.mbridge.msdk.foundation.download.OnProgressStateListener
        public void onProgress(DownloadMessage downloadMessage, DownloadProgress downloadProgress) {
            try {
                com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
                eVar.a("cache", a.this.f30376x.get("cache", "2"));
                a aVar = a.this;
                aVar.a(aVar.f30363i, eVar);
                a.this.f30367o = downloadProgress.getCurrent();
                a.this.f30364l = downloadProgress.getTotal();
                a.this.f30377y = downloadProgress.getCurrentDownloadRate();
                if (a.this.f30371s != 100 && downloadProgress.getCurrentDownloadRate() >= a.this.f30371s) {
                    p0.b("CampaignDownLoadTask", "Rate : " + downloadProgress.getCurrentDownloadRate() + " ReadyRate & cdRate = " + a.this.f30371s + " " + a.this.f30357c);
                    if (a.this.f30358d) {
                        return;
                    }
                    a.this.f30358d = true;
                    if (!a.this.f30378z) {
                        a.this.a(1, true, "");
                        a.this.a(downloadProgress.getCurrent(), false, "");
                    }
                    if (a.this.f30376x == null || a.this.f30339C != 2 || a.this.f30378z) {
                        return;
                    }
                    a.this.f30376x.cancel(downloadMessage);
                }
            } catch (Exception e2) {
                p0.b("CampaignDownLoadTask", e2.getMessage());
            }
        }
    }

    public a(Context context, CampaignEx campaignEx, String str, int i7) {
        this.f30356b = 1;
        this.f30343G = false;
        if (context == null && campaignEx == null) {
            return;
        }
        com.mbridge.msdk.setting.g gVarB = com.mbridge.msdk.setting.h.b().b(com.mbridge.msdk.foundation.controller.c.m().b());
        if (gVarB != null) {
            this.f30343G = gVarB.D0();
        }
        this.f30340D = com.mbridge.msdk.foundation.same.a.f25493u;
        this.f30341E = com.mbridge.msdk.foundation.same.a.f25494v;
        this.f30342F = com.mbridge.msdk.foundation.same.a.f25492t;
        this.f30370r = System.currentTimeMillis();
        this.k = com.mbridge.msdk.foundation.controller.c.m().d();
        this.f30363i = campaignEx;
        this.j = str;
        this.f30356b = i7;
        if (campaignEx != null) {
            this.f30365m = campaignEx.getVideoUrlEncode();
        }
        this.f30375w = n0.d(this.f30365m);
        this.f30366n = com.mbridge.msdk.foundation.same.directory.e.b(com.mbridge.msdk.foundation.same.directory.c.MBRIDGE_VC) + File.separator;
        this.f30368p = this.f30366n + this.f30375w;
        p0.c("CampaignDownLoadTask", this.f30363i.getAppName() + " videoLocalPath:" + this.f30368p + " videoUrl: " + this.f30363i.getVideoUrlEncode() + " " + this.f30371s);
        l();
    }

    private void u() {
        m mVarA = m.a(com.mbridge.msdk.foundation.db.g.a(com.mbridge.msdk.foundation.controller.c.m().d()));
        com.mbridge.msdk.foundation.entity.m mVarB = mVarA.b(this.f30365m, "");
        if (mVarB != null) {
            this.f30367o = mVarB.c();
            if (this.f30359e != 2) {
                this.f30359e = mVarB.b();
            }
            if (this.f30359e == 1) {
                this.f30359e = 2;
            }
            this.f30364l = mVarB.d();
            if (mVarB.a() > 0) {
                this.f30370r = mVarB.a();
            }
            if (this.f30359e == 5) {
                if (Objects.exists(new File(this.f30366n + this.f30375w), this.f30366n, this.f30375w)) {
                    this.f30368p = this.f30366n + this.f30375w;
                } else {
                    a();
                }
            } else if (this.f30359e != 0) {
                this.f30368p = this.f30366n + this.f30375w;
            }
        } else {
            mVarA.a(this.f30365m, this.f30370r);
        }
        try {
            long j = this.f30364l;
            if (j <= 0 || this.f30367o * 100 < j * ((long) c(this.f30363i))) {
                return;
            }
            if (c(this.f30363i) != 100 && this.f30359e != 5) {
                return;
            }
            com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
            eVar.a("cache", 1);
            a(this.f30363i, eVar);
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
        }
    }

    public boolean o() {
        return this.f30374v;
    }

    public boolean p() {
        return this.f30347L;
    }

    public boolean q() {
        return this.f30352Q;
    }

    public boolean r() {
        return this.f30349N;
    }

    public boolean s() {
        return this.f30348M;
    }

    public void t() {
        if (this.f30360f != null) {
            this.f30360f = null;
        }
    }

    public void v() {
        if (this.f30352Q) {
            return;
        }
        try {
            this.f30378z = true;
            if (this.f30339C == 1) {
                p0.b("CampaignDownLoadTask", "Can not call resume(), because videoCtnType = " + this.f30339C);
            } else {
                if (this.f30356b == 3) {
                    p0.b("CampaignDownLoadTask", "Can not call resume(), because dlnet = " + this.f30356b);
                    return;
                }
                p0.b("CampaignDownLoadTask", "resume()");
                this.f30350O = false;
                this.f30351P = false;
                DownloadMessage downloadMessage = new DownloadMessage(new Object(), this.f30365m, this.f30375w, 100, DownloadResourceType.DOWNLOAD_RESOURCE_TYPE_VIDEO);
                downloadMessage.setUseCronetDownload(a(this.f30363i));
                DownloadRequest<?> downloadRequestA = a(downloadMessage, this.f30353R, this.f30354S, "2");
                this.f30376x = downloadRequestA;
                downloadRequestA.start();
            }
        } catch (Exception e2) {
            p0.b("CampaignDownLoadTask", e2.getMessage());
        }
    }

    public void w() {
        p0.b("CampaignDownLoadTask", "start()");
        try {
            if (TextUtils.isEmpty(this.f30365m)) {
                return;
            }
            if (d() != null) {
                p0.b("CampaignDownLoadTask", new URL(d()).getPath());
            }
            if (this.f30371s == 0 && this.f30339C == 2) {
                p0.b("CampaignDownLoadTask", "Can not start download because readyRate is 0 and videoCtnType is 2");
                return;
            }
            DownloadRequest downloadRequest = this.f30376x;
            if (downloadRequest != null) {
                downloadRequest.start();
            }
        } catch (Throwable unused) {
            com.mbridge.msdk.videocommon.listener.a aVar = this.f30361g;
            if (aVar != null) {
                aVar.a("VideoUrl is not illegal, Please check it.", "");
            }
            com.mbridge.msdk.videocommon.listener.a aVar2 = this.f30362h;
            if (aVar2 != null) {
                aVar2.a("VideoUrl is not illegal, Please check it.", "");
            }
        }
    }

    public void x() {
        p0.b("CampaignDownLoadTask", "startForLoadRefactor()");
        try {
            if (TextUtils.isEmpty(this.f30365m)) {
                com.mbridge.msdk.videocommon.listener.a aVar = this.f30361g;
                if (aVar != null) {
                    aVar.a(this.f30365m);
                    return;
                }
                return;
            }
            if (d() != null) {
                p0.b("CampaignDownLoadTask", new URL(d()).getPath());
            }
            if (this.f30356b == 3) {
                p0.b("CampaignDownLoadTask", "startForLoadRefactor: Dlnet is 3, Will callback.");
                com.mbridge.msdk.videocommon.listener.a aVar2 = this.f30361g;
                if (aVar2 != null) {
                    aVar2.a(this.f30365m);
                    return;
                }
                return;
            }
            if (this.f30371s == 0 && this.f30339C == 2) {
                p0.b("CampaignDownLoadTask", "Can not start download because readyRate is 0 and videoCtnType is 2");
                com.mbridge.msdk.videocommon.listener.a aVar3 = this.f30361g;
                if (aVar3 != null) {
                    aVar3.a(this.f30365m);
                    return;
                }
                return;
            }
            try {
                if (this.f30359e == 5 && Utils.getDownloadRate(this.f30364l, this.f30367o) >= this.f30371s) {
                    if (Objects.exists(new File(this.f30366n + this.f30375w), this.f30366n, this.f30375w)) {
                        this.f30368p = this.f30366n + this.f30375w;
                        com.mbridge.msdk.videocommon.listener.a aVar4 = this.f30361g;
                        if (aVar4 != null) {
                            aVar4.a(this.f30365m);
                            return;
                        }
                        return;
                    }
                }
            } catch (Exception e2) {
                p0.b("CampaignDownLoadTask", "startForLoadRefactor: " + e2.getMessage());
            }
            DownloadRequest downloadRequest = this.f30376x;
            if (downloadRequest != null) {
                downloadRequest.start();
            }
        } catch (Throwable unused) {
            com.mbridge.msdk.videocommon.listener.a aVar5 = this.f30361g;
            if (aVar5 != null) {
                aVar5.a("VideoUrl is not illegal, Please check it.", "");
            }
        }
    }

    private void l() {
        File file;
        File file2;
        try {
            if (TextUtils.isEmpty(this.f30365m)) {
                return;
            }
            if (TextUtils.isEmpty(this.f30366n)) {
                file = null;
            } else {
                file = new File(this.f30366n);
                if (!file.exists()) {
                    file.mkdirs();
                }
            }
            if (file != null && file.exists() && ((file2 = this.f30338B) == null || !file2.exists())) {
                File file3 = new File(file + "/.nomedia");
                this.f30338B = file3;
                if (!file3.exists()) {
                    this.f30338B.createNewFile();
                }
            }
            u();
            a(this.f30365m);
        } catch (Exception e2) {
            p0.c("CampaignDownLoadTask", e2.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m() {
        try {
            u0.a(this.j, this.f30363i, com.mbridge.msdk.foundation.same.a.f25496x);
        } catch (Exception e2) {
            p0.b("CampaignDownLoadTask", e2.getMessage());
        }
    }

    public void c(boolean z3) {
        this.f30347L = z3;
    }

    public String d() {
        return this.f30365m;
    }

    public void e(boolean z3) {
        this.f30349N = z3;
    }

    public void f(boolean z3) {
        this.f30348M = z3;
    }

    public String g() {
        if (this.f30352Q) {
            try {
                File file = new File(this.f30368p);
                return (file.exists() && file.isFile()) ? this.f30368p : this.f30365m;
            } catch (Exception e2) {
                p0.b("CampaignDownLoadTask", e2.getMessage());
                return this.f30365m;
            }
        }
        try {
            File file2 = new File(this.f30368p);
            if (Objects.exists(file2, this.f30366n, this.f30375w) && file2.isFile()) {
                return this.f30368p;
            }
        } catch (Exception e10) {
            p0.b("CampaignDownLoadTask", e10.getMessage());
        }
        return this.f30365m;
    }

    public long h() {
        return this.f30367o;
    }

    public long i() {
        return this.f30370r;
    }

    public int j() {
        return this.f30359e;
    }

    public String k() {
        return this.f30368p;
    }

    public boolean n() {
        return this.f30346K;
    }

    public void c(int i7) {
        this.f30356b = i7;
    }

    public void d(boolean z3) {
        this.f30369q = z3;
    }

    public long e() {
        return this.f30364l;
    }

    public String f() {
        String message = "";
        if (this.f30356b == 3) {
            return "";
        }
        String str = this.f30366n + this.f30375w;
        File file = new File(str);
        try {
            if (Objects.exists(file, this.f30366n, this.f30375w)) {
                if (file.isFile()) {
                    if (!file.canRead()) {
                        message = "file can not read ";
                    } else if (file.length() > 0) {
                        this.f30368p = str;
                    } else {
                        message = "file length is 0 ";
                    }
                } else {
                    message = "file is not file ";
                }
            } else {
                message = "file is not exist ";
            }
        } catch (Throwable th) {
            p0.b("CampaignDownLoadTask", th.getMessage());
            message = th.getMessage();
        }
        if (this.f30359e == 5 && !TextUtils.isEmpty(message)) {
            a();
        }
        return message;
    }

    public void b(int i7) {
        this.f30357c = i7;
    }

    public CampaignEx c() {
        return this.f30363i;
    }

    public void d(int i7) {
        p0.a("CampaignDownLoadTask", "set ready rate: " + i7);
        this.f30371s = i7;
    }

    public void e(CampaignEx campaignEx) {
        this.f30363i = campaignEx;
    }

    private int c(CampaignEx campaignEx) {
        int iD;
        if (campaignEx == null) {
            return 100;
        }
        if (campaignEx.getReady_rate() != -1) {
            iD = campaignEx.getReady_rate();
            p0.a("CampaignDownLoadTask", "ready_rate(campaign): " + iD);
        } else {
            iD = d(campaignEx);
            p0.a("CampaignDownLoadTask", "ready_rate(reward_unit_setting): " + iD);
        }
        try {
            return Math.max(iD, 0);
        } catch (Exception unused) {
            return 100;
        }
    }

    public void b(boolean z3) {
        this.f30374v = z3;
    }

    public void e(int i7) {
        this.f30339C = i7;
    }

    private int d(CampaignEx campaignEx) {
        if (campaignEx == null) {
            return 100;
        }
        try {
            if (campaignEx.getAdType() == 298) {
                if (this.H == null) {
                    this.H = com.mbridge.msdk.setting.h.b().d(com.mbridge.msdk.foundation.controller.c.m().b(), this.j);
                }
                return this.H.C();
            }
            if (campaignEx.getAdType() == 42) {
                if (this.f30345J == null) {
                    this.f30345J = com.mbridge.msdk.setting.h.b().e(com.mbridge.msdk.foundation.controller.c.m().b(), this.j);
                }
                return b((CampaignEx) null);
            }
            if (this.f30344I == null) {
                this.f30344I = com.mbridge.msdk.videocommon.setting.b.b().a(com.mbridge.msdk.foundation.controller.c.m().b(), this.j, false);
            }
            return this.f30344I.w();
        } catch (Throwable th) {
            p0.b("CampaignDownLoadTask", th.getMessage(), th);
            return 100;
        }
    }

    public void b(String str) {
        com.mbridge.msdk.videocommon.listener.a aVar = this.f30361g;
        if (aVar != null) {
            aVar.a(str, this.f30365m);
        }
        com.mbridge.msdk.videocommon.listener.a aVar2 = this.f30362h;
        if (aVar2 != null) {
            aVar2.a(str, this.f30365m);
        }
        N.B("Video download stop : ", str, "CampaignDownLoadTask");
        if (this.f30359e == 4 || this.f30359e == 2 || this.f30359e == 5) {
            return;
        }
        this.f30359e = 4;
        CampaignEx campaignEx = this.f30363i;
        if (campaignEx != null && campaignEx.getRsIgnoreCheckRule() != null && this.f30363i.getRsIgnoreCheckRule().size() > 0 && this.f30363i.getRsIgnoreCheckRule().contains(0)) {
            p0.c("CampaignDownLoadTask", "Is not check video download status");
        } else {
            a(this.f30367o, this.f30359e);
        }
    }

    public void a(boolean z3) {
        this.f30346K = z3;
    }

    public void a(int i7, int i9) {
        this.f30359e = i7;
        if (this.f30373u == null) {
            this.f30373u = m.a(com.mbridge.msdk.foundation.db.g.a(com.mbridge.msdk.foundation.controller.c.m().d()));
        }
        this.f30373u.a(this.f30365m, i9, i7);
    }

    public void c(String str) {
        m();
        a(2, str, "");
        this.f30359e = 4;
    }

    public void a(int i7) {
        this.f30337A = i7;
    }

    public void a(String str) {
        int iC;
        if (TextUtils.isEmpty(str)) {
            this.f30362h.a("VideoUrl is NULL, Please check it.", "");
            return;
        }
        if (this.f30359e == 1) {
            p0.a("CampaignDownLoadTask", "Run : Task is RUNNING, Will return.");
            return;
        }
        if (this.f30359e == 5 && Utils.getDownloadRate(this.f30364l, this.f30367o) >= this.f30371s) {
            p0.a("CampaignDownLoadTask", "Run : Video Done, Will callback.");
            com.mbridge.msdk.videocommon.listener.a aVar = this.f30361g;
            if (aVar != null) {
                aVar.a(this.f30365m);
            }
            com.mbridge.msdk.videocommon.listener.a aVar2 = this.f30362h;
            if (aVar2 != null) {
                aVar2.a(this.f30365m);
            }
            try {
                File file = new File(this.f30368p);
                if (Objects.exists(file, this.f30366n, this.f30375w) && file.isFile()) {
                    file.setLastModified(System.currentTimeMillis());
                }
            } catch (Exception e2) {
                p0.b("CampaignDownLoadTask", e2.getMessage());
            }
            com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
            eVar.a("cache", 1);
            a(this.f30363i, eVar);
            return;
        }
        if (this.f30356b == 3) {
            p0.a("CampaignDownLoadTask", "Run : Dlnet is 3, Will callback.");
            a(0L, false, "");
            com.mbridge.msdk.foundation.same.report.metrics.e eVar2 = new com.mbridge.msdk.foundation.same.report.metrics.e();
            eVar2.a("cache", 1);
            a(this.f30363i, eVar2);
            return;
        }
        try {
            iC = c(this.f30363i);
        } catch (Exception unused) {
            iC = 100;
        }
        d(iC);
        if (iC == 0) {
            com.mbridge.msdk.videocommon.listener.a aVar3 = this.f30361g;
            if (aVar3 != null) {
                aVar3.a(this.f30365m);
            }
            com.mbridge.msdk.videocommon.listener.a aVar4 = this.f30362h;
            if (aVar4 != null) {
                aVar4.a(this.f30365m);
            }
        }
        DownloadMessage downloadMessage = new DownloadMessage(this.f30363i, str, this.f30375w, 100, DownloadResourceType.DOWNLOAD_RESOURCE_TYPE_VIDEO);
        downloadMessage.setUseCronetDownload(a(this.f30363i));
        downloadMessage.addExtra("resource_type", 4);
        this.f30376x = a(downloadMessage, this.f30353R, this.f30354S, "1");
    }

    private int b(CampaignEx campaignEx) {
        try {
            com.mbridge.msdk.setting.l lVar = this.f30345J;
            if (lVar != null) {
                return lVar.C();
            }
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                p0.b("CampaignDownLoadTask", e2.getMessage());
            }
        }
        return 100;
    }

    public void b(com.mbridge.msdk.videocommon.listener.a aVar) {
        this.f30362h = aVar;
    }

    public void b() {
        try {
            a();
            CampaignEx campaignEx = this.f30363i;
            if (campaignEx == null || campaignEx.getPlayable_ads_without_video() != 2) {
                com.mbridge.msdk.videocommon.cache.a aVarA = com.mbridge.msdk.videocommon.cache.a.a();
                if (aVarA != null) {
                    aVarA.a(this.f30363i);
                }
            }
        } catch (Exception unused) {
            p0.b("CampaignDownLoadTask", "del file is failed");
        } finally {
            this.f30359e = 0;
        }
    }

    private DownloadRequest<?> a(DownloadMessage downloadMessage, OnDownloadStateListener onDownloadStateListener, OnProgressStateListener onProgressStateListener, String str) {
        return MBDownloadManager.getInstance().download(downloadMessage).withReadTimeout(this.f30340D).withConnectTimeout(this.f30342F).withWriteTimeout(this.f30341E).withDownloadPriority(DownloadPriority.HIGH).withHttpRetryCounter(1).withDirectoryPathInternal(this.f30366n).withDownloadStateListener(onDownloadStateListener).withProgressStateListener(onProgressStateListener).withTimeout(60000L).with("do_us_fi_re", Boolean.toString(this.f30343G)).with("download_scene", "download_video").with(CampaignEx.JSON_KEY_READY_RATE, String.valueOf(this.f30371s)).with("scenes", str).build();
    }

    public void a(long j, boolean z3, String str) {
        m mVar;
        StringBuilder sb2 = new StringBuilder("setStateToDone 下载完成  ： mProgressSize");
        sb2.append(this.f30367o);
        AbstractC4549a.p(sb2, "  progressSize ", j, "  ");
        sb2.append(this.f30377y);
        sb2.append("%   FileSize : ");
        sb2.append(this.f30364l);
        sb2.append("  ");
        sb2.append(this.f30363i.getAppName());
        p0.b("CampaignDownLoadTask", sb2.toString());
        if (this.f30371s == 100 && this.f30356b != 3 && j != this.f30364l && !z3) {
            File file = new File(this.f30368p);
            long length = Objects.exists(file, this.f30366n, this.f30375w) ? file.length() : 0L;
            StringBuilder sbR = AbstractC3879d.r(j, "progressSize = ", " fileSize = ");
            sbR.append(this.f30364l);
            sbR.append(" ");
            sbR.append(z3);
            sbR.append(" absFileSize = ");
            sbR.append(length);
            p0.b("CampaignDownLoadTask", sbR.toString());
            b("File size is not match witch download size.");
            return;
        }
        this.f30359e = 5;
        if (j == this.f30364l) {
            a(1, "", str);
        }
        long j9 = this.f30364l;
        if (j9 != 0 && (mVar = this.f30373u) != null) {
            mVar.b(this.f30365m, j9);
        }
        this.f30355a = false;
        a(j, this.f30359e);
    }

    public void a(c cVar) {
        CopyOnWriteArrayList<c> copyOnWriteArrayList = this.f30360f;
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.add(cVar);
        }
    }

    public void a(com.mbridge.msdk.videocommon.listener.a aVar) {
        this.f30361g = aVar;
    }

    private void a(long j, int i7) {
        this.f30367o = j;
        int i9 = this.f30371s;
        if (100 * j >= ((long) i9) * this.f30364l && !this.f30372t && i7 != 4) {
            if (i9 == 100 && i7 != 5) {
                this.f30359e = 5;
                return;
            }
            this.f30372t = true;
            p0.b("CampaignDownLoadTask", "UpdateListener : state: " + i7 + " progress : " + j);
            String strF = f();
            if (TextUtils.isEmpty(strF)) {
                com.mbridge.msdk.videocommon.listener.a aVar = this.f30361g;
                if (aVar != null) {
                    aVar.a(this.f30365m);
                }
                com.mbridge.msdk.videocommon.listener.a aVar2 = this.f30362h;
                if (aVar2 != null) {
                    aVar2.a(this.f30365m);
                }
            } else {
                com.mbridge.msdk.videocommon.listener.a aVar3 = this.f30361g;
                if (aVar3 != null) {
                    aVar3.a(Z1.a.l("file is not effective ", strF), this.f30365m);
                }
                com.mbridge.msdk.videocommon.listener.a aVar4 = this.f30362h;
                if (aVar4 != null) {
                    aVar4.a(Z1.a.l("file is not effective ", strF), this.f30365m);
                }
            }
        }
        if (!this.f30355a && j > 0) {
            this.f30355a = true;
            if (this.f30373u == null) {
                this.f30373u = m.a(com.mbridge.msdk.foundation.db.g.a(com.mbridge.msdk.foundation.controller.c.m().d()));
            }
            this.f30373u.a(this.f30365m, j, this.f30359e);
        }
        CopyOnWriteArrayList<c> copyOnWriteArrayList = this.f30360f;
        if (copyOnWriteArrayList != null) {
            for (c cVar : copyOnWriteArrayList) {
                if (cVar != null) {
                    cVar.onProgress(j, i7);
                }
            }
        }
    }

    private void a() {
        if (this.f30373u == null) {
            this.f30373u = m.a(com.mbridge.msdk.foundation.db.g.a(com.mbridge.msdk.foundation.controller.c.m().d()));
        }
        try {
            try {
                this.f30373u.a(this.f30365m);
                if (!r0.a().a("r_d_v_b_l", true)) {
                    File file = new File(this.f30368p);
                    if (file.exists() && file.isFile()) {
                        file.delete();
                    }
                }
            } finally {
                this.f30359e = 0;
            }
        } catch (Throwable unused) {
            p0.b("CampaignDownLoadTask", "del DB or file failed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i7, String str, String str2) {
        n nVar = new n(this.k, this.f30363i, i7, Long.toString(this.f30370r != 0 ? System.currentTimeMillis() - this.f30370r : 0L), this.f30364l, this.f30337A);
        nVar.b(this.f30363i.getId());
        nVar.v(this.f30363i.getVideoUrlEncode());
        nVar.m(str);
        nVar.n(this.f30363i.getRequestId());
        nVar.k(this.f30363i.getCurrentLocalRid());
        nVar.o(this.f30363i.getRequestIdNotice());
        nVar.u(this.j);
        nVar.q(str2);
        nVar.b(CampaignEx.JSON_KEY_READY_RATE, String.valueOf(this.f30371s));
        nVar.b("url", this.f30363i.getVideoUrlEncode());
        nVar.e(4);
        DownloadRequest downloadRequest = this.f30376x;
        if (downloadRequest != null) {
            nVar.b("scenes", downloadRequest.get("scenes", ""));
            nVar.b("resumed_breakpoint", this.f30376x.get("resumed_breakpoint", ""));
        }
        int i9 = this.f30337A;
        if (i9 == 94 || i9 == 287) {
            return;
        }
        com.mbridge.msdk.foundation.db.n.a(com.mbridge.msdk.foundation.db.g.a(com.mbridge.msdk.foundation.controller.c.m().d())).a(nVar);
    }

    private int a(CampaignEx campaignEx) {
        if (campaignEx != null) {
            try {
                if (campaignEx.getAabEntity() != null) {
                    return campaignEx.getAabEntity().h3c;
                }
            } catch (Throwable th) {
                p0.b("CampaignDownLoadTask", th.getMessage());
            }
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i7, boolean z3, String str) {
        if (this.f30351P) {
            return;
        }
        try {
            this.f30351P = true;
            com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
            DownloadRequest downloadRequest = this.f30376x;
            if (downloadRequest != null) {
                eVar.a("scenes", downloadRequest.get("scenes", ""));
                eVar.a("url", this.f30365m);
                eVar.a("resumed_breakpoint", this.f30376x.get("resumed_breakpoint", ""));
                eVar.a("h3c", "");
            }
            eVar.a("resource_type", 4);
            eVar.a(BarrageMaskInfo.KEY_MASK_FILE_SIZE, Long.valueOf(this.f30364l));
            eVar.a(CampaignEx.JSON_KEY_READY_RATE, Integer.valueOf(this.f30371s));
            eVar.a("result", Integer.valueOf(i7));
            eVar.a("reason", str);
            com.mbridge.msdk.foundation.same.report.metrics.d.b().a("m_download_end", this.f30363i, eVar);
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(CampaignEx campaignEx, com.mbridge.msdk.foundation.same.report.metrics.e eVar) {
        if (this.f30350O || campaignEx == null || eVar == null) {
            return;
        }
        this.f30350O = true;
        try {
            eVar.a("resource_type", 4);
            DownloadRequest downloadRequest = this.f30376x;
            if (downloadRequest != null) {
                eVar.a("scenes", downloadRequest.get("scenes", "1"));
                eVar.a("resumed_breakpoint", this.f30376x.get("resumed_breakpoint", "2"));
            } else {
                eVar.a("scenes", "1");
                eVar.a("resumed_breakpoint", "1");
            }
            eVar.a("url", campaignEx.getVideoUrlEncode());
            eVar.a(CampaignEx.JSON_KEY_READY_RATE, Integer.valueOf(c(campaignEx)));
            com.mbridge.msdk.foundation.same.report.metrics.d.b().a("m_download_start", campaignEx, eVar);
        } catch (Exception e2) {
            p0.b("CampaignDownLoadTask", e2.getMessage());
        }
    }
}
