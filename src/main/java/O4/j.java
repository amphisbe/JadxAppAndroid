package O4;

import android.os.AsyncTask;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.net.URL;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class j extends AsyncTask {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6139a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final File f6140b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i f6141c;

    public j(String uriStr, File destFile, i onSuccess) {
        Intrinsics.checkNotNullParameter(uriStr, "uriStr");
        Intrinsics.checkNotNullParameter(destFile, "destFile");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        this.f6139a = uriStr;
        this.f6140b = destFile;
        this.f6141c = onSuccess;
    }

    public final Boolean a(String... args) {
        if (Y4.a.b(this)) {
            return null;
        }
        try {
            if (Y4.a.b(this)) {
                return null;
            }
            try {
                Intrinsics.checkNotNullParameter(args, "args");
                try {
                    URL url = new URL(this.f6139a);
                    int contentLength = url.openConnection().getContentLength();
                    DataInputStream dataInputStream = new DataInputStream(url.openStream());
                    byte[] bArr = new byte[contentLength];
                    dataInputStream.readFully(bArr);
                    dataInputStream.close();
                    DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(this.f6140b));
                    dataOutputStream.write(bArr);
                    dataOutputStream.flush();
                    dataOutputStream.close();
                    return Boolean.TRUE;
                } catch (Exception unused) {
                    return Boolean.FALSE;
                }
            } catch (Throwable th) {
                Y4.a.a(this, th);
                return null;
            }
        } catch (Throwable th2) {
            Y4.a.a(this, th2);
            return null;
        }
    }

    @Override // android.os.AsyncTask
    public final /* bridge */ /* synthetic */ Object doInBackground(Object[] objArr) {
        if (Y4.a.b(this)) {
            return null;
        }
        try {
            if (Y4.a.b(this)) {
                return null;
            }
            try {
                return a((String[]) objArr);
            } catch (Throwable th) {
                Y4.a.a(this, th);
                return null;
            }
        } catch (Throwable th2) {
            Y4.a.a(this, th2);
            return null;
        }
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(Object obj) {
        if (Y4.a.b(this)) {
            return;
        }
        try {
        } catch (Throwable th) {
            Y4.a.a(this, th);
        }
        if (Y4.a.b(this)) {
            return;
        }
        try {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            if (Y4.a.b(this)) {
                return;
            }
            try {
                if (!Y4.a.b(this) && zBooleanValue) {
                    try {
                        this.f6141c.b(this.f6140b);
                    } catch (Throwable th2) {
                        Y4.a.a(this, th2);
                    }
                }
                return;
            } catch (Throwable th3) {
                Y4.a.a(this, th3);
                return;
            }
        } catch (Throwable th4) {
            Y4.a.a(this, th4);
            return;
        }
        Y4.a.a(this, th);
    }
}
