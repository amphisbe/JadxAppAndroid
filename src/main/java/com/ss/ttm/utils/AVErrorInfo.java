package com.ss.ttm.utils;

import Z1.a;
import android.content.Context;
import java.util.Locale;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes3.dex */
public class AVErrorInfo {
    public static final String CRASH = "crash";
    public static final String ERROR = "error";
    private static StringBuilder PHONE_INFO;

    public static void setupErrorInfo(Context context, StringBuilder sb2, String str, String str2, String str3) throws Throwable {
        if (PHONE_INFO == null) {
            StringBuilder sb3 = new StringBuilder();
            PHONE_INFO = sb3;
            setupPhoneInfo(context, sb3);
        }
        sb2.append((CharSequence) PHONE_INFO);
        sb2.append("\r\n");
        sb2.append(str);
        sb2.append(":");
        sb2.append(str2);
    }

    public static final void setupPhoneInfo(Context context, StringBuilder sb2) throws Throwable {
        String[] version = VersionInfo.getVersion();
        if (version != null) {
            String str = version[0];
            String str2 = version[1];
            String str3 = version[2];
            StringBuilder sbQ = a.q("version:", str, ",", str2, ",");
            sbQ.append(str3);
            sbQ.append("\r\n");
            sb2.append(sbQ.toString());
            sb2.append("\r\n");
        }
        long[] romMemroy = MemoryInfo.getRomMemroy();
        if (romMemroy != null) {
            Locale locale = Locale.US;
            long j = romMemroy[0];
            long j9 = romMemroy[1];
            StringBuilder sbR = AbstractC3879d.r(j, "rom memory totle:", ",availe:");
            sbR.append(j9);
            sbR.append("\r\n");
            sb2.append(sbR.toString());
            sb2.append("\r\n");
        }
        long availMemory = MemoryInfo.getAvailMemory(context);
        long tolalMemory = MemoryInfo.getTolalMemory();
        Locale locale2 = Locale.US;
        StringBuilder sbR2 = AbstractC3879d.r(tolalMemory, "ram memory totle:", ",availe:");
        sbR2.append(availMemory);
        sbR2.append("\r\n");
        sb2.append(sbR2.toString());
        sb2.append("\r\n");
        long[] sDCardSize = HardWareInfo.getSDCardSize(context);
        if (sDCardSize != null) {
            long j10 = sDCardSize[0];
            long j11 = sDCardSize[1];
            StringBuilder sbR3 = AbstractC3879d.r(j10, "sdcard totle:", ",availe:");
            sbR3.append(j11);
            sbR3.append("\r\n");
            sb2.append(sbR3.toString());
            sb2.append("\r\n");
        }
    }
}
