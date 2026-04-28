package C0;

import android.content.ClipData;
import android.content.pm.ApkChecksum;
import android.media.ApplicationMediaCapabilities;
import android.view.ContentInfo;

/* JADX INFO: renamed from: C0.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC0352d {
    public static /* bridge */ /* synthetic */ ApkChecksum g(Object obj) {
        return (ApkChecksum) obj;
    }

    public static /* synthetic */ ApplicationMediaCapabilities.Builder i() {
        return new ApplicationMediaCapabilities.Builder();
    }

    public static /* synthetic */ ContentInfo.Builder m(ClipData clipData, int i7) {
        return new ContentInfo.Builder(clipData, i7);
    }

    public static /* bridge */ /* synthetic */ ContentInfo o(Object obj) {
        return (ContentInfo) obj;
    }
}
