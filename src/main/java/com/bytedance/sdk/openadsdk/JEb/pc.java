package com.bytedance.sdk.openadsdk.JEb;

import android.content.Context;
import com.bytedance.sdk.component.ed.ZAy.HFI;
import com.bytedance.sdk.component.ed.ZAy.QgL;
import com.bytedance.sdk.component.ed.ZAy.bzE;
import com.bytedance.sdk.component.ed.ZAy.par;
import com.bytedance.sdk.component.utils.cMH;
import com.bytedance.sdk.component.ys.GEA;
import com.bytedance.sdk.component.ys.JXf.ys;
import com.bytedance.sdk.component.ys.VN;
import com.bytedance.sdk.component.ys.nZD;
import com.bytedance.sdk.component.ys.pc.JXf.ys;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.core.model.YF;
import com.bytedance.sdk.openadsdk.core.uLe;
import com.bytedance.sdk.openadsdk.utils.DZJ;
import com.bytedance.sdk.openadsdk.utils.Dvk;
import com.bytedance.sdk.openadsdk.utils.SEt;
import com.ss.ttm.utils.AVLogger;
import java.io.File;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes.dex */
public class pc {

    public static final class ZAy {
        private static final GEA ed = ZAy(uLe.ZAy());
        public static boolean ZAy = true;
        private static int JXf = 10;

        /* JADX INFO: renamed from: pc, reason: collision with root package name */
        private static int f18311pc = 15;
        private static int ys = 30;

        /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.JEb.pc$ZAy$ZAy, reason: collision with other inner class name */
        public static class C0096ZAy implements com.bytedance.sdk.component.ys.pc {
            private C0096ZAy() {
            }

            @Override // com.bytedance.sdk.component.ys.pc
            /* JADX INFO: renamed from: ed, reason: merged with bridge method [inline-methods] */
            public com.bytedance.sdk.component.ys.ed.JXf ZAy(com.bytedance.sdk.component.ys.ys ysVar) {
                par parVarHFI = com.bytedance.sdk.openadsdk.YF.ed.ed().JXf().HFI();
                QgL qgLEd = new QgL.ZAy().ed(ysVar.ZAy()).ZAy().ed();
                bzE bzeEd = null;
                com.bytedance.sdk.component.ys.ed.pc pcVar = ysVar.JXf() ? new com.bytedance.sdk.component.ys.ed.pc() : null;
                if (pcVar != null) {
                    pcVar.ZAy(System.currentTimeMillis());
                }
                try {
                    bzeEd = parVarHFI.ZAy(qgLEd).ed();
                    if (pcVar != null) {
                        pcVar.ed(System.currentTimeMillis());
                    }
                    return new com.bytedance.sdk.component.ys.ed.JXf(bzeEd.JXf(), bzeEd.HFI().pc(), "", ZAy(ysVar, bzeEd));
                } catch (Throwable th) {
                    try {
                        return ZAy(pcVar, th);
                    } finally {
                        cMH.ZAy(bzeEd);
                    }
                }
            }

            private Map<String, String> ZAy(com.bytedance.sdk.component.ys.ys ysVar, bzE bze) {
                if (!ysVar.ed()) {
                    return null;
                }
                HFI hfiQQ = bze.qQ();
                HashMap map = new HashMap();
                int iZAy = hfiQQ.ZAy();
                for (int i7 = 0; i7 < iZAy; i7++) {
                    String strZAy = hfiQQ.ZAy(i7);
                    String strEd = hfiQQ.ed(i7);
                    if (strZAy != null) {
                        map.put(strZAy, strEd);
                    }
                }
                return map;
            }

            private com.bytedance.sdk.component.ys.ed.JXf ZAy(com.bytedance.sdk.component.ys.ed.pc pcVar, Throwable th) {
                th.getMessage();
                if (pcVar != null) {
                    pcVar.JXf(System.currentTimeMillis());
                }
                com.bytedance.sdk.component.ys.ed.JXf jXf = new com.bytedance.sdk.component.ys.ed.JXf(98765, th, "net failed");
                jXf.ZAy(pcVar);
                return jXf;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static com.bytedance.sdk.component.ys.cMH ed(String str) {
            return ZAy(ed.ZAy(str).ys(DZJ.ys(uLe.ZAy())).pc(DZJ.JXf(uLe.ZAy())));
        }

        public static void ZAy() {
            ZAy = com.bytedance.sdk.openadsdk.nZD.ZAy.ZAy("image_config", "use_new_img", 1) == 1;
            JXf = com.bytedance.sdk.openadsdk.nZD.ZAy.ZAy("image_config", "bitmap_cache_count", 10);
            f18311pc = com.bytedance.sdk.openadsdk.nZD.ZAy.ZAy("image_config", "data_cache_count", 15);
            ys = com.bytedance.sdk.openadsdk.nZD.ZAy.ZAy("image_config", "disk_cache_count", 30);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static com.bytedance.sdk.component.ys.cMH ed(YF yf) {
            return ZAy(ed.ZAy(yf.ZAy()).ZAy(yf.ed()).ed(yf.JXf()).ys(DZJ.ys(uLe.ZAy())).pc(DZJ.JXf(uLe.ZAy())).ZAy(yf.qQ()));
        }

        private static GEA ZAy(Context context) {
            ZAy();
            if (ZAy) {
                return com.bytedance.sdk.component.ys.pc.JXf.ed.ZAy(context, new ys.ZAy().ZAy(new com.bytedance.sdk.component.ys.pc.JXf.ZAy.ed(0, JXf, f18311pc, ys, new File(CacheDirFactory.getImageCacheDir("image_p")))).ZAy(com.bytedance.sdk.openadsdk.multipro.ed.JXf()).ZAy(new VN() { // from class: com.bytedance.sdk.openadsdk.JEb.pc.ZAy.2
                    @Override // com.bytedance.sdk.component.ys.VN
                    public ExecutorService ZAy() {
                        return Dvk.ed();
                    }

                    @Override // com.bytedance.sdk.component.ys.VN
                    public ExecutorService ed() {
                        return Dvk.JXf();
                    }
                }).ZAy(new nZD() { // from class: com.bytedance.sdk.openadsdk.JEb.pc.ZAy.1
                    @Override // com.bytedance.sdk.component.ys.nZD
                    public void ZAy(int i7, String str) {
                        com.bytedance.sdk.openadsdk.GEA.JXf.ZAy(str, true);
                    }
                }).ZAy(new C0096ZAy()).ZAy());
            }
            return com.bytedance.sdk.component.ys.JXf.ed.ZAy(context, new ys.ZAy().ZAy(new com.bytedance.sdk.component.ys.JXf.ZAy.ZAy(Math.max(Math.min(Long.valueOf(Runtime.getRuntime().maxMemory()).intValue() / 16, AVLogger.LEVEL_LOG_FATAL), 10485760), 41943040L, new File(CacheDirFactory.getImageCacheDir("image")))).ZAy(com.bytedance.sdk.openadsdk.multipro.ed.JXf()).ZAy(new VN() { // from class: com.bytedance.sdk.openadsdk.JEb.pc.ZAy.4
                @Override // com.bytedance.sdk.component.ys.VN
                public ExecutorService ZAy() {
                    return Dvk.ed();
                }

                @Override // com.bytedance.sdk.component.ys.VN
                public ExecutorService ed() {
                    return null;
                }
            }).ZAy(new nZD() { // from class: com.bytedance.sdk.openadsdk.JEb.pc.ZAy.3
                @Override // com.bytedance.sdk.component.ys.nZD
                public void ZAy(int i7, String str) {
                    com.bytedance.sdk.openadsdk.GEA.JXf.ZAy(str, false);
                }
            }).ZAy(new C0096ZAy()).ZAy());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static InputStream ed(String str, String str2) {
            return ed.ZAy(str, str2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean ed(String str, String str2, String str3) {
            return ed.ZAy(str, str2, str3);
        }

        private static com.bytedance.sdk.component.ys.cMH ZAy(com.bytedance.sdk.component.ys.cMH cmh) {
            return SEt.ZAy() ? cmh.ZAy(new ys()) : cmh;
        }
    }

    public static com.bytedance.sdk.component.ys.cMH ZAy(String str) {
        return ZAy.ed(str);
    }

    public static boolean ed() {
        return ZAy.ZAy;
    }

    public static com.bytedance.sdk.component.ys.cMH ZAy(YF yf) {
        return ZAy.ed(yf);
    }

    public static InputStream ZAy(String str, String str2) {
        return ZAy.ed(str, str2);
    }

    public static boolean ZAy(String str, String str2, String str3) {
        return ZAy.ed(str, str2, str3);
    }

    public static GEA ZAy() {
        return ZAy.ed;
    }
}
