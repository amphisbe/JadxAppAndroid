package com.bytedance.sdk.component.HFI.ZAy.HFI;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.HFI.ZAy.CjQ;
import com.just.agentweb.DefaultWebClient;
import com.mbridge.msdk.foundation.download.Command;
import java.security.SecureRandom;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class JXf implements ed {
    private final Context ZAy;
    private final ys ed;

    public class ZAy extends com.bytedance.sdk.component.HFI.ZAy.ys.ys {
        private final String JXf;
        private final pc ed;

        /* JADX INFO: renamed from: pc, reason: collision with root package name */
        private final Map<String, String> f18122pc;

        private String JXf(String str) {
            if (TextUtils.isEmpty(str)) {
                return str;
            }
            if (str.contains("{TS}") || str.contains("__TS__")) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                str = str.replace("{TS}", String.valueOf(jCurrentTimeMillis)).replace("__TS__", String.valueOf(jCurrentTimeMillis));
            }
            return ((str.contains("{UID}") || str.contains("__UID__")) && !TextUtils.isEmpty(this.JXf)) ? str.replace("{UID}", this.JXf).replace("__UID__", this.JXf) : str;
        }

        public boolean ZAy(String str) {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            return str.startsWith(DefaultWebClient.HTTP_SCHEME) || str.startsWith(DefaultWebClient.HTTPS_SCHEME);
        }

        public String ed(String str) {
            if (TextUtils.isEmpty(str)) {
                return str;
            }
            try {
                return str.replace("[ss_random]", String.valueOf(JXf.JXf().nextLong())).replace("[ss_timestamp]", String.valueOf(System.currentTimeMillis()));
            } catch (Exception unused) {
                return str;
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            com.bytedance.sdk.component.HFI.ZAy.ys.pc pcVarZAy;
            com.bytedance.sdk.component.HFI.ZAy.ys ysVarNJ = CjQ.qQ().NJ();
            if (ysVarNJ == null || CjQ.qQ().HFI() == null || !ysVarNJ.JXf() || !ZAy(this.ed.ed())) {
                return;
            }
            if (this.ed.pc() >= ysVarNJ.JXf(this.ed.HFI())) {
                JXf.this.ed.JXf(this.ed);
                return;
            }
            try {
                ysVarNJ.TH();
                if (this.ed.par()) {
                    JXf.this.ed.ZAy(this.ed);
                }
                if (ysVarNJ.ZAy(JXf.this.ZAy())) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    String strEd = this.ed.ed();
                    if (ysVarNJ.HFI() == 0) {
                        strEd = JXf(this.ed.ed());
                        if (this.ed.JXf()) {
                            strEd = ed(strEd);
                        }
                    }
                    com.bytedance.sdk.component.HFI.ZAy.ys.JXf jXfCMH = ysVarNJ.cMH();
                    if (jXfCMH == null) {
                        return;
                    }
                    jXfCMH.ZAy(Command.HTTP_HEADER_USER_AGENT, ysVarNJ.JEb());
                    jXfCMH.ZAy("csj_client_source_from", "1");
                    if (this.f18122pc != null) {
                        JSONObject jSONObject = new JSONObject();
                        for (Map.Entry<String, String> entry : this.f18122pc.entrySet()) {
                            jSONObject.put(entry.getKey(), entry.getValue());
                        }
                        jXfCMH.ZAy("csj_extra_info", jSONObject.toString());
                    }
                    jXfCMH.ZAy(strEd);
                    try {
                        pcVarZAy = jXfCMH.ZAy();
                        try {
                            ysVarNJ.ZAy(pcVarZAy.ZAy());
                        } catch (Throwable unused) {
                        }
                    } catch (Throwable unused2) {
                        pcVarZAy = null;
                    }
                    pc pcVar = this.ed;
                    pcVar.ZAy(pcVar.pc() + 1);
                    if (pcVarZAy != null && pcVarZAy.ZAy()) {
                        JXf.this.ed.JXf(this.ed);
                        this.ed.ed();
                        ysVarNJ.ZAy(true, 200, System.currentTimeMillis() - jCurrentTimeMillis, this.ed);
                        return;
                    }
                    if (pcVarZAy != null) {
                        this.ed.ed(pcVarZAy.ed());
                        this.ed.JXf(pcVarZAy.JXf());
                    }
                    if (pcVarZAy == null || pcVarZAy.ed() != 8848) {
                        this.ed.ed();
                        if (this.ed.pc() >= ysVarNJ.JXf(this.ed.HFI())) {
                            JXf.this.ed.JXf(this.ed);
                            this.ed.ed();
                        } else {
                            JXf.this.ed.ed(this.ed);
                        }
                    } else {
                        pcVarZAy.JXf();
                        JXf.this.ed.JXf(this.ed);
                    }
                    ysVarNJ.ZAy(false, this.ed.CjQ(), System.currentTimeMillis() - jCurrentTimeMillis, this.ed);
                }
            } catch (Throwable unused3) {
            }
        }

        private ZAy(pc pcVar, String str, Map<String, String> map) {
            super("AdsStats");
            this.ed = pcVar;
            this.JXf = str;
            this.f18122pc = map;
        }
    }

    public JXf(Context context, ys ysVar) {
        this.ZAy = context;
        this.ed = ysVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Random JXf() {
        try {
            return SecureRandom.getInstanceStrong();
        } catch (Throwable unused) {
            return new SecureRandom();
        }
    }

    public Context ZAy() {
        Context context = this.ZAy;
        return context == null ? CjQ.qQ().HFI() : context;
    }

    @Override // com.bytedance.sdk.component.HFI.ZAy.HFI.ed
    public void ZAy(String str, List<String> list, boolean z3, Map<String, String> map, int i7, String str2) {
        com.bytedance.sdk.component.HFI.ZAy.ys ysVarNJ = CjQ.qQ().NJ();
        if (ysVarNJ == null || CjQ.qQ().HFI() == null || ysVarNJ.pc() == null || !ysVarNJ.JXf() || list == null || list.size() == 0) {
            return;
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            ysVarNJ.pc().execute(new ZAy(new pc(UUID.randomUUID().toString() + "_" + System.currentTimeMillis(), it.next(), z3, i7, str2), str, map));
        }
    }

    @Override // com.bytedance.sdk.component.HFI.ZAy.HFI.ed
    public Runnable ZAy(final pc pcVar, final String str, final Map<String, String> map) {
        if (pcVar == null || TextUtils.isEmpty(pcVar.ZAy())) {
            return null;
        }
        return new Runnable() { // from class: com.bytedance.sdk.component.HFI.ZAy.HFI.JXf.1
            @Override // java.lang.Runnable
            public void run() {
                if (JXf.this.ed.ZAy(pcVar.ZAy()) != null) {
                    new ZAy(pcVar, str, map).run();
                }
            }
        };
    }

    @Override // com.bytedance.sdk.component.HFI.ZAy.HFI.ed
    public void ZAy(final String str, final boolean z3) {
        com.bytedance.sdk.component.HFI.ZAy.ys ysVarNJ = CjQ.qQ().NJ();
        if (ysVarNJ == null || CjQ.qQ().HFI() == null || !ysVarNJ.JXf()) {
            return;
        }
        com.bytedance.sdk.component.HFI.ZAy.ys.ys ysVar = new com.bytedance.sdk.component.HFI.ZAy.ys.ys("trackFailedUrls") { // from class: com.bytedance.sdk.component.HFI.ZAy.HFI.JXf.2
            @Override // java.lang.Runnable
            public void run() {
                JXf.this.ZAy(JXf.this.ed.ZAy(), str, z3);
            }
        };
        ysVar.ZAy(1);
        if (ysVarNJ.pc() != null) {
            ysVarNJ.pc().execute(ysVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ZAy(List<pc> list, String str, boolean z3) {
        if (list == null || list.size() == 0) {
            return;
        }
        com.bytedance.sdk.component.HFI.ZAy.ys ysVarNJ = CjQ.qQ().NJ();
        for (pc pcVar : list) {
            if (ysVarNJ != null && ysVarNJ.pc() != null) {
                pcVar.ZAy(z3);
                ysVarNJ.pc().execute(new ZAy(pcVar, str, null));
            }
        }
    }
}
