package com.bytedance.sdk.openadsdk.utils;

import android.os.Build;
import android.text.TextUtils;
import com.kuaishou.security.kste.logic.util.RomUtils;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import t.AbstractC4428f;

/* JADX INFO: loaded from: classes2.dex */
public class uH {
    private static int HFI = Integer.MAX_VALUE;
    public static boolean ZAy = false;
    public static boolean ed = false;
    private static String ys;
    private static final CharSequence JXf = "amigo";

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private static final CharSequence f18692pc = "funtouch";
    private static final ConcurrentHashMap<String, String> qQ = new ConcurrentHashMap<>();

    public static class ZAy implements Callable<String> {
        private final String ZAy;

        public ZAy(String str) {
            this.ZAy = str;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: ZAy, reason: merged with bridge method [inline-methods] */
        public String call() throws Exception {
            String str = (String) uH.qQ.get(this.ZAy);
            if (str != null) {
                return str;
            }
            System.currentTimeMillis();
            String strJXf = uH.JXf(this.ZAy);
            System.currentTimeMillis();
            if (strJXf != null) {
                uH.qQ.put(this.ZAy, strJXf);
            }
            return strJXf;
        }
    }

    public static boolean CjQ() {
        String str = Build.DISPLAY;
        return !TextUtils.isEmpty(str) && str.toLowerCase().contains(JXf);
    }

    public static boolean GEA() {
        return "smartisan".equalsIgnoreCase(Build.MANUFACTURER) || "smartisan".equalsIgnoreCase(Build.BRAND);
    }

    public static String HFI() {
        return pc("ro.vivo.os.build.display.id") + "_" + pc("ro.vivo.product.version");
    }

    public static String JEb() {
        return Build.DISPLAY + "_" + pc("ro.gn.sv.version");
    }

    public static String JXf() {
        return pc("ro.build.uiversion") + "_" + Build.DISPLAY;
    }

    public static String NJ() {
        if (GEA()) {
            try {
                return "smartisan_".concat(String.valueOf(pc(RomUtils.KEY_VERSION_SMARTISAN)));
            } catch (Throwable unused) {
            }
        }
        return Build.DISPLAY;
    }

    public static String QgL() {
        if (!ys()) {
            return "";
        }
        return "miui_" + pc(RomUtils.KEY_VERSION_MIUI) + "_" + Build.VERSION.INCREMENTAL;
    }

    public static String TH() {
        String strBzE = bzE();
        if (strBzE == null || !strBzE.toLowerCase().contains("emotionui")) {
            return "";
        }
        StringBuilder sbC = AbstractC4428f.c(strBzE, "_");
        sbC.append(Build.DISPLAY);
        return sbC.toString();
    }

    public static boolean VN() {
        try {
            String str = Build.BRAND;
            if (TextUtils.isEmpty(str) || !str.toLowerCase().startsWith("huawei")) {
                String str2 = Build.MANUFACTURER;
                if (TextUtils.isEmpty(str2)) {
                    return false;
                }
                if (!str2.toLowerCase().startsWith("huawei")) {
                    return false;
                }
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean YF() {
        if (HFI == Integer.MAX_VALUE) {
            String str = Build.MANUFACTURER;
            String strQQ = pOH.qQ("kllk");
            if (TextUtils.isEmpty(str) || !str.toLowerCase().contains(strQQ)) {
                HFI = 0;
            } else {
                HFI = 1;
            }
        }
        return HFI == 1;
    }

    public static String ZAy() {
        if (!TextUtils.isEmpty(ys)) {
            return ys;
        }
        String strZAy = com.bytedance.sdk.openadsdk.core.JEb.ZAy("sdk_local_rom_info", 604800000L);
        ys = strZAy;
        if (TextUtils.isEmpty(strZAy)) {
            String strLw = lw();
            ys = strLw;
            com.bytedance.sdk.openadsdk.core.JEb.ZAy("sdk_local_rom_info", strLw);
        }
        return ys;
    }

    public static String blP() {
        if (!YF()) {
            return "";
        }
        return "coloros_" + pc(pOH.qQ("ro.build.version.kllkrom")) + "_" + Build.DISPLAY;
    }

    public static String bzE() {
        return pc(RomUtils.KEY_VERSION_EMUI);
    }

    public static String cMH() {
        if (!par()) {
            return "";
        }
        return "eui_" + pc("ro.letv.release.version") + "_" + Build.DISPLAY;
    }

    private static String lw() {
        if (GEA()) {
            return NJ();
        }
        if (ys()) {
            return QgL();
        }
        if (ed()) {
            return uLe();
        }
        if (YF()) {
            return blP();
        }
        String strTH = TH();
        if (!TextUtils.isEmpty(strTH)) {
            return strTH;
        }
        if (qQ()) {
            return HFI();
        }
        if (CjQ()) {
            return JEb();
        }
        if (pc()) {
            return JXf();
        }
        String strCMH = cMH();
        return !TextUtils.isEmpty(strCMH) ? strCMH : Build.DISPLAY;
    }

    public static boolean par() {
        return !TextUtils.isEmpty(pc("ro.letv.release.version"));
    }

    public static boolean pc() {
        String str = Build.MANUFACTURER + Build.BRAND;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        return lowerCase.contains(RomUtils.ROM_360) || lowerCase.contains("qiku");
    }

    public static boolean qQ() {
        String strPc = pc("ro.vivo.os.build.display.id");
        return !TextUtils.isEmpty(strPc) && strPc.toLowerCase().contains(f18692pc);
    }

    public static String uLe() {
        String str = Build.DISPLAY;
        return (str == null || !str.toLowerCase().contains("flyme")) ? "" : str;
    }

    public static boolean ys() {
        if (!ed) {
            try {
                Class.forName("miui.os.Build");
                ZAy = true;
                ed = true;
                return true;
            } catch (Exception unused) {
                ed = true;
            }
        }
        return ZAy;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String JXf(String str) {
        BufferedReader bufferedReader;
        Throwable th;
        String line = "";
        Process process = null;
        try {
            try {
                try {
                    Process processExec = Runtime.getRuntime().exec("getprop ".concat(String.valueOf(str)));
                    try {
                        bufferedReader = new BufferedReader(new InputStreamReader(processExec.getInputStream()), 1024);
                        try {
                            line = bufferedReader.readLine();
                            processExec.exitValue();
                            bufferedReader.close();
                        } catch (IllegalThreadStateException unused) {
                            process = processExec;
                            try {
                                process.destroy();
                            } catch (Throwable unused2) {
                            }
                            if (bufferedReader != null) {
                                bufferedReader.close();
                            }
                            return line;
                        } catch (Throwable th2) {
                            th = th2;
                            try {
                                com.bytedance.sdk.component.utils.VN.ZAy("ToolUtils", "Unable to read sysprop ".concat(String.valueOf(str)), th);
                                return line;
                            } finally {
                                if (bufferedReader != null) {
                                    try {
                                        bufferedReader.close();
                                    } catch (IOException e2) {
                                        com.bytedance.sdk.component.utils.VN.ZAy("ToolUtils", "Exception while closing InputStream", e2);
                                    }
                                }
                            }
                        }
                    } catch (IllegalThreadStateException unused3) {
                        bufferedReader = null;
                    }
                } catch (IllegalThreadStateException unused4) {
                    bufferedReader = null;
                }
            } catch (Throwable th3) {
                bufferedReader = null;
                th = th3;
            }
        } catch (IOException e10) {
            com.bytedance.sdk.component.utils.VN.ZAy("ToolUtils", "Exception while closing InputStream", e10);
        }
        return line;
    }

    public static boolean ed() {
        return Build.DISPLAY.contains("Flyme") || Build.USER.equals("flyme");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static String pc(String str) {
        String str2;
        String str3 = qQ.get(str);
        if (str3 != null) {
            return str3;
        }
        if (!TextUtils.isEmpty("")) {
            str2 = "";
        } else {
            final com.bytedance.sdk.component.CjQ.qQ qQVar = new com.bytedance.sdk.component.CjQ.qQ(new ZAy(str), 5, 2);
            Dvk.ed(new com.bytedance.sdk.component.CjQ.CjQ("_getSystemPropertyTask") { // from class: com.bytedance.sdk.openadsdk.utils.uH.1
                @Override // java.lang.Runnable
                public void run() {
                    qQVar.run();
                }
            });
            str2 = (String) qQVar.get(1L, TimeUnit.SECONDS);
        }
        return str2 == null ? "" : str2;
    }

    public static boolean ZAy(String str) {
        if (TextUtils.isEmpty(str)) {
            str = bzE();
        }
        return (!TextUtils.isEmpty(str) && str.toLowerCase().startsWith("emotionui")) || VN();
    }
}
