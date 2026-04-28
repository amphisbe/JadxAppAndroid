package l2;

import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;
import p2.l;
import u2.g;

/* JADX INFO: loaded from: classes.dex */
public final class c implements b {
    @Override // l2.b
    public final String a(Object obj, l lVar) {
        Uri uri = (Uri) obj;
        if (!Intrinsics.areEqual(uri.getScheme(), "android.resource")) {
            return uri.toString();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(uri);
        sb2.append('-');
        Configuration configuration = lVar.f35894a.getResources().getConfiguration();
        Bitmap.Config[] configArr = g.f37762a;
        sb2.append(configuration.uiMode & 48);
        return sb2.toString();
    }
}
