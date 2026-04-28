package com.bytedance.sdk.openadsdk.utils;

import android.content.Context;
import com.bytedance.sdk.openadsdk.AdSlot;
import java.io.File;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.Thread;

/* JADX INFO: loaded from: classes2.dex */
public class ms implements Thread.UncaughtExceptionHandler {
    public static volatile boolean ZAy;
    private String JXf;
    private final Thread.UncaughtExceptionHandler ed = Thread.getDefaultUncaughtExceptionHandler();

    private ms() {
        Thread.setDefaultUncaughtExceptionHandler(this);
        ed();
    }

    private void JXf() {
        try {
            com.bytedance.sdk.openadsdk.component.qQ.ZAy.ZAy(com.bytedance.sdk.openadsdk.core.uLe.ZAy());
        } catch (Throwable unused) {
        }
        try {
            com.bytedance.sdk.openadsdk.component.reward.TH.ZAy(com.bytedance.sdk.openadsdk.core.uLe.ZAy()).ZAy();
        } catch (Throwable unused2) {
        }
        try {
            com.bytedance.sdk.openadsdk.component.reward.ys.ZAy(com.bytedance.sdk.openadsdk.core.uLe.ZAy()).ZAy();
        } catch (Throwable unused3) {
        }
        try {
            com.bytedance.sdk.openadsdk.core.settings.TH.JA().ZAy();
        } catch (Throwable unused4) {
        }
        try {
            com.bytedance.sdk.component.adexpress.ZAy.ed.ed.ed();
        } catch (Throwable unused5) {
        }
    }

    public static ms ZAy() {
        return new ms();
    }

    private void ed() {
        Context contextZAy = com.bytedance.sdk.openadsdk.core.uLe.ZAy();
        if (contextZAy == null) {
            return;
        }
        try {
            File file = new File(contextZAy.getFilesDir(), "TTCache");
            file.mkdirs();
            this.JXf = file.getPath();
        } catch (Throwable unused) {
        }
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        ZAy = true;
        com.bytedance.sdk.component.CjQ.JEb.sCrashHappened = true;
        com.bytedance.sdk.component.CjQ.JXf.pc.JXf = true;
        boolean zContains = false;
        com.bytedance.sdk.component.CjQ.HFI.ZAy(false);
        try {
            StringWriter stringWriter = new StringWriter();
            th.printStackTrace(new PrintWriter(stringWriter));
            String string = stringWriter.toString();
            if (string != null) {
                zContains = string.contains(AdSlot.class.getPackage().getName());
            }
        } catch (Throwable unused) {
        }
        if (zContains) {
            ZAy(thread, th);
        }
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.ed;
        if (uncaughtExceptionHandler == null || uncaughtExceptionHandler == this) {
            return;
        }
        uncaughtExceptionHandler.uncaughtException(thread, th);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00d6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00e9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:99:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void ZAy(java.lang.Thread r12, java.lang.Throwable r13) {
        /*
            Method dump skipped, instruction units count: 249
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.utils.ms.ZAy(java.lang.Thread, java.lang.Throwable):void");
    }
}
