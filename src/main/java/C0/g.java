package C0;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.Bundle;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.channels.FileChannel;

/* JADX INFO: loaded from: classes.dex */
public final class g extends AbstractC0351c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ContentResolver f667e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Uri f668f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public AssetFileDescriptor f669g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public FileInputStream f670h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f671i;
    public boolean j;

    public g(Context context) {
        super(false);
        this.f667e = context.getContentResolver();
    }

    @Override // C0.j
    public final long a(m mVar) throws C0354f {
        AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor;
        try {
            Uri uri = mVar.f687a;
            this.f668f = uri;
            e();
            boolean zEquals = "content".equals(mVar.f687a.getScheme());
            ContentResolver contentResolver = this.f667e;
            if (zEquals) {
                Bundle bundle = new Bundle();
                if (A0.A.f7a >= 31) {
                    AbstractC0353e.a(bundle);
                }
                assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openTypedAssetFileDescriptor(uri, "*/*", bundle);
            } else {
                assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openAssetFileDescriptor(uri, "r");
            }
            this.f669g = assetFileDescriptorOpenAssetFileDescriptor;
            if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                String strValueOf = String.valueOf(uri);
                StringBuilder sb2 = new StringBuilder(strValueOf.length() + 36);
                sb2.append("Could not open file descriptor for: ");
                sb2.append(strValueOf);
                throw new C0354f(new IOException(sb2.toString()), 2000);
            }
            long length = assetFileDescriptorOpenAssetFileDescriptor.getLength();
            FileInputStream fileInputStream = new FileInputStream(assetFileDescriptorOpenAssetFileDescriptor.getFileDescriptor());
            this.f670h = fileInputStream;
            long j = mVar.f692f;
            if (length != -1 && j > length) {
                throw new C0354f(null, 2008);
            }
            long startOffset = assetFileDescriptorOpenAssetFileDescriptor.getStartOffset();
            long jSkip = fileInputStream.skip(startOffset + j) - startOffset;
            if (jSkip != j) {
                throw new C0354f(null, 2008);
            }
            if (length == -1) {
                FileChannel channel = fileInputStream.getChannel();
                long size = channel.size();
                if (size == 0) {
                    this.f671i = -1L;
                } else {
                    long jPosition = size - channel.position();
                    this.f671i = jPosition;
                    if (jPosition < 0) {
                        throw new C0354f(null, 2008);
                    }
                }
            } else {
                long j9 = length - jSkip;
                this.f671i = j9;
                if (j9 < 0) {
                    throw new C0354f(null, 2008);
                }
            }
            long j10 = mVar.f693g;
            if (j10 != -1) {
                long j11 = this.f671i;
                this.f671i = j11 == -1 ? j10 : Math.min(j11, j10);
            }
            this.j = true;
            f(mVar);
            return j10 != -1 ? j10 : this.f671i;
        } catch (C0354f e2) {
            throw e2;
        } catch (IOException e10) {
            throw new C0354f(e10, e10 instanceof FileNotFoundException ? 2005 : 2000);
        }
    }

    @Override // C0.j
    public final void close() {
        this.f668f = null;
        try {
            try {
                FileInputStream fileInputStream = this.f670h;
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
                this.f670h = null;
                try {
                    try {
                        AssetFileDescriptor assetFileDescriptor = this.f669g;
                        if (assetFileDescriptor != null) {
                            assetFileDescriptor.close();
                        }
                    } catch (IOException e2) {
                        throw new C0354f(e2, 2000);
                    }
                } finally {
                    this.f669g = null;
                    if (this.j) {
                        this.j = false;
                        d();
                    }
                }
            } catch (Throwable th) {
                this.f670h = null;
                try {
                    try {
                        AssetFileDescriptor assetFileDescriptor2 = this.f669g;
                        if (assetFileDescriptor2 != null) {
                            assetFileDescriptor2.close();
                        }
                        this.f669g = null;
                        if (this.j) {
                            this.j = false;
                            d();
                        }
                        throw th;
                    } finally {
                        this.f669g = null;
                        if (this.j) {
                            this.j = false;
                            d();
                        }
                    }
                } catch (IOException e10) {
                    throw new C0354f(e10, 2000);
                }
            }
        } catch (IOException e11) {
            throw new C0354f(e11, 2000);
        }
    }

    @Override // C0.j
    public final Uri getUri() {
        return this.f668f;
    }

    @Override // y0.InterfaceC4647i
    public final int read(byte[] bArr, int i7, int i9) throws C0354f {
        if (i9 == 0) {
            return 0;
        }
        long j = this.f671i;
        if (j == 0) {
            return -1;
        }
        if (j != -1) {
            try {
                i9 = (int) Math.min(j, i9);
            } catch (IOException e2) {
                throw new C0354f(e2, 2000);
            }
        }
        FileInputStream fileInputStream = this.f670h;
        int i10 = A0.A.f7a;
        int i11 = fileInputStream.read(bArr, i7, i9);
        if (i11 == -1) {
            return -1;
        }
        long j9 = this.f671i;
        if (j9 != -1) {
            this.f671i = j9 - ((long) i11);
        }
        c(i11);
        return i11;
    }
}
