package com.bytedance.sdk.openadsdk.pc.ZAy;

import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.vodsetting.Module;
import com.vungle.ads.internal.signals.SignalManager;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class HFI {
    public static AtomicInteger ZAy = new AtomicInteger(0);
    public static AtomicInteger ed = new AtomicInteger(0);
    public static AtomicInteger JXf = new AtomicInteger(0);

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    public static AtomicInteger f18654pc = new AtomicInteger(0);
    public static AtomicInteger ys = new AtomicInteger(0);
    public static AtomicInteger HFI = new AtomicInteger(0);
    public static AtomicInteger qQ = new AtomicInteger(0);
    public static AtomicInteger CjQ = new AtomicInteger(0);
    public static AtomicInteger JEb = new AtomicInteger(0);

    public static void JXf() {
        try {
            com.bytedance.sdk.openadsdk.multipro.pc.ZAy.ZAy("tt_sdk_event_get_ad", "get_ad_event_key", pc().toString());
        } catch (Throwable unused) {
        }
    }

    public static void ZAy() {
        try {
            long jZAy = com.bytedance.sdk.openadsdk.multipro.pc.ZAy.ZAy("tt_sdk_event_get_ad", "get_ad_event_time_key", 0L);
            if (jZAy > 0 && System.currentTimeMillis() - jZAy >= SignalManager.TWENTY_FOUR_HOURS_MILLIS) {
                ed();
                com.bytedance.sdk.openadsdk.multipro.pc.ZAy.ZAy("tt_sdk_event_get_ad", "get_ad_event_time_key", Long.valueOf(System.currentTimeMillis()));
                return;
            }
            if (jZAy <= 0 || jZAy > System.currentTimeMillis()) {
                com.bytedance.sdk.openadsdk.multipro.pc.ZAy.ZAy("tt_sdk_event_get_ad", "get_ad_event_time_key", Long.valueOf(System.currentTimeMillis()));
            }
            JSONObject jSONObject = new JSONObject(com.bytedance.sdk.openadsdk.multipro.pc.ZAy.ed("tt_sdk_event_get_ad", "get_ad_event_key", ""));
            int iOptInt = jSONObject.optInt("load_get_ad_version", 0);
            if (iOptInt >= 5702 && (iOptInt < 5800 || iOptInt >= 5802)) {
                ZAy.addAndGet(jSONObject.optInt("load_times"));
                ed.addAndGet(jSONObject.optInt("load_success"));
                JXf.addAndGet(jSONObject.optInt("load_fail"));
                f18654pc.addAndGet(jSONObject.optInt("load_success_and_parse_success"));
                ys.addAndGet(jSONObject.optInt("load_success_and_parse_fail"));
                HFI.addAndGet(jSONObject.optInt("load_success_and_no_ad"));
                qQ.addAndGet(jSONObject.optInt("load_fail_by_no_net"));
                CjQ.addAndGet(jSONObject.optInt("load_fail_by_io"));
                JEb.addAndGet(jSONObject.optInt("load_fail_in_background"));
                return;
            }
            com.bytedance.sdk.openadsdk.multipro.pc.ZAy.ZAy("tt_sdk_event_get_ad");
        } catch (Throwable unused) {
        }
    }

    public static void ed() {
        try {
            com.bytedance.sdk.openadsdk.GEA.JXf.ZAy().ZAy("pangle_sdk_get_ad_track", com.bytedance.sdk.openadsdk.multipro.pc.ZAy.ed("tt_sdk_event_get_ad", "get_ad_event_key", ""));
            com.bytedance.sdk.openadsdk.multipro.pc.ZAy.ZAy("tt_sdk_event_get_ad");
        } catch (Throwable unused) {
        }
    }

    public static JSONObject pc() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("load_times", ZAy.get());
            jSONObject.put("load_success", ed.get());
            jSONObject.put("load_fail", JXf.get());
            jSONObject.put("load_fail_in_background", JEb.get());
            jSONObject.put("load_success_and_parse_success", f18654pc.get());
            jSONObject.put("load_success_and_parse_fail", ys.get());
            jSONObject.put("load_success_and_no_ad", HFI.get());
            jSONObject.put("load_fail_by_no_net", qQ.get());
            jSONObject.put("load_fail_by_io", CjQ.get());
            jSONObject.put("load_get_ad_version", 7502);
            return jSONObject;
        } catch (Throwable unused) {
            return new JSONObject();
        }
    }

    public static void ys() {
        try {
            if (DeviceUtils.ed()) {
                return;
            }
            JEb.incrementAndGet();
        } catch (Throwable unused) {
        }
    }

    public static void ZAy(int i7, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(Module.ResponseKey.Code, i7);
            jSONObject.put("msg", str);
            com.bytedance.sdk.openadsdk.GEA.JXf.ZAy().ZAy("pangle_sdk_client_load_error", jSONObject);
        } catch (Throwable unused) {
        }
    }
}
