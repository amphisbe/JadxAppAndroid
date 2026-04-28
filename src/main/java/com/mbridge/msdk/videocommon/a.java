package com.mbridge.msdk.videocommon;

import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static ConcurrentHashMap<String, C0301a> f30320a = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static ConcurrentHashMap<String, C0301a> f30321b = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static ConcurrentHashMap<String, C0301a> f30322c = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static ConcurrentHashMap<String, C0301a> f30323d = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static ConcurrentHashMap<String, C0301a> f30324e = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static ConcurrentHashMap<String, C0301a> f30325f = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static ConcurrentHashMap<String, C0301a> f30326g = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static ConcurrentHashMap<String, C0301a> f30327h = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static ConcurrentHashMap<String, C0301a> f30328i = new ConcurrentHashMap<>();
    private static ConcurrentHashMap<String, C0301a> j = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: com.mbridge.msdk.videocommon.a$a, reason: collision with other inner class name */
    public static class C0301a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private WindVaneWebView f30329a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f30330b;

        public void a(WindVaneWebView windVaneWebView) {
            this.f30329a = windVaneWebView;
        }

        public WindVaneWebView b() {
            return this.f30329a;
        }

        public boolean c() {
            return this.f30330b;
        }

        public void a(String str) {
            WindVaneWebView windVaneWebView = this.f30329a;
            if (windVaneWebView != null) {
                windVaneWebView.setTag(str);
            }
        }

        public String a() {
            WindVaneWebView windVaneWebView = this.f30329a;
            if (windVaneWebView != null) {
                return (String) windVaneWebView.getTag();
            }
            return "";
        }

        public void a(boolean z3) {
            this.f30330b = z3;
        }
    }

    public static void a(String str, C0301a c0301a, boolean z3, boolean z7) {
        if (z3) {
            if (z7) {
                f30327h.put(str, c0301a);
                return;
            } else {
                f30326g.put(str, c0301a);
                return;
            }
        }
        if (z7) {
            j.put(str, c0301a);
        } else {
            f30328i.put(str, c0301a);
        }
    }

    public static C0301a b(String str) {
        if (f30326g.containsKey(str)) {
            return f30326g.get(str);
        }
        if (f30327h.containsKey(str)) {
            return f30327h.get(str);
        }
        if (f30328i.containsKey(str)) {
            return f30328i.get(str);
        }
        if (j.containsKey(str)) {
            return j.get(str);
        }
        return null;
    }

    public static void c(String str) {
        for (Map.Entry<String, C0301a> entry : f30326g.entrySet()) {
            if (entry.getKey().contains(str)) {
                f30326g.remove(entry.getKey());
            }
        }
    }

    public static void d(String str) {
        for (Map.Entry<String, C0301a> entry : f30327h.entrySet()) {
            if (entry.getKey().contains(str)) {
                f30327h.remove(entry.getKey());
            }
        }
    }

    public static void e(String str) {
        if (f30326g.containsKey(str)) {
            f30326g.remove(str);
        }
        if (f30328i.containsKey(str)) {
            f30328i.remove(str);
        }
        if (f30327h.containsKey(str)) {
            f30327h.remove(str);
        }
        if (j.containsKey(str)) {
            j.remove(str);
        }
    }

    public static void a(String str) {
        if (!TextUtils.isEmpty(str)) {
            for (String str2 : f30326g.keySet()) {
                if (!TextUtils.isEmpty(str2) && str2.startsWith(str)) {
                    f30326g.remove(str2);
                }
            }
        } else {
            f30326g.clear();
        }
        f30327h.clear();
    }

    public static void b(int i7, CampaignEx campaignEx) {
        if (campaignEx == null) {
            return;
        }
        try {
            String requestIdNotice = campaignEx.getRequestIdNotice();
            if (i7 == 288) {
                requestIdNotice = campaignEx.getKeyIaUrl();
            }
            if (i7 == 94) {
                if (campaignEx.isBidCampaign()) {
                    ConcurrentHashMap<String, C0301a> concurrentHashMap = f30321b;
                    if (concurrentHashMap != null) {
                        concurrentHashMap.remove(requestIdNotice);
                        return;
                    }
                    return;
                }
                ConcurrentHashMap<String, C0301a> concurrentHashMap2 = f30324e;
                if (concurrentHashMap2 != null) {
                    concurrentHashMap2.remove(requestIdNotice);
                    return;
                }
                return;
            }
            if (i7 != 287) {
                if (i7 != 288) {
                    ConcurrentHashMap<String, C0301a> concurrentHashMap3 = f30320a;
                    if (concurrentHashMap3 != null) {
                        concurrentHashMap3.remove(requestIdNotice);
                        return;
                    }
                    return;
                }
                ConcurrentHashMap<String, C0301a> concurrentHashMap4 = f30323d;
                if (concurrentHashMap4 != null) {
                    concurrentHashMap4.remove(requestIdNotice);
                    return;
                }
                return;
            }
            if (campaignEx.isBidCampaign()) {
                ConcurrentHashMap<String, C0301a> concurrentHashMap5 = f30322c;
                if (concurrentHashMap5 != null) {
                    concurrentHashMap5.remove(requestIdNotice);
                    return;
                }
                return;
            }
            ConcurrentHashMap<String, C0301a> concurrentHashMap6 = f30325f;
            if (concurrentHashMap6 != null) {
                concurrentHashMap6.remove(requestIdNotice);
            }
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
        }
    }

    public static void a() {
        f30328i.clear();
        j.clear();
    }

    public static C0301a a(int i7, CampaignEx campaignEx) {
        if (campaignEx == null) {
            return null;
        }
        try {
            String requestIdNotice = campaignEx.getRequestIdNotice();
            if (i7 == 288) {
                requestIdNotice = campaignEx.getKeyIaUrl();
            }
            if (i7 != 94) {
                if (i7 != 287) {
                    if (i7 != 288) {
                        ConcurrentHashMap<String, C0301a> concurrentHashMap = f30320a;
                        if (concurrentHashMap != null && concurrentHashMap.size() > 0) {
                            return f30320a.get(requestIdNotice);
                        }
                    } else {
                        ConcurrentHashMap<String, C0301a> concurrentHashMap2 = f30323d;
                        if (concurrentHashMap2 != null && concurrentHashMap2.size() > 0) {
                            return f30323d.get(requestIdNotice);
                        }
                    }
                } else if (campaignEx.isBidCampaign()) {
                    ConcurrentHashMap<String, C0301a> concurrentHashMap3 = f30322c;
                    if (concurrentHashMap3 != null && concurrentHashMap3.size() > 0) {
                        return f30322c.get(requestIdNotice);
                    }
                } else {
                    ConcurrentHashMap<String, C0301a> concurrentHashMap4 = f30325f;
                    if (concurrentHashMap4 != null && concurrentHashMap4.size() > 0) {
                        return f30325f.get(requestIdNotice);
                    }
                }
            } else if (campaignEx.isBidCampaign()) {
                ConcurrentHashMap<String, C0301a> concurrentHashMap5 = f30321b;
                if (concurrentHashMap5 != null && concurrentHashMap5.size() > 0) {
                    return f30321b.get(requestIdNotice);
                }
            } else {
                ConcurrentHashMap<String, C0301a> concurrentHashMap6 = f30324e;
                if (concurrentHashMap6 != null && concurrentHashMap6.size() > 0) {
                    return f30324e.get(requestIdNotice);
                }
            }
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
        }
        return null;
    }

    public static void b(int i7, String str, C0301a c0301a) {
        try {
            if (i7 == 94) {
                if (f30324e == null) {
                    f30324e = new ConcurrentHashMap<>();
                }
                f30324e.put(str, c0301a);
            } else if (i7 == 287) {
                if (f30325f == null) {
                    f30325f = new ConcurrentHashMap<>();
                }
                f30325f.put(str, c0301a);
            } else if (i7 != 288) {
                if (f30320a == null) {
                    f30320a = new ConcurrentHashMap<>();
                }
                f30320a.put(str, c0301a);
            } else {
                if (f30323d == null) {
                    f30323d = new ConcurrentHashMap<>();
                }
                f30323d.put(str, c0301a);
            }
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
        }
    }

    public static void a(int i7, String str, C0301a c0301a) {
        try {
            if (i7 == 94) {
                if (f30321b == null) {
                    f30321b = new ConcurrentHashMap<>();
                }
                f30321b.put(str, c0301a);
            } else {
                if (i7 != 287) {
                    return;
                }
                if (f30322c == null) {
                    f30322c = new ConcurrentHashMap<>();
                }
                f30322c.put(str, c0301a);
            }
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
        }
    }
}
