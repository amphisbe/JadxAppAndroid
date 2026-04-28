package C0;

import android.net.Uri;
import android.util.Base64;
import java.net.URLDecoder;
import y0.H;

/* JADX INFO: loaded from: classes.dex */
public final class h extends AbstractC0351c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public m f672e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public byte[] f673f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f674g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f675h;

    @Override // C0.j
    public final long a(m mVar) throws k, H {
        e();
        this.f672e = mVar;
        Uri uri = mVar.f687a;
        String scheme = uri.getScheme();
        boolean zEquals = "data".equals(scheme);
        String strValueOf = String.valueOf(scheme);
        A0.b.d(strValueOf.length() != 0 ? "Unsupported scheme: ".concat(strValueOf) : new String("Unsupported scheme: "), zEquals);
        String schemeSpecificPart = uri.getSchemeSpecificPart();
        int i7 = A0.A.f7a;
        String[] strArrSplit = schemeSpecificPart.split(",", -1);
        if (strArrSplit.length != 2) {
            String strValueOf2 = String.valueOf(uri);
            StringBuilder sb2 = new StringBuilder(strValueOf2.length() + 23);
            sb2.append("Unexpected URI format: ");
            sb2.append(strValueOf2);
            throw new H(sb2.toString(), null, true, 0);
        }
        String str = strArrSplit[1];
        if (strArrSplit[0].contains(";base64")) {
            try {
                this.f673f = Base64.decode(str, 0);
            } catch (IllegalArgumentException e2) {
                String strValueOf3 = String.valueOf(str);
                throw new H(strValueOf3.length() != 0 ? "Error while parsing Base64 encoded string: ".concat(strValueOf3) : new String("Error while parsing Base64 encoded string: "), e2, true, 0);
            }
        } else {
            this.f673f = URLDecoder.decode(str, g6.d.f32330a.name()).getBytes(g6.d.f32332c);
        }
        byte[] bArr = this.f673f;
        long length = bArr.length;
        long j = mVar.f692f;
        if (j > length) {
            this.f673f = null;
            throw new k(2008);
        }
        int i9 = (int) j;
        this.f674g = i9;
        int length2 = bArr.length - i9;
        this.f675h = length2;
        long j9 = mVar.f693g;
        if (j9 != -1) {
            this.f675h = (int) Math.min(length2, j9);
        }
        f(mVar);
        return j9 != -1 ? j9 : this.f675h;
    }

    @Override // C0.j
    public final void close() {
        if (this.f673f != null) {
            this.f673f = null;
            d();
        }
        this.f672e = null;
    }

    @Override // C0.j
    public final Uri getUri() {
        m mVar = this.f672e;
        if (mVar != null) {
            return mVar.f687a;
        }
        return null;
    }

    @Override // y0.InterfaceC4647i
    public final int read(byte[] bArr, int i7, int i9) {
        if (i9 == 0) {
            return 0;
        }
        int i10 = this.f675h;
        if (i10 == 0) {
            return -1;
        }
        int iMin = Math.min(i9, i10);
        byte[] bArr2 = this.f673f;
        int i11 = A0.A.f7a;
        System.arraycopy(bArr2, this.f674g, bArr, i7, iMin);
        this.f674g += iMin;
        this.f675h -= iMin;
        c(iMin);
        return iMin;
    }
}
