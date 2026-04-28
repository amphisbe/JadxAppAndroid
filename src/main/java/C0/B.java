package C0;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class B extends AbstractC0351c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Resources f639e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f640f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Uri f641g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public AssetFileDescriptor f642h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public FileInputStream f643i;
    public long j;
    public boolean k;

    public B(Context context) {
        super(false);
        this.f639e = context.getResources();
        this.f640f = context.getPackageName();
    }

    public static Uri buildRawResourceUri(int i7) {
        StringBuilder sb2 = new StringBuilder(26);
        sb2.append("rawresource:///");
        sb2.append(i7);
        return Uri.parse(sb2.toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:90:0x00a9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // C0.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long a(C0.m r20) throws C0.A {
        /*
            Method dump skipped, instruction units count: 402
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: C0.B.a(C0.m):long");
    }

    @Override // C0.j
    public final void close() {
        this.f641g = null;
        try {
            try {
                FileInputStream fileInputStream = this.f643i;
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
                this.f643i = null;
                try {
                    try {
                        AssetFileDescriptor assetFileDescriptor = this.f642h;
                        if (assetFileDescriptor != null) {
                            assetFileDescriptor.close();
                        }
                    } catch (IOException e2) {
                        throw new A(null, e2, 2000);
                    }
                } finally {
                    this.f642h = null;
                    if (this.k) {
                        this.k = false;
                        d();
                    }
                }
            } catch (Throwable th) {
                this.f643i = null;
                try {
                    try {
                        AssetFileDescriptor assetFileDescriptor2 = this.f642h;
                        if (assetFileDescriptor2 != null) {
                            assetFileDescriptor2.close();
                        }
                        this.f642h = null;
                        if (this.k) {
                            this.k = false;
                            d();
                        }
                        throw th;
                    } finally {
                        this.f642h = null;
                        if (this.k) {
                            this.k = false;
                            d();
                        }
                    }
                } catch (IOException e10) {
                    throw new A(null, e10, 2000);
                }
            }
        } catch (IOException e11) {
            throw new A(null, e11, 2000);
        }
    }

    @Override // C0.j
    public final Uri getUri() {
        return this.f641g;
    }

    @Override // y0.InterfaceC4647i
    public final int read(byte[] bArr, int i7, int i9) throws A {
        if (i9 == 0) {
            return 0;
        }
        long j = this.j;
        if (j == 0) {
            return -1;
        }
        if (j != -1) {
            try {
                i9 = (int) Math.min(j, i9);
            } catch (IOException e2) {
                throw new A(null, e2, 2000);
            }
        }
        FileInputStream fileInputStream = this.f643i;
        int i10 = A0.A.f7a;
        int i11 = fileInputStream.read(bArr, i7, i9);
        if (i11 == -1) {
            if (this.j == -1) {
                return -1;
            }
            throw new A("End of stream reached having not read sufficient data.", new EOFException(), 2000);
        }
        long j9 = this.j;
        if (j9 != -1) {
            this.j = j9 - ((long) i11);
        }
        c(i11);
        return i11;
    }
}
