package com.bytedance.sdk.openadsdk.pc;

import com.bytedance.sdk.openadsdk.pc.JXf.ZAy;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class ed {
    public static final String ZAy = ZAy.InterfaceC0146ZAy.ZAy;
    public static final String ed = ZAy.InterfaceC0146ZAy.ed;
    public static final String JXf = ZAy.InterfaceC0146ZAy.JXf;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    public static final String f18661pc = ZAy.InterfaceC0146ZAy.f18643pc;
    public static final String ys = ZAy.InterfaceC0146ZAy.ys;
    public static final String HFI = ZAy.InterfaceC0146ZAy.HFI;
    public static final Set<String> qQ = new HashSet(Arrays.asList(CampaignEx.JSON_NATIVE_VIDEO_CLICK, "show", "insight_log"));

    public static class ZAy {
        public static String JXf = "direct";
        public static String ZAy = "openDetailPage";
        public static String ed = "openAdLandPageLinks";

        /* JADX INFO: renamed from: pc, reason: collision with root package name */
        public static String f18662pc = "saLandingPageLinks";
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.pc.ed$ed, reason: collision with other inner class name */
    public static class C0150ed {
        public static int JXf = 100;
        public static int ZAy = 1;
        public static int ed = 2;
    }

    public static boolean ZAy(String str) {
        return "embeded_ad".equals(str) || "banner_ad".equals(str) || "interaction".equals(str) || "slide_banner_ad".equals(str);
    }
}
