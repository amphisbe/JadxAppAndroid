package H2;

import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Base64;
import android.util.Log;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class z implements r, B2.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final z f3792b = new z(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3793a;

    public /* synthetic */ z(int i7) {
        this.f3793a = i7;
    }

    public static ByteArrayInputStream a(String str) {
        if (!str.startsWith("data:image")) {
            throw new IllegalArgumentException("Not a valid image data URL.");
        }
        int iIndexOf = str.indexOf(44);
        if (iIndexOf == -1) {
            throw new IllegalArgumentException("Missing comma in data URL.");
        }
        if (str.substring(0, iIndexOf).endsWith(";base64")) {
            return new ByteArrayInputStream(Base64.decode(str.substring(iIndexOf + 1), 0));
        }
        throw new IllegalArgumentException("Not a base64 image data URL.");
    }

    public Class b() {
        switch (this.f3793a) {
            case 1:
                return ByteBuffer.class;
            case 3:
                return InputStream.class;
            case 8:
                return ParcelFileDescriptor.class;
            default:
                return InputStream.class;
        }
    }

    @Override // B2.b
    public boolean k0(Object obj, File file, B2.h hVar) throws Throwable {
        try {
            X2.b.b((ByteBuffer) obj, file);
            return true;
        } catch (IOException e2) {
            if (Log.isLoggable("ByteBufferEncoder", 3)) {
                Log.d("ByteBufferEncoder", "Failed to write data", e2);
            }
            return false;
        }
    }

    @Override // H2.r
    public q q0(w wVar) {
        switch (this.f3793a) {
            case 0:
                return A.f3731b;
            case 2:
                return new C0490c(new z(1), 0);
            case 4:
                return new C0490c(new z(3), 0);
            case 6:
                return new A(1);
            case 11:
                return new y(wVar.a(Uri.class, AssetFileDescriptor.class), 0);
            case 12:
                return new y(wVar.a(Uri.class, ParcelFileDescriptor.class), 0);
            case 13:
                return new y(wVar.a(Uri.class, InputStream.class), 0);
            default:
                return new D(wVar.a(f.class, InputStream.class));
        }
    }
}
