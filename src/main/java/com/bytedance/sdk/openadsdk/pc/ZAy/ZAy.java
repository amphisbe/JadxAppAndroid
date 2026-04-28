package com.bytedance.sdk.openadsdk.pc.ZAy;

/* JADX INFO: loaded from: classes2.dex */
public class ZAy {
    public static final ed ZAy = new ed(0);
    public static final ed ed = new ed(1);
    public static final ed JXf = new ed(2);

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    public static final ed f18656pc = new ed(0);
    public static final ed ys = new ed(1);
    public static final ed HFI = new ed(2);

    public static void ZAy(ed edVar, boolean z3, int i7, long j) {
        try {
            edVar.qQ.getAndSet(true);
            if (z3) {
                edVar.ZAy.incrementAndGet();
                edVar.JXf.addAndGet(j);
                return;
            }
            edVar.ed.incrementAndGet();
            Integer num = edVar.HFI.get(Integer.valueOf(i7));
            if (num != null) {
                edVar.HFI.put(Integer.valueOf(i7), Integer.valueOf(num.intValue() + 1));
            } else {
                edVar.HFI.put(Integer.valueOf(i7), 1);
            }
        } catch (Throwable unused) {
        }
    }

    public static void ed() {
        try {
            com.bytedance.sdk.openadsdk.GEA.JXf.ed("net_upload_monitor", com.bytedance.sdk.openadsdk.multipro.pc.ZAy.ed("tt_sdk_event_net_ad", "tt_sdk_event_net_ad", ""));
            com.bytedance.sdk.openadsdk.multipro.pc.ZAy.ZAy("tt_sdk_event_net_ad");
            com.bytedance.sdk.openadsdk.GEA.JXf.ed("net_upload_monitor", com.bytedance.sdk.openadsdk.multipro.pc.ZAy.ed("tt_sdk_event_net_state", "tt_sdk_event_net_state", ""));
            com.bytedance.sdk.openadsdk.multipro.pc.ZAy.ZAy("tt_sdk_event_net_state");
            com.bytedance.sdk.openadsdk.GEA.JXf.ed("net_upload_monitor", com.bytedance.sdk.openadsdk.multipro.pc.ZAy.ed("tt_sdk_event_net_trail", "tt_sdk_event_net_trail", ""));
            com.bytedance.sdk.openadsdk.multipro.pc.ZAy.ZAy("tt_sdk_event_net_trail");
            com.bytedance.sdk.openadsdk.GEA.JXf.ed("db_upload_monitor", com.bytedance.sdk.openadsdk.multipro.pc.ZAy.ed("tt_sdk_event_db_ad", "tt_sdk_event_db_ad", ""));
            com.bytedance.sdk.openadsdk.multipro.pc.ZAy.ZAy("tt_sdk_event_db_ad");
            com.bytedance.sdk.openadsdk.GEA.JXf.ed("db_upload_monitor", com.bytedance.sdk.openadsdk.multipro.pc.ZAy.ed("tt_sdk_event_db_state", "tt_sdk_event_db_state", ""));
            com.bytedance.sdk.openadsdk.multipro.pc.ZAy.ZAy("tt_sdk_event_db_state");
            com.bytedance.sdk.openadsdk.GEA.JXf.ed("db_upload_monitor", com.bytedance.sdk.openadsdk.multipro.pc.ZAy.ed("tt_sdk_event_db_trail", "tt_sdk_event_db_trail", ""));
            com.bytedance.sdk.openadsdk.multipro.pc.ZAy.ZAy("tt_sdk_event_db_trail");
        } catch (Throwable unused) {
        }
    }

    public static void ZAy(ed edVar, boolean z3) {
        try {
            edVar.qQ.getAndSet(true);
            if (z3) {
                edVar.ZAy.incrementAndGet();
            } else {
                edVar.ed.incrementAndGet();
            }
        } catch (Throwable unused) {
        }
    }

    public static void ZAy(ed edVar) {
        try {
            edVar.qQ.getAndSet(true);
            edVar.ys.incrementAndGet();
        } catch (Throwable unused) {
        }
    }

    public static void ZAy() {
        try {
            ed edVar = ZAy;
            if (edVar.qQ.get()) {
                com.bytedance.sdk.openadsdk.multipro.pc.ZAy.ZAy("tt_sdk_event_net_ad", "tt_sdk_event_net_ad", edVar.ZAy().toString());
            }
            ed edVar2 = ed;
            if (edVar2.qQ.get()) {
                com.bytedance.sdk.openadsdk.multipro.pc.ZAy.ZAy("tt_sdk_event_net_state", "tt_sdk_event_net_state", edVar2.ZAy().toString());
            }
            ed edVar3 = JXf;
            if (edVar3.qQ.get()) {
                com.bytedance.sdk.openadsdk.multipro.pc.ZAy.ZAy("tt_sdk_event_net_trail", "tt_sdk_event_net_trail", edVar3.ZAy().toString());
            }
            ed edVar4 = f18656pc;
            if (edVar4.qQ.get()) {
                com.bytedance.sdk.openadsdk.multipro.pc.ZAy.ZAy("tt_sdk_event_db_ad", "tt_sdk_event_db_ad", edVar4.ed().toString());
            }
            ed edVar5 = ys;
            if (edVar5.qQ.get()) {
                com.bytedance.sdk.openadsdk.multipro.pc.ZAy.ZAy("tt_sdk_event_db_state", "tt_sdk_event_db_state", edVar5.ed().toString());
            }
            ed edVar6 = HFI;
            if (edVar6.qQ.get()) {
                com.bytedance.sdk.openadsdk.multipro.pc.ZAy.ZAy("tt_sdk_event_db_trail", "tt_sdk_event_db_trail", edVar6.ed().toString());
            }
        } catch (Throwable unused) {
        }
    }
}
