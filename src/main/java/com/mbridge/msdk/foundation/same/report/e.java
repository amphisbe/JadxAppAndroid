package com.mbridge.msdk.foundation.same.report;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.applovin.impl.N;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.db.BatchReportDao;
import com.mbridge.msdk.foundation.tools.l0;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.foundation.tools.r0;
import com.mbridge.msdk.foundation.tools.x0;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultLoadControl;
import com.mbridge.msdk.tracker.p;
import com.mbridge.msdk.tracker.x;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Stack;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f25702l = "e";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static String f25703m = "roas";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static volatile e f25704n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private AtomicInteger f25705a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private BatchReportDao f25706b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f25707c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f25708d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f25709e = com.mbridge.msdk.foundation.same.net.utils.d.h().f25615O;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile int f25710f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f25711g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Executor f25712h = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Handler f25713i;
    private Stack<Long> j;
    private com.mbridge.msdk.tracker.m k;

    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i7 = message.what;
            if (i7 == 1) {
                Bundle data = message.getData();
                if (e.this.f25713i == null || e.this.f25706b == null || data == null) {
                    return;
                }
                e.this.f25713i.removeMessages(2);
                long jCurrentTimeMillis = System.currentTimeMillis();
                ArrayList<BatchReportMessage> batchReportMessages = e.this.f25706b.getBatchReportMessages(jCurrentTimeMillis, 2);
                e.this.b(batchReportMessages, jCurrentTimeMillis);
                e.this.f25705a.set(0);
                String str = e.f25702l;
                StringBuilder sb2 = new StringBuilder("超时上报触发了，需要上报的数据： ");
                sb2.append(batchReportMessages != null ? batchReportMessages.size() : 0);
                p0.a(str, sb2.toString());
                return;
            }
            if (i7 == 2) {
                Bundle data2 = message.getData();
                if (e.this.f25713i == null || e.this.f25706b == null || data2 == null) {
                    return;
                }
                e.this.f25713i.removeMessages(1);
                long j = data2.getLong("last_report_time");
                ArrayList<BatchReportMessage> batchReportMessages2 = e.this.f25706b.getBatchReportMessages(j, 2);
                e.this.b(batchReportMessages2, j);
                String str2 = e.f25702l;
                StringBuilder sb3 = new StringBuilder("队列上报触发了，需要上报的数据： ");
                sb3.append(batchReportMessages2 != null ? batchReportMessages2.size() : 0);
                p0.a(str2, sb3.toString());
                return;
            }
            if (i7 == 3) {
                Bundle data3 = message.getData();
                if (data3 != null) {
                    e.this.a((ArrayList<BatchReportMessage>) data3.getParcelableArrayList("report_message"), data3.getLong("last_report_time"));
                    return;
                }
                return;
            }
            if (i7 != 4) {
                return;
            }
            Bundle data4 = message.getData();
            if (e.this.f25713i == null || e.this.f25706b == null || data4 == null || !e.this.f25711g) {
                return;
            }
            e.this.f25713i.removeMessages(4);
            ArrayList<BatchReportMessage> batchReportMessages3 = e.this.f25706b.getBatchReportMessages(System.currentTimeMillis(), 2);
            if (batchReportMessages3 != null && batchReportMessages3.size() > 0) {
                for (int i9 = 0; i9 < batchReportMessages3.size(); i9++) {
                    BatchReportMessage batchReportMessage = batchReportMessages3.get(i9);
                    e.this.a(batchReportMessage.getReportMessage(), batchReportMessage.getTimestamp());
                }
            }
            String str3 = e.f25702l;
            StringBuilder sb4 = new StringBuilder("切换上报lib，需要上报的数据： ");
            sb4.append(batchReportMessages3 != null ? batchReportMessages3.size() : 0);
            p0.a(str3, sb4.toString());
        }
    }

    public class b extends com.mbridge.msdk.foundation.same.report.net.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f25715b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ArrayList f25716c;

        public b(long j, ArrayList arrayList) {
            this.f25715b = j;
            this.f25716c = arrayList;
        }

        @Override // com.mbridge.msdk.foundation.same.report.net.b
        public void a(String str) {
            Stack stack;
            N.C("批量上报失败： ", str, e.f25702l);
            e.this.a(2, str);
            synchronized (e.this.j) {
                try {
                    e.this.j.add(Long.valueOf(this.f25715b));
                    if (e.this.f25706b != null) {
                        e.this.f25706b.updateMessagesReportState(this.f25716c);
                    }
                    if (e.this.j.size() >= 5) {
                        p0.a(e.f25702l, "批量上报失败，上报失败的数据超过阈值");
                        try {
                            try {
                                e.this.j.pop();
                                long jLongValue = ((Long) e.this.j.pop()).longValue();
                                e.this.j.clear();
                                if (e.this.f25706b != null) {
                                    e.this.f25706b.deleteBatchReportMessagesByTimestamp(jLongValue);
                                }
                                stack = e.this.j;
                            } catch (Exception e2) {
                                p0.b(e.f25702l, e2.getMessage());
                                stack = e.this.j;
                            }
                            stack.clear();
                        } catch (Throwable th) {
                            e.this.j.clear();
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // com.mbridge.msdk.foundation.same.report.net.b
        public void b(String str) {
            p0.a(e.f25702l, "批量上报成功");
            e.this.a(1, "");
            try {
                if (e.this.f25706b != null) {
                    e.this.f25706b.deleteBatchReportMessagesByTimestamp(this.f25715b);
                }
            } catch (Exception e2) {
                p0.b(e.f25702l, e2.getMessage());
            }
            synchronized (e.this.j) {
                e.this.j.clear();
            }
        }
    }

    public class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f25718a;

        public c(String str) {
            this.f25718a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (e.this.f25706b == null) {
                return;
            }
            p0.a(e.f25702l, "接收到上报数据： " + this.f25718a);
            if (!e.this.f25711g) {
                if (e.this.f25710f != 1) {
                    e.this.c(this.f25718a);
                }
            } else {
                e.this.a(this.f25718a, 0L);
                if (((Integer) x0.a(com.mbridge.msdk.foundation.controller.c.m().d(), "roas_use_event", 0)).intValue() == 0) {
                    x0.b(com.mbridge.msdk.foundation.controller.c.m().d(), "roas_use_event", 1);
                    e.this.f25713i.sendEmptyMessage(4);
                }
            }
        }
    }

    private e() {
        d();
    }

    public static synchronized e c() {
        try {
            if (f25704n == null) {
                f25704n = new e();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f25704n;
    }

    private void d() {
        com.mbridge.msdk.setting.a aVarJ;
        com.mbridge.msdk.setting.g gVarH = N.h(com.mbridge.msdk.setting.h.b());
        if (gVarH != null && (aVarJ = gVarH.j()) != null) {
            this.f25707c = aVarJ.a();
            this.f25708d = ((long) aVarJ.c()) * 1000;
            this.f25709e = com.mbridge.msdk.foundation.same.net.utils.d.h().f25615O;
            this.f25710f = aVarJ.b();
            boolean z3 = aVarJ.d() == 1;
            this.f25711g = z3;
            if (z3 && this.f25710f != 1) {
                int iB = r0.a().b("bcp", "type", r0.a().b("t_r_t", 1));
                if (iB != 0 && iB != 1) {
                    iB = 0;
                }
                this.k = com.mbridge.msdk.tracker.m.a(f25703m, com.mbridge.msdk.foundation.controller.c.m().d(), new x.b().a(new d()).a(new n()).a(iB, a(iB)).a(r0.a().b("t_m_e_t", 604800000)).b(r0.a().b("t_m_e_s", 50)).d(r0.a().b("t_m_r_c", 50)).c(r0.a().b("t_m_t", DefaultLoadControl.DEFAULT_MIN_BUFFER_MS)).e(r0.a().b("t_m_r_t_s", 1)).a());
                JSONObject jSONObjectB = com.mbridge.msdk.foundation.same.report.c.b();
                try {
                    jSONObjectB.put(TTVideoEngineInterface.PLAY_API_KEY_DEVICETYPE, l0.E(com.mbridge.msdk.foundation.controller.c.m().d()) ? "pad" : "phone");
                    if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_OTHER)) {
                        jSONObjectB.put(com.mbridge.msdk.foundation.same.net.wrapper.e.j, l0.u());
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                this.k.a(jSONObjectB);
                this.k.h();
            }
        }
        p0.a(f25702l, "初始化批量上报： " + this.f25709e + " " + this.f25707c + " " + this.f25708d + " " + this.f25710f);
        this.f25705a = new AtomicInteger(0);
        this.j = new Stack<>();
        this.f25706b = BatchReportDao.getInstance(com.mbridge.msdk.foundation.controller.c.m().d());
        HandlerThread handlerThread = new HandlerThread("mb_revenue_batch_report_thread");
        handlerThread.start();
        this.f25713i = new a(handlerThread.getLooper());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(ArrayList<BatchReportMessage> arrayList, long j) {
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        Message messageObtain = Message.obtain();
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("report_message", arrayList);
        bundle.putLong("last_report_time", j);
        messageObtain.setData(bundle);
        messageObtain.what = 3;
        this.f25713i.sendMessage(messageObtain);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(String str) {
        this.f25706b.addReportMessage(str, 2);
        Handler handler = this.f25713i;
        if (handler != null && !handler.hasMessages(1)) {
            Message messageObtain = Message.obtain();
            messageObtain.what = 1;
            this.f25713i.sendMessageDelayed(messageObtain, this.f25708d);
        }
        if (this.f25705a.incrementAndGet() < this.f25707c || this.f25713i == null) {
            return;
        }
        Message messageObtain2 = Message.obtain();
        Bundle bundle = new Bundle();
        bundle.putLong("last_report_time", System.currentTimeMillis());
        messageObtain2.setData(bundle);
        messageObtain2.what = 2;
        this.f25713i.sendMessage(messageObtain2);
        this.f25705a.set(0);
    }

    private p a(int i7) {
        if (i7 == 1) {
            return new p(new m((byte) 2), com.mbridge.msdk.foundation.same.net.utils.d.h().f25642l, com.mbridge.msdk.foundation.same.net.utils.d.h().f25646p);
        }
        return new p(new com.mbridge.msdk.tracker.network.toolbox.h(), com.mbridge.msdk.foundation.same.net.utils.d.h().f25615O, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(ArrayList<BatchReportMessage> arrayList, long j) {
        if (arrayList != null && arrayList.size() > 0) {
            p0.a(f25702l, "需要上报的数据条数： " + arrayList.size());
            Context contextD = com.mbridge.msdk.foundation.controller.c.m().d();
            if (contextD == null) {
                return;
            }
            com.mbridge.msdk.foundation.same.net.wrapper.e eVarA = j.a(contextD);
            eVarA.a(MBridgeConstans.APP_ID, com.mbridge.msdk.foundation.controller.c.m().b());
            eVarA.a("m_sdk", "msdk");
            eVarA.a("lqswt", String.valueOf(1));
            eVarA.a(TTVideoEngineInterface.PLAY_API_KEY_DEVICETYPE, l0.E(contextD) ? "pad" : "phone");
            if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_OTHER)) {
                eVarA.a(com.mbridge.msdk.foundation.same.net.wrapper.e.j, l0.u());
            }
            StringBuilder sb2 = new StringBuilder();
            int size = arrayList.size();
            for (int i7 = 0; i7 < size; i7++) {
                try {
                    BatchReportMessage batchReportMessage = arrayList.get(i7);
                    if (batchReportMessage != null) {
                        sb2.append(batchReportMessage.getReportMessage() + "&ts=" + batchReportMessage.getTimestamp());
                        if (i7 >= 0 && i7 < size - 1) {
                            sb2.append("\n");
                        }
                    }
                } catch (Throwable th) {
                    p0.b(f25702l, th.getMessage());
                }
            }
            try {
                String strEncode = URLEncoder.encode(sb2.toString(), "utf-8");
                eVarA.a("data", strEncode);
                p0.a(f25702l, "需要批量上报的数据： " + strEncode);
                com.mbridge.msdk.foundation.same.report.net.a aVar = new com.mbridge.msdk.foundation.same.report.net.a(com.mbridge.msdk.foundation.controller.c.m().d());
                a(0, "");
                aVar.post(0, this.f25709e, eVarA, new b(j, arrayList), "roas", 60000L);
                return;
            } catch (Exception e2) {
                p0.b(f25702l, e2.getMessage());
                return;
            }
        }
        p0.a(f25702l, "需要上报的数据条数： 0");
    }

    public void b() {
        Handler handler = this.f25713i;
        if (handler == null || handler.hasMessages(1) || this.f25710f == 1 || this.f25711g) {
            return;
        }
        Message messageObtain = Message.obtain();
        messageObtain.what = 1;
        this.f25713i.sendMessageDelayed(messageObtain, 5000L);
    }

    public synchronized void b(String str) {
        Executor executor;
        try {
            if (this.f25710f == 1) {
                return;
            }
            c cVar = new c(str);
            if (com.mbridge.msdk.foundation.controller.d.a().e() && (executor = this.f25712h) != null) {
                executor.execute(cVar);
            } else {
                cVar.run();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, long j) {
        if (this.k != null) {
            com.mbridge.msdk.tracker.e eVar = new com.mbridge.msdk.tracker.e("roas");
            eVar.a(true);
            if (j != 0) {
                eVar.c(j);
            }
            eVar.a(1);
            try {
                eVar.a(a(str));
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            this.k.d(eVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i7, String str) {
        com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
        eVar.a("state", Integer.valueOf(i7));
        if (i7 == 2) {
            eVar.a("reason", str);
        }
        com.mbridge.msdk.foundation.same.report.metrics.c cVar = new com.mbridge.msdk.foundation.same.report.metrics.c();
        cVar.a("m_ad_rev_s_s", eVar);
        com.mbridge.msdk.foundation.same.report.metrics.d.b().a("m_ad_rev_s_s", cVar);
    }

    private JSONObject a(String str) {
        JSONObject jSONObject = new JSONObject();
        if (TextUtils.isEmpty(str)) {
            return jSONObject;
        }
        try {
            for (String str2 : str.split("&")) {
                String[] strArrSplit = str2.split("=");
                if (strArrSplit.length == 2) {
                    jSONObject.put(strArrSplit[0], strArrSplit[1]);
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return jSONObject;
    }
}
