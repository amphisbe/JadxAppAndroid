package com.bytedance.sdk.openadsdk.core.pc;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.VN;
import com.bytedance.sdk.component.utils.qQ;
import com.bytedance.sdk.component.utils.ys;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.GEA.ZAy.pc;
import com.bytedance.sdk.openadsdk.core.QgL.JXf.JXf;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.core.uLe;
import com.bytedance.sdk.openadsdk.multipro.ed;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import m.AbstractC3879d;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ZAy {
    private final List<String> ZAy = new CopyOnWriteArrayList();
    private final JXf ed = new JXf(5, 5, true);
    private final ConcurrentHashMap<String, Long> JXf = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.pc.ZAy$ZAy, reason: collision with other inner class name */
    public static class C0136ZAy {
        private static final ZAy ZAy = new ZAy();
    }

    private boolean JXf(String str) {
        return !this.ZAy.contains(str);
    }

    public File ed(String str) {
        String strZAy = ys.ZAy(str);
        if (strZAy == null) {
            return null;
        }
        String name = new File(CacheDirFactory.getRootDir()).getName();
        return qQ.ZAy(uLe.ZAy(), ed.JXf(), ed.JXf() ? AbstractC3879d.m(name, "/music/") : AbstractC3879d.m(name, "//music/"), strZAy);
    }

    public void JXf() {
        com.bytedance.sdk.openadsdk.GEA.JXf.ZAy("music_preload_start", false, new com.bytedance.sdk.openadsdk.GEA.ed() { // from class: com.bytedance.sdk.openadsdk.core.pc.ZAy.2
            @Override // com.bytedance.sdk.openadsdk.GEA.ed
            public com.bytedance.sdk.openadsdk.GEA.ZAy.JXf getLogStats() throws Exception {
                pc pcVarZAy = pc.ed().ZAy("music_preload_start");
                pcVarZAy.ZAy();
                return pcVarZAy;
            }
        });
    }

    public static ZAy ZAy() {
        return C0136ZAy.ZAy;
    }

    public void ZAy(com.bytedance.sdk.openadsdk.core.model.ZAy zAy) {
        List<hjQ> listPc = zAy.pc();
        if (listPc == null || listPc.size() == 0) {
            return;
        }
        for (int i7 = 0; i7 < listPc.size(); i7++) {
            hjQ hjq = listPc.get(i7);
            if (hjq != null) {
                ZAy(hjq);
            }
        }
    }

    public InputStream ZAy(String str) {
        File fileEd = ed(str);
        if (fileEd != null && ZAy(fileEd)) {
            try {
                return new FileInputStream(fileEd);
            } catch (Exception e2) {
                VN.JXf("MusicCacheManager", e2.getMessage());
            }
        }
        return null;
    }

    private void ZAy(hjQ hjq) {
        hjQ.ZAy zAyTw;
        String strJEb;
        if (hjq == null || (zAyTw = hjq.Tw()) == null || (strJEb = zAyTw.JEb()) == null || !strJEb.contains("music_url")) {
            return;
        }
        JXf();
        String strEd = zAyTw.ed();
        if (TextUtils.isEmpty(strEd)) {
            try {
                new JSONObject().put("result", 0);
            } catch (JSONException e2) {
                VN.JXf("MusicCacheManager", e2.getMessage());
            }
            ZAy(0, -1L, 10001, "music url string is null");
            return;
        }
        File fileEd = ed(strEd);
        if (fileEd == null) {
            return;
        }
        fileEd.getPath();
        if (ZAy(fileEd)) {
            ZAy(2, -1L, -1, null);
        } else {
            ZAy(hjq, strEd, fileEd);
        }
    }

    public void ed() {
        File fileZAy = ZAy(uLe.ZAy(), ed.JXf());
        fileZAy.getAbsolutePath();
        try {
            this.ed.ZAy(fileZAy);
        } catch (IOException e2) {
            VN.ZAy("MusicCacheManager", "trimFileCache fail", e2);
        }
    }

    private boolean ZAy(File file) {
        return file.exists() && file.length() != 0;
    }

    private void ZAy(hjQ hjq, String str, File file) {
        if (JXf(str)) {
            this.JXf.put(str, Long.valueOf(SystemClock.elapsedRealtime()));
            com.bytedance.sdk.component.qQ.ed.ZAy zAyPc = com.bytedance.sdk.openadsdk.YF.ed.ed().JXf().pc();
            zAyPc.ed(str);
            zAyPc.ZAy(file.getParent(), file.getName());
            zAyPc.JXf(str);
            this.ZAy.add(str);
            zAyPc.ZAy(new com.bytedance.sdk.component.qQ.ZAy.ZAy() { // from class: com.bytedance.sdk.openadsdk.core.pc.ZAy.1
                @Override // com.bytedance.sdk.component.qQ.ZAy.ZAy
                public void ZAy(com.bytedance.sdk.component.qQ.ed.JXf jXf, com.bytedance.sdk.component.qQ.ed edVar) {
                    edVar.JXf();
                    edVar.ZAy();
                    String strJXf = jXf.JXf();
                    Long l9 = (Long) ZAy.this.JXf.get(strJXf);
                    if (edVar.HFI() && edVar.ys() != null && edVar.ys().exists()) {
                        edVar.ys();
                        if (l9 != null) {
                            ZAy.this.JXf.remove(strJXf);
                            ZAy.this.ZAy(1, SystemClock.elapsedRealtime() - l9.longValue(), -1, null);
                        }
                        try {
                            qQ.ed(edVar.ys());
                        } catch (IOException e2) {
                            VN.JXf("MusicCacheManager", e2.getMessage());
                        }
                    }
                    if (edVar.HFI() || l9 == null) {
                        return;
                    }
                    ZAy.this.ZAy(0, SystemClock.elapsedRealtime() - l9.longValue(), -2, "http response status code isn't 200");
                }

                @Override // com.bytedance.sdk.component.qQ.ZAy.ZAy
                public void ZAy(com.bytedance.sdk.component.qQ.ed.JXf jXf, IOException iOException) {
                    Long l9 = (Long) ZAy.this.JXf.get(jXf.JXf());
                    if (l9 != null) {
                        ZAy.this.ZAy(0, SystemClock.elapsedRealtime() - l9.longValue(), -2, "http response status code isn't 200");
                    }
                }
            });
        }
    }

    private File ZAy(Context context, boolean z3) {
        String strM;
        String name = new File(CacheDirFactory.getRootDir()).getName();
        if (ed.JXf()) {
            strM = AbstractC3879d.m(name, "/music");
        } else {
            strM = AbstractC3879d.m(name, "//music");
        }
        return qQ.ZAy(context, z3, strM);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ZAy(final int i7, final long j, final int i9, final String str) {
        com.bytedance.sdk.openadsdk.GEA.JXf.ZAy("music_preload_finish", false, new com.bytedance.sdk.openadsdk.GEA.ed() { // from class: com.bytedance.sdk.openadsdk.core.pc.ZAy.3
            @Override // com.bytedance.sdk.openadsdk.GEA.ed
            public com.bytedance.sdk.openadsdk.GEA.ZAy.JXf getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("result", i7);
                long j9 = j;
                if (j9 != -1) {
                    jSONObject.put("load_duration", j9);
                }
                pc pcVarEd = pc.ed().ZAy("music_preload_finish").ed(jSONObject.toString());
                if (!TextUtils.isEmpty(str)) {
                    pcVarEd.ed(i9);
                    pcVarEd.HFI(str);
                }
                pcVarEd.ZAy();
                return pcVarEd;
            }
        });
    }

    public void ZAy(final boolean z3) {
        com.bytedance.sdk.openadsdk.GEA.JXf.ZAy("music_cache", false, new com.bytedance.sdk.openadsdk.GEA.ed() { // from class: com.bytedance.sdk.openadsdk.core.pc.ZAy.4
            @Override // com.bytedance.sdk.openadsdk.GEA.ed
            public com.bytedance.sdk.openadsdk.GEA.ZAy.JXf getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("result", z3);
                pc pcVarEd = pc.ed().ZAy("music_cache").ed(jSONObject.toString());
                pcVarEd.ZAy();
                return pcVarEd;
            }
        });
    }
}
