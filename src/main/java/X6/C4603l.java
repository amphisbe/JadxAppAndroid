package x6;

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Locale;

/* JADX INFO: renamed from: x6.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C4603l implements InterfaceC4594c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Charset f38772c = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f38773a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C4602k f38774b;

    public C4603l(File file) {
        this.f38773a = file;
    }

    @Override // x6.InterfaceC4594c
    public final void a() {
        v6.g.b(this.f38774b, "There was a problem closing the Crashlytics log file.");
        this.f38774b = null;
    }

    public final void b() {
        File file = this.f38773a;
        if (this.f38774b == null) {
            try {
                this.f38774b = new C4602k(file);
            } catch (IOException e2) {
                Log.e("FirebaseCrashlytics", "Could not open log file: " + file, e2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x000a  */
    @Override // x6.InterfaceC4594c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String c() {
        /*
            r7 = this;
            java.io.File r0 = r7.f38773a
            boolean r0 = r0.exists()
            r1 = 0
            r2 = 0
            if (r0 != 0) goto Lc
        La:
            r4 = r1
            goto L38
        Lc:
            r7.b()
            x6.k r0 = r7.f38774b
            if (r0 != 0) goto L14
            goto La
        L14:
            int[] r3 = new int[]{r2}
            int r0 = r0.n()
            byte[] r0 = new byte[r0]
            x6.k r4 = r7.f38774b     // Catch: java.io.IOException -> L29
            x6.e r5 = new x6.e     // Catch: java.io.IOException -> L29
            r5.<init>(r0, r3)     // Catch: java.io.IOException -> L29
            r4.d(r5)     // Catch: java.io.IOException -> L29
            goto L31
        L29:
            r4 = move-exception
            java.lang.String r5 = "FirebaseCrashlytics"
            java.lang.String r6 = "A problem occurred while reading the Crashlytics log file."
            android.util.Log.e(r5, r6, r4)
        L31:
            E9.a r4 = new E9.a
            r3 = r3[r2]
            r4.<init>(r0, r3)
        L38:
            if (r4 != 0) goto L3c
            r3 = r1
            goto L45
        L3c:
            int r0 = r4.f2376b
            byte[] r3 = new byte[r0]
            byte[] r4 = r4.f2375a
            java.lang.System.arraycopy(r4, r2, r3, r2, r0)
        L45:
            if (r3 == 0) goto L4e
            java.lang.String r1 = new java.lang.String
            java.nio.charset.Charset r0 = x6.C4603l.f38772c
            r1.<init>(r3, r0)
        L4e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: x6.C4603l.c():java.lang.String");
    }

    @Override // x6.InterfaceC4594c
    public final void d(long j, String str) {
        b();
        if (this.f38774b == null) {
            return;
        }
        if (str == null) {
            str = "null";
        }
        try {
            if (str.length() > 16384) {
                str = "..." + str.substring(str.length() - 16384);
            }
            this.f38774b.a(String.format(Locale.US, "%d %s%n", Long.valueOf(j), str.replaceAll("\r", " ").replaceAll("\n", " ")).getBytes(f38772c));
            while (!this.f38774b.h() && this.f38774b.n() > 65536) {
                this.f38774b.k();
            }
        } catch (IOException e2) {
            Log.e("FirebaseCrashlytics", "There was a problem writing to the Crashlytics log.", e2);
        }
    }
}
