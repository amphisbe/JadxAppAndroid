package B1;

import android.content.res.AssetManager;
import android.os.Build;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.Serializable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f427a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f428b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f429c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final File f430d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f431e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f432f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public b[] f433g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public byte[] f434h;

    public a(AssetManager assetManager, Executor executor, c cVar, String str, File file) {
        byte[] bArr;
        this.f427a = executor;
        this.f428b = cVar;
        this.f431e = str;
        this.f430d = file;
        int i7 = Build.VERSION.SDK_INT;
        if (i7 < 31) {
            switch (i7) {
                case 26:
                    bArr = d.f450g;
                    break;
                case 27:
                    bArr = d.f449f;
                    break;
                case 28:
                case 29:
                case 30:
                    bArr = d.f448e;
                    break;
                default:
                    bArr = null;
                    break;
            }
        } else {
            bArr = d.f447d;
        }
        this.f429c = bArr;
    }

    public final FileInputStream a(AssetManager assetManager, String str) {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e2) {
            String message = e2.getMessage();
            if (message != null && message.contains("compressed")) {
                this.f428b.e();
            }
            return null;
        }
    }

    public final void b(int i7, Serializable serializable) {
        this.f427a.execute(new A0.j(this, i7, 1, serializable));
    }
}
