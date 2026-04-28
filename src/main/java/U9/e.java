package U9;

import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class e extends b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f7856b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public File[] f7857c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f7858d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f f7859e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar, File rootDir) {
        super(rootDir);
        Intrinsics.checkNotNullParameter(rootDir, "rootDir");
        this.f7859e = fVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x003e, code lost:
    
        if (r0.length == 0) goto L22;
     */
    @Override // U9.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.io.File a() {
        /*
            r5 = this;
            boolean r0 = r5.f7856b
            java.io.File r1 = r5.f7862a
            U9.f r2 = r5.f7859e
            if (r0 != 0) goto L11
            U9.h r0 = r2.f7861d
            r0.getClass()
            r0 = 1
            r5.f7856b = r0
            return r1
        L11:
            java.io.File[] r0 = r5.f7857c
            r3 = 0
            if (r0 == 0) goto L25
            int r4 = r5.f7858d
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r0 = r0.length
            if (r4 >= r0) goto L1f
            goto L25
        L1f:
            U9.h r0 = r2.f7861d
            r0.getClass()
            return r3
        L25:
            java.io.File[] r0 = r5.f7857c
            if (r0 != 0) goto L46
            java.io.File[] r0 = r1.listFiles()
            r5.f7857c = r0
            if (r0 != 0) goto L36
            U9.h r0 = r2.f7861d
            r0.getClass()
        L36:
            java.io.File[] r0 = r5.f7857c
            if (r0 == 0) goto L40
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r0 = r0.length
            if (r0 != 0) goto L46
        L40:
            U9.h r0 = r2.f7861d
            r0.getClass()
            return r3
        L46:
            java.io.File[] r0 = r5.f7857c
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r1 = r5.f7858d
            int r2 = r1 + 1
            r5.f7858d = r2
            r0 = r0[r1]
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: U9.e.a():java.io.File");
    }
}
