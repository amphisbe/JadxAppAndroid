package com.bytedance.sdk.component.adexpress.ys;

import android.content.Context;
import android.content.MutableContextWrapper;
import android.text.TextUtils;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.bytedance.sdk.component.JEb.HFI;
import com.bytedance.sdk.component.ZAy.zJF;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class ys {
    private static int CjQ = 10;
    private static int HFI = 10;
    private static volatile ys JEb;
    private static final byte[] ys = new byte[0];
    private final AtomicBoolean qQ = new AtomicBoolean(false);
    private List<HFI> ZAy = new ArrayList();
    private List<HFI> ed = new ArrayList();
    private Map<Integer, JXf> JXf = new HashMap();

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private Map<Integer, pc> f18233pc = new HashMap();

    private ys() {
        com.bytedance.sdk.component.adexpress.ZAy.ZAy.JXf JXf = com.bytedance.sdk.component.adexpress.ZAy.ZAy.ZAy.ZAy().JXf();
        if (JXf != null) {
            HFI = JXf.cMH();
            CjQ = JXf.par();
        }
    }

    public static ys ZAy() {
        if (JEb == null) {
            synchronized (ys.class) {
                try {
                    if (JEb == null) {
                        JEb = new ys();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return JEb;
    }

    private void qQ(HFI hfi) {
        try {
            hfi.removeAllViews();
            hfi.qQ();
            hfi.setWebChromeClient(null);
            hfi.setWebViewClient(null);
            hfi.setDownloadListener(null);
            hfi.setJavaScriptEnabled(true);
            hfi.setCacheMode(-1);
            hfi.setSupportZoom(false);
            hfi.setUseWideViewPort(true);
            hfi.setJavaScriptCanOpenWindowsAutomatically(true);
            hfi.setDomStorageEnabled(true);
            hfi.setBuiltInZoomControls(false);
            hfi.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NORMAL);
            hfi.setLoadWithOverviewMode(false);
            hfi.setDefaultTextEncodingName("UTF-8");
            hfi.setDefaultFontSize(16);
        } catch (Throwable unused) {
        }
    }

    public void HFI(HFI hfi) {
        if (hfi == null) {
            return;
        }
        JXf jXf = this.JXf.get(Integer.valueOf(hfi.hashCode()));
        if (jXf != null) {
            jXf.ZAy(null);
        }
        hfi.b_("SDK_INJECT_GLOBAL");
    }

    public void JXf(HFI hfi) {
        if (hfi == null) {
            return;
        }
        qQ(hfi);
        hfi.b_("SDK_INJECT_GLOBAL");
        HFI(hfi);
        pc(hfi);
    }

    public void ed(HFI hfi) {
        if (hfi == null) {
            return;
        }
        qQ(hfi);
        hfi.b_("SDK_INJECT_GLOBAL");
        HFI(hfi);
        ZAy(hfi);
    }

    public void pc(HFI hfi) {
        if (hfi == null) {
            return;
        }
        if (this.ZAy.size() >= HFI) {
            try {
                Context context = hfi.getContext();
                if (context instanceof MutableContextWrapper) {
                    ((MutableContextWrapper) context).setBaseContext(context.getApplicationContext());
                }
                hfi.NJ();
                return;
            } catch (Throwable th) {
                th.getMessage();
                return;
            }
        }
        if (this.ZAy.contains(hfi)) {
            return;
        }
        try {
            Context context2 = hfi.getContext();
            if (context2 instanceof MutableContextWrapper) {
                ((MutableContextWrapper) context2).setBaseContext(context2.getApplicationContext());
                hfi.setRecycler(true);
                this.ZAy.add(hfi);
                JXf();
            }
        } catch (Throwable th2) {
            JXf();
            th2.getMessage();
        }
    }

    public boolean ys(HFI hfi) {
        if (hfi == null) {
            return false;
        }
        try {
            Context context = hfi.getContext();
            if (context instanceof MutableContextWrapper) {
                ((MutableContextWrapper) context).setBaseContext(context.getApplicationContext());
            }
            hfi.NJ();
            return true;
        } catch (Throwable th) {
            th.getMessage();
            return true;
        }
    }

    public int JXf() {
        return this.ZAy.size();
    }

    public HFI ed(Context context, String str) {
        if (JXf() <= 0) {
            return null;
        }
        if (com.bytedance.sdk.component.adexpress.pc.ys.ZAy(str) && JXf() <= 1) {
            JXf();
            return null;
        }
        HFI hfiRemove = this.ZAy.remove(0);
        if (hfiRemove == null) {
            return null;
        }
        try {
            Context context2 = hfiRemove.getContext();
            if (context2 instanceof MutableContextWrapper) {
                ((MutableContextWrapper) context2).setBaseContext(context.getApplicationContext());
                hfiRemove.setRecycler(false);
                JXf();
            }
            return hfiRemove;
        } catch (Throwable unused) {
            JXf();
            return null;
        }
    }

    public HFI ZAy(Context context, String str) {
        if (pc() <= 0) {
            return null;
        }
        if (com.bytedance.sdk.component.adexpress.pc.ys.ZAy(str) && pc() <= 1) {
            pc();
            return null;
        }
        HFI hfiRemove = this.ed.remove(0);
        if (hfiRemove == null) {
            return null;
        }
        try {
            Context context2 = hfiRemove.getContext();
            if (context2 instanceof MutableContextWrapper) {
                ((MutableContextWrapper) context2).setBaseContext(context.getApplicationContext());
                hfiRemove.setRecycler(false);
                pc();
            }
            return hfiRemove;
        } catch (Throwable unused) {
            pc();
            return null;
        }
    }

    public void ed() {
        for (HFI hfi : this.ZAy) {
            if (hfi != null) {
                try {
                    Context context = hfi.getContext();
                    if (context instanceof MutableContextWrapper) {
                        ((MutableContextWrapper) context).setBaseContext(context.getApplicationContext());
                    }
                    hfi.NJ();
                } catch (Throwable th) {
                    th.getMessage();
                }
            }
        }
        this.ZAy.clear();
        for (HFI hfi2 : this.ed) {
            if (hfi2 != null) {
                try {
                    Context context2 = hfi2.getContext();
                    if (context2 instanceof MutableContextWrapper) {
                        ((MutableContextWrapper) context2).setBaseContext(context2.getApplicationContext());
                    }
                    hfi2.NJ();
                } catch (Throwable th2) {
                    th2.getMessage();
                }
            }
        }
        this.ed.clear();
    }

    public int pc() {
        return this.ed.size();
    }

    public void ZAy(HFI hfi) {
        if (hfi == null) {
            return;
        }
        if (this.ed.size() >= CjQ) {
            try {
                Context context = hfi.getContext();
                if (context instanceof MutableContextWrapper) {
                    ((MutableContextWrapper) context).setBaseContext(context.getApplicationContext());
                }
                hfi.NJ();
                return;
            } catch (Throwable th) {
                th.getMessage();
                return;
            }
        }
        if (this.ed.contains(hfi)) {
            return;
        }
        try {
            Context context2 = hfi.getContext();
            if (context2 instanceof MutableContextWrapper) {
                ((MutableContextWrapper) context2).setBaseContext(context2.getApplicationContext());
                hfi.setRecycler(true);
                this.ed.add(hfi);
                pc();
            }
        } catch (Throwable th2) {
            pc();
            th2.getMessage();
        }
    }

    public void ed(int i7) {
        synchronized (ys) {
            CjQ = i7;
        }
    }

    public void ZAy(HFI hfi, ed edVar) {
        if (hfi == null || edVar == null) {
            return;
        }
        JXf jXf = this.JXf.get(Integer.valueOf(hfi.hashCode()));
        if (jXf != null) {
            jXf.ZAy(edVar);
        } else {
            jXf = new JXf(edVar);
            this.JXf.put(Integer.valueOf(hfi.hashCode()), jXf);
        }
        hfi.ZAy(jXf, "SDK_INJECT_GLOBAL");
    }

    public void ZAy(WebView webView, zJF zjf, String str) {
        if (webView == null || zjf == null || TextUtils.isEmpty(str)) {
            return;
        }
        pc pcVar = this.f18233pc.get(Integer.valueOf(webView.hashCode()));
        if (pcVar != null) {
            pcVar.ZAy(zjf);
        } else {
            pcVar = new pc(zjf);
            this.f18233pc.put(Integer.valueOf(webView.hashCode()), pcVar);
        }
        webView.addJavascriptInterface(pcVar, str);
    }

    public void ZAy(WebView webView, String str) {
        if (webView == null || TextUtils.isEmpty(str)) {
            return;
        }
        pc pcVar = this.f18233pc.get(Integer.valueOf(webView.hashCode()));
        if (pcVar != null) {
            pcVar.ZAy(null);
        }
        webView.removeJavascriptInterface(str);
    }

    public void ZAy(int i7) {
        synchronized (ys) {
            HFI = i7;
        }
    }
}
