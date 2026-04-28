package j2;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import java.io.File;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: j2.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3697a implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33373a;

    public /* synthetic */ C3697a(int i7) {
        this.f33373a = i7;
    }

    @Override // j2.f
    public final g a(Object obj, p2.l lVar) {
        switch (this.f33373a) {
            case 0:
                Uri uri = (Uri) obj;
                if (u2.g.d(uri)) {
                    return new C3698b(uri, lVar, 0);
                }
                return null;
            case 1:
                return new C3699c((Bitmap) obj, lVar, 0);
            case 2:
                return new C3699c((ByteBuffer) obj, lVar, 1);
            case 3:
                Uri uri2 = (Uri) obj;
                if (Intrinsics.areEqual(uri2.getScheme(), "content")) {
                    return new C3698b(uri2, lVar, 1);
                }
                return null;
            case 4:
                return new C3699c((Drawable) obj, lVar, 2);
            case 5:
                return new h((File) obj);
            default:
                Uri uri3 = (Uri) obj;
                if (Intrinsics.areEqual(uri3.getScheme(), "android.resource")) {
                    return new C3698b(uri3, lVar, 2);
                }
                return null;
        }
    }
}
