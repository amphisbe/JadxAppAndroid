package B;

import android.os.AsyncTask;

/* JADX INFO: renamed from: B.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class AsyncTaskC0337n extends AsyncTask {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AbstractServiceC0340q f404a;

    public AsyncTaskC0337n(AbstractServiceC0340q abstractServiceC0340q) {
        this.f404a = abstractServiceC0340q;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a2 A[SYNTHETIC] */
    @Override // android.os.AsyncTask
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object doInBackground(java.lang.Object[] r6) {
        /*
            r5 = this;
            java.lang.Void[] r6 = (java.lang.Void[]) r6
        L2:
            B.q r6 = r5.f404a
            B.o r0 = r6.f414a
            r0.getClass()
            B.o r6 = r6.f414a
            java.lang.Object r0 = r6.f406b
            monitor-enter(r0)
            android.app.job.JobParameters r1 = r6.f407c     // Catch: java.lang.Throwable -> L16
            r2 = 0
            if (r1 != 0) goto L19
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L16
        L14:
            r0 = r2
            goto L33
        L16:
            r6 = move-exception
            goto La3
        L19:
            android.app.job.JobWorkItem r1 = r1.dequeueWork()     // Catch: java.lang.Throwable -> L16
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L16
            if (r1 == 0) goto L14
            android.content.Intent r0 = r1.getIntent()
            B.q r3 = r6.f405a
            java.lang.ClassLoader r3 = r3.getClassLoader()
            r0.setExtrasClassLoader(r3)
            n3.c r0 = new n3.c
            r3 = 2
            r0.<init>(r3, r6, r1)
        L33:
            if (r0 == 0) goto La2
            B.q r6 = r5.f404a
            java.lang.Object r1 = r0.f34895b
            android.app.job.JobWorkItem r1 = (android.app.job.JobWorkItem) r1
            android.content.Intent r1 = r1.getIntent()
            com.chuckerteam.chucker.internal.support.ClearDatabaseService r6 = (com.chuckerteam.chucker.internal.support.ClearDatabaseService) r6
            r6.getClass()
            java.lang.String r3 = "intent"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r3)
            android.content.Context r1 = r6.getApplicationContext()
            java.lang.String r3 = "getApplicationContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r3)
            java.lang.String r3 = "applicationContext"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r3)
            R0.G r4 = com.facebook.appevents.i.f19518c
            if (r4 != 0) goto L79
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r3)
            java.lang.Class<com.chuckerteam.chucker.internal.data.room.ChuckerDatabase> r3 = com.chuckerteam.chucker.internal.data.room.ChuckerDatabase.class
            java.lang.String r4 = "chucker.db"
            C1.t r1 = C1.k.a(r1, r3, r4)
            r3 = 0
            r1.f806l = r3
            r3 = 1
            r1.f807m = r3
            C1.v r1 = r1.b()
            com.chuckerteam.chucker.internal.data.room.ChuckerDatabase r1 = (com.chuckerteam.chucker.internal.data.room.ChuckerDatabase) r1
            R0.G r3 = new R0.G
            r3.<init>(r1)
            com.facebook.appevents.i.f19518c = r3
        L79:
            tb.c r1 = r6.f19133e
            o3.d r3 = new o3.d
            r3.<init>(r6, r2)
            r6 = 3
            ob.AbstractC4133C.w(r1, r2, r2, r3, r6)
            java.lang.Object r6 = r0.f34896c
            B.o r6 = (B.JobServiceEngineC0338o) r6
            java.lang.Object r6 = r6.f406b
            monitor-enter(r6)
            java.lang.Object r1 = r0.f34896c     // Catch: java.lang.Throwable -> L9b
            B.o r1 = (B.JobServiceEngineC0338o) r1     // Catch: java.lang.Throwable -> L9b
            android.app.job.JobParameters r1 = r1.f407c     // Catch: java.lang.Throwable -> L9b
            if (r1 == 0) goto L9d
            java.lang.Object r0 = r0.f34895b     // Catch: java.lang.Throwable -> L9b
            android.app.job.JobWorkItem r0 = (android.app.job.JobWorkItem) r0     // Catch: java.lang.Throwable -> L9b
            r1.completeWork(r0)     // Catch: java.lang.Throwable -> L9b
            goto L9d
        L9b:
            r0 = move-exception
            goto La0
        L9d:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L9b
            goto L2
        La0:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L9b
            throw r0
        La2:
            return r2
        La3:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L16
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: B.AsyncTaskC0337n.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    @Override // android.os.AsyncTask
    public final void onCancelled(Object obj) {
        this.f404a.getClass();
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(Object obj) {
        this.f404a.getClass();
    }
}
