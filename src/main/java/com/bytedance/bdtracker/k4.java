package com.bytedance.bdtracker;

import com.bytedance.applog.log.LoggerImpl;

/* JADX INFO: loaded from: classes.dex */
public class k4 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l4 f17721a;

    public k4(l4 l4Var) {
        this.f17721a = l4Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        for (int i7 = 0; i7 < this.f17721a.f17751a.size(); i7++) {
            try {
                String[] strArr = {"openudid", "clientudid", "serial_number", "sim_serial_number", "udid", "device_id"};
                for (int i9 = 0; i9 < 6; i9++) {
                    String str = strArr[i9];
                    try {
                        l4 l4Var = this.f17721a;
                        l4Var.a(l4Var.f17751a.get(i7), str);
                    } catch (Exception e2) {
                        LoggerImpl.global().error("DeprecatedFileCleaner execute failed", e2, new Object[0]);
                    }
                }
            } catch (Exception unused) {
                return;
            }
        }
    }
}
