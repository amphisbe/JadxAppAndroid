package com.kwai.network.a;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.File;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes3.dex */
public final class h8 extends g8 {

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final h8 f22262a = new h8();
    }

    public static h8 b() {
        return a.f22262a;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01c7 A[Catch: all -> 0x01de, TryCatch #15 {all -> 0x01de, blocks: (B:85:0x01bd, B:87:0x01c7, B:89:0x01d8, B:93:0x01e2, B:94:0x01e8, B:96:0x01ee, B:98:0x01f5), top: B:153:0x01bd }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01ec  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(@androidx.annotation.NonNull java.lang.Throwable r21, @androidx.annotation.NonNull com.kwai.network.library.crash.model.message.ExceptionMessage r22, @androidx.annotation.Nullable android.content.Context r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 585
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwai.network.a.h8.a(java.lang.Throwable, com.kwai.network.library.crash.model.message.ExceptionMessage, android.content.Context):void");
    }

    @Override // com.kwai.network.a.g8
    public void a(@NonNull File[] fileArr, @Nullable CountDownLatch countDownLatch) {
        q8 q8Var = new q8();
        q8Var.f22904a = this.f22154h;
        for (File file : fileArr) {
            q8Var.a(file, countDownLatch);
        }
    }
}
