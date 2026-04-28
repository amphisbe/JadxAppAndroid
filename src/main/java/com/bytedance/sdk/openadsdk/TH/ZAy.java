package com.bytedance.sdk.openadsdk.TH;

import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.adjust.sdk.Constants;
import com.bykv.vk.openvk.preload.geckox.model.WebResourceResponseModel;
import com.bytedance.sdk.component.JEb.HFI;
import com.bytedance.sdk.openadsdk.core.model.VN;
import com.bytedance.sdk.openadsdk.core.model.blP;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.core.uLe;
import com.bytedance.sdk.openadsdk.core.widget.ZAy.JXf;
import com.bytedance.sdk.openadsdk.core.widget.ZAy.ys;
import com.bytedance.sdk.openadsdk.pc.QgL;
import com.bytedance.sdk.openadsdk.qQ.ed;
import com.bytedance.sdk.openadsdk.utils.Dvk;
import com.bytedance.sdk.openadsdk.utils.nZD;
import com.kuaishou.weapon.p0.bg;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ZAy {
    private static int JXf = 2;
    private static volatile ZAy ZAy = null;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private static long f18322pc = 3600000;
    private final Handler ed;
    private LinkedHashMap<Integer, SoftReference<HFI>> ys;

    public ZAy() {
        JXf = com.bytedance.sdk.openadsdk.nZD.ZAy.ZAy("pre_render_count", 2);
        long jZAy = com.bytedance.sdk.openadsdk.nZD.ZAy.ZAy("pre_render_duration", Constants.ONE_HOUR);
        f18322pc = jZAy;
        if (JXf <= 0) {
            JXf = 2;
        }
        if (jZAy <= 0) {
            f18322pc = bg.f21111s;
        }
        this.ys = new LinkedHashMap<>();
        this.ed = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: com.bytedance.sdk.openadsdk.TH.ZAy.1
            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                SoftReference softReference;
                int i7 = message.what;
                if (ZAy.this.ys == null || (softReference = (SoftReference) ZAy.this.ys.get(Integer.valueOf(i7))) == null) {
                    return false;
                }
                HFI hfi = (HFI) softReference.get();
                ZAy.this.ZAy(i7, 2, new hjQ(), hfi == null ? "" : hfi.getTag());
                return false;
            }
        });
    }

    public static boolean JXf(hjQ hjq) {
        return VN.HFI(hjq) || VN.ed(hjq) || VN.JXf(hjq);
    }

    public HFI ed(hjQ hjq) {
        if (hjq == null || TextUtils.isEmpty(hjq.qOE())) {
            return null;
        }
        String strQOE = hjq.qOE();
        if (TextUtils.isEmpty(strQOE)) {
            return null;
        }
        int iHashCode = strQOE.hashCode();
        SoftReference<HFI> softReference = this.ys.get(Integer.valueOf(iHashCode));
        if (softReference == null || softReference.get() == null) {
            return null;
        }
        HFI hfi = softReference.get();
        ZAy(hjq, hfi.getTag(), Double.valueOf((System.currentTimeMillis() / 1000) - hjq.el()).floatValue(), "web_use_pre_render");
        ZAy(iHashCode, 3, hjq, hfi.getTag());
        return hfi;
    }

    public static ZAy ZAy() {
        if (ZAy == null) {
            synchronized (ZAy.class) {
                try {
                    if (ZAy == null) {
                        ZAy = new ZAy();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return ZAy;
    }

    public void ZAy(final hjQ hjq) {
        final String str;
        if (hjq == null || !JXf(hjq)) {
            return;
        }
        blP blpNZD = hjq.nZD();
        if (blpNZD == null) {
            blpNZD = new blP();
        }
        hjq.NeL();
        if (hjq.NeL()) {
            String strQOE = hjq.qOE();
            if (TextUtils.isEmpty(strQOE)) {
                return;
            }
            final int iHashCode = strQOE.hashCode();
            if (VN.ed(hjq)) {
                str = "landingpage_split_screen";
            } else if (VN.pc(hjq)) {
                str = "landingpage_direct";
            } else if (VN.JXf(hjq)) {
                str = "landingpage_split_ceiling";
            } else {
                str = "";
            }
            LinkedHashMap<Integer, SoftReference<HFI>> linkedHashMap = this.ys;
            if (linkedHashMap == null || !linkedHashMap.containsKey(Integer.valueOf(iHashCode))) {
                HashMap map = new HashMap();
                map.put(hjq.HhT(), hjq);
                if (blpNZD.ed() == 2) {
                    ed.ZAy().ZAy((Map<String, hjQ>) map, new ed.ZAy() { // from class: com.bytedance.sdk.openadsdk.TH.ZAy.2
                        @Override // com.bytedance.sdk.openadsdk.qQ.ed.ZAy
                        public void ZAy() {
                            ZAy.this.ZAy(iHashCode, hjq, str, true);
                        }
                    }, true);
                    return;
                }
                if (blpNZD.ed() == 1) {
                    ed.ZAy().ZAy((Map<String, hjQ>) map, (ed.ZAy) null, true);
                    ZAy(iHashCode, hjq, str, true);
                } else if (blpNZD.ed() == 0) {
                    ZAy(iHashCode, hjq, str, false);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ZAy(final int i7, final hjQ hjq, final String str, final boolean z3) {
        Dvk.ZAy(new Runnable() { // from class: com.bytedance.sdk.openadsdk.TH.ZAy.3
            private ys ZAy(final HFI hfi, QgL qgL) {
                ys ysVar = new ys(uLe.ZAy(), null, hjq.dsM(), qgL, true) { // from class: com.bytedance.sdk.openadsdk.TH.ZAy.3.3
                    @Override // com.bytedance.sdk.openadsdk.core.widget.ZAy.ys, android.webkit.WebViewClient
                    public void onPageFinished(WebView webView, String str2) {
                        HFI hfi2 = hfi;
                        if (hfi2 != null) {
                            hfi2.setPreFinish(true);
                        }
                        super.onPageFinished(webView, str2);
                    }

                    @Override // com.bytedance.sdk.openadsdk.core.widget.ZAy.ys, android.webkit.WebViewClient
                    public void onPageStarted(WebView webView, String str2, Bitmap bitmap) {
                        HFI hfi2 = hfi;
                        if (hfi2 != null) {
                            hfi2.setPreStart(true);
                        }
                        super.onPageStarted(webView, str2, bitmap);
                    }

                    @Override // com.bytedance.sdk.openadsdk.core.widget.ZAy.ys, android.webkit.WebViewClient
                    public void onReceivedError(WebView webView, int i9, String str2, String str3) {
                        String strPc = ys.pc(str3);
                        boolean z7 = false;
                        boolean z10 = strPc != null && strPc.startsWith("image");
                        if (strPc != null && strPc.startsWith(TTVideoEngineInterface.FORMAT_TYPE_MP4)) {
                            z7 = true;
                        }
                        if (!z10 && !z7 && !hfi.JXf()) {
                            AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                            ZAy.this.ZAy(i7, 4, hjq, str);
                        }
                        super.onReceivedError(webView, i9, str2, str3);
                    }

                    @Override // com.bytedance.sdk.openadsdk.core.widget.ZAy.ys, android.webkit.WebViewClient
                    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
                        if (sslErrorHandler != null) {
                            AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                            ZAy.this.ZAy(i7, 4, hjq, str);
                        }
                        super.onReceivedSslError(webView, sslErrorHandler, sslError);
                    }

                    @Override // com.bytedance.sdk.openadsdk.core.widget.ZAy.ys, android.webkit.WebViewClient
                    public WebResourceResponse shouldInterceptRequest(WebView webView, String str2) {
                        try {
                            if (!z3) {
                                return super.shouldInterceptRequest(webView, str2);
                            }
                            HFI hfi2 = hfi;
                            if (hfi2 != null) {
                                hfi2.ZAy++;
                            }
                            WebResourceResponseModel webResourceResponseModelZAy = ed.ZAy().ZAy(ed.ZAy().ed(), hjq.HhT(), str2);
                            if (webResourceResponseModelZAy != null && webResourceResponseModelZAy.getWebResourceResponse() != null) {
                                HFI hfi3 = hfi;
                                if (hfi3 != null) {
                                    hfi3.ed++;
                                }
                                return webResourceResponseModelZAy.getWebResourceResponse();
                            }
                            if (hfi != null && webResourceResponseModelZAy != null && webResourceResponseModelZAy.getMsg() == 2) {
                                hfi.JXf++;
                            }
                            return super.shouldInterceptRequest(webView, str2);
                        } catch (Throwable unused) {
                            return super.shouldInterceptRequest(webView, str2);
                        }
                    }

                    @Override // com.bytedance.sdk.openadsdk.core.widget.ZAy.ys, android.webkit.WebViewClient
                    public boolean shouldOverrideUrlLoading(WebView webView, String str2) {
                        return super.shouldOverrideUrlLoading(webView, str2);
                    }
                };
                ysVar.ZAy(hjq);
                ysVar.ZAy(str);
                return ysVar;
            }

            /* JADX WARN: Removed duplicated region for block: B:31:0x00d1  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public void run() {
                /*
                    Method dump skipped, instruction units count: 384
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.TH.ZAy.AnonymousClass3.run():void");
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ZAy(int i7, int i9, hjQ hjq, String str) {
        LinkedHashMap<Integer, SoftReference<HFI>> linkedHashMap = this.ys;
        if (linkedHashMap != null && linkedHashMap.containsKey(Integer.valueOf(i7))) {
            this.ys.remove(Integer.valueOf(i7));
        }
        Handler handler = this.ed;
        if (handler != null) {
            handler.removeMessages(i7);
        }
        ZAy(hjq, str, i9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ZAy(HFI hfi, String str) {
        if (hfi == null) {
            return;
        }
        JXf.ZAy(uLe.ZAy()).ZAy(false).ed(false).ZAy(hfi.getWebView());
        hfi.setMixedContentMode(0);
        nZD.ZAy(hfi, str);
    }

    public static void ZAy(hjQ hjq, String str, final float f5, String str2) {
        com.bytedance.sdk.openadsdk.pc.JXf.ZAy(System.currentTimeMillis(), hjq, str, str2, new com.bytedance.sdk.openadsdk.GEA.JXf.ZAy() { // from class: com.bytedance.sdk.openadsdk.TH.ZAy.4
            @Override // com.bytedance.sdk.openadsdk.GEA.JXf.ZAy
            public JSONObject ZAy() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("duration", f5);
                } catch (Throwable unused) {
                }
                return jSONObject;
            }
        });
    }

    public static void ZAy(hjQ hjq, final String str, final int i7) {
        com.bytedance.sdk.openadsdk.pc.JXf.ZAy(System.currentTimeMillis(), hjq, str, "web_delete_pre_render", new com.bytedance.sdk.openadsdk.GEA.JXf.ZAy() { // from class: com.bytedance.sdk.openadsdk.TH.ZAy.5
            @Override // com.bytedance.sdk.openadsdk.GEA.JXf.ZAy
            public JSONObject ZAy() {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("reason", i7);
                    jSONObject2.put("pag_json_data", jSONObject3.toString());
                    jSONObject.put("ad_extra_data", jSONObject2.toString());
                } catch (Throwable unused) {
                }
                jSONObject2.toString();
                return jSONObject;
            }
        });
    }
}
