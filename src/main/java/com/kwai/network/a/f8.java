package com.kwai.network.a;

import com.kwai.network.library.crash.handler.AnrHandler;
import java.io.File;

/* JADX INFO: loaded from: classes3.dex */
public final class f8 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ File f22060a;

    public f8(File file) {
        this.f22060a = file;
    }

    @Override // java.lang.Runnable
    public void run() {
        AnrHandler.c(this.f22060a);
    }
}
