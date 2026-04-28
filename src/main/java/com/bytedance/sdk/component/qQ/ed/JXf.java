package com.bytedance.sdk.component.qQ.ed;

import android.text.TextUtils;
import com.bytedance.sdk.component.ed.ZAy.QgL;
import com.bytedance.sdk.component.ed.ZAy.par;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public abstract class JXf {
    int HFI;
    protected par JXf;
    String ys;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    protected String f18254pc = null;
    protected final Map<String, String> qQ = new HashMap();
    protected String CjQ = null;
    protected boolean JEb = false;

    public JXf(par parVar) {
        this.JXf = parVar;
        try {
            JXf(UUID.randomUUID().toString());
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public void JXf(String str) {
        this.f18254pc = str;
    }

    public void ZAy(String str) {
        this.ys = str;
    }

    public void ed(String str) {
        this.CjQ = str;
    }

    public void pc(Map<String, String> map) {
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                this.qQ.put(entry.getKey(), entry.getValue());
            }
        }
    }

    public String JXf() {
        return this.f18254pc;
    }

    public void ZAy(int i7) {
        this.HFI = i7;
    }

    public void ed(String str, String str2) {
        this.qQ.put(str, str2);
    }

    public void ZAy(QgL.ZAy zAy) {
        if (zAy != null && this.qQ.size() > 0) {
            for (Map.Entry<String, String> entry : this.qQ.entrySet()) {
                String key = entry.getKey();
                if (!TextUtils.isEmpty(key)) {
                    String value = entry.getValue();
                    if (value == null) {
                        value = "";
                    }
                    zAy.ed(key, value);
                }
            }
        }
    }

    public void ed() {
        par parVar;
        if (this.f18254pc == null || (parVar = this.JXf) == null) {
            return;
        }
        com.bytedance.sdk.component.ed.ZAy.pc pcVarZAy = parVar.ZAy();
        synchronized (pcVarZAy) {
            try {
                for (com.bytedance.sdk.component.ed.ZAy.ed edVar : pcVarZAy.JXf()) {
                    if (this.f18254pc.equals(edVar.ZAy().ZAy())) {
                        edVar.JXf();
                    }
                }
                for (com.bytedance.sdk.component.ed.ZAy.ed edVar2 : pcVarZAy.pc()) {
                    if (this.f18254pc.equals(edVar2.ZAy().ZAy())) {
                        edVar2.JXf();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public String pc() {
        return this.CjQ;
    }
}
