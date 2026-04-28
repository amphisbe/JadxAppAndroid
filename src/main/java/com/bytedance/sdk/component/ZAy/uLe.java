package com.bytedance.sdk.component.ZAy;

import android.webkit.WebView;
import com.bytedance.sdk.component.ZAy.pc;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class uLe {
    static lw ZAy;
    private volatile boolean HFI;
    private final WebView JXf;
    private final ZAy ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final cMH f18158pc;
    private final List<bzE> ys;

    public uLe(cMH cmh) {
        ArrayList arrayList = new ArrayList();
        this.ys = arrayList;
        this.HFI = false;
        this.f18158pc = cmh;
        if (cmh.CjQ && ZAy != null) {
            throw null;
        }
        if (cmh.ZAy != null) {
            ZAy zAy = cmh.ed;
            if (zAy == null) {
                this.ed = new zJF();
            } else {
                this.ed = zAy;
            }
        } else {
            this.ed = cmh.ed;
        }
        this.ed.ZAy(cmh, (nZD) null);
        this.JXf = cmh.ZAy;
        arrayList.add(cmh.cMH);
        ycf.ZAy(cmh.qQ);
    }

    public static cMH ZAy(WebView webView) {
        return new cMH(webView);
    }

    private void ed() {
        if (this.HFI) {
            JEb.ZAy(new IllegalStateException("JsBridge2 is already released!!!"));
        }
    }

    public uLe ZAy(String str, ys<?, ?> ysVar) {
        return ZAy(str, (String) null, ysVar);
    }

    public uLe ZAy(String str, String str2, ys<?, ?> ysVar) {
        ed();
        this.ed.qQ.ZAy(str, ysVar);
        return this;
    }

    public uLe ZAy(String str, pc.ed edVar) {
        return ZAy(str, (String) null, edVar);
    }

    public uLe ZAy(String str, String str2, pc.ed edVar) {
        ed();
        this.ed.qQ.ZAy(str, edVar);
        return this;
    }

    public void ZAy() {
        if (this.HFI) {
            return;
        }
        this.ed.ed();
        this.HFI = true;
        Iterator<bzE> it = this.ys.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }
}
