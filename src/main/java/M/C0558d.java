package M;

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;
import java.util.Locale;

/* JADX INFO: renamed from: M.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0558d implements InterfaceC0556c, InterfaceC0560e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5504a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ClipData f5505b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5506c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f5507d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Uri f5508e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Bundle f5509f;

    public /* synthetic */ C0558d() {
    }

    @Override // M.InterfaceC0556c
    public void a(Uri uri) {
        this.f5508e = uri;
    }

    @Override // M.InterfaceC0556c
    public void b(int i7) {
        this.f5507d = i7;
    }

    @Override // M.InterfaceC0556c
    public C0562f build() {
        return new C0562f(new C0558d(this));
    }

    @Override // M.InterfaceC0560e
    public ContentInfo e() {
        return null;
    }

    @Override // M.InterfaceC0560e
    public ClipData g() {
        return this.f5505b;
    }

    @Override // M.InterfaceC0560e
    public int getSource() {
        return this.f5506c;
    }

    @Override // M.InterfaceC0556c
    public void setExtras(Bundle bundle) {
        this.f5509f = bundle;
    }

    public String toString() {
        String str;
        switch (this.f5504a) {
            case 1:
                StringBuilder sb2 = new StringBuilder("ContentInfoCompat{clip=");
                sb2.append(this.f5505b.getDescription());
                sb2.append(", source=");
                int i7 = this.f5506c;
                sb2.append(i7 != 0 ? i7 != 1 ? i7 != 2 ? i7 != 3 ? i7 != 4 ? i7 != 5 ? String.valueOf(i7) : "SOURCE_PROCESS_TEXT" : "SOURCE_AUTOFILL" : "SOURCE_DRAG_AND_DROP" : "SOURCE_INPUT_METHOD" : "SOURCE_CLIPBOARD" : "SOURCE_APP");
                sb2.append(", flags=");
                int i9 = this.f5507d;
                sb2.append((i9 & 1) != 0 ? "FLAG_CONVERT_TO_PLAIN_TEXT" : String.valueOf(i9));
                Uri uri = this.f5508e;
                if (uri == null) {
                    str = "";
                } else {
                    str = ", hasLinkUri(" + uri.toString().length() + ")";
                }
                sb2.append(str);
                return com.mbridge.msdk.video.bt.component.e.i(sb2, this.f5509f != null ? ", hasExtras" : "", "}");
            default:
                return super.toString();
        }
    }

    @Override // M.InterfaceC0560e
    public int y() {
        return this.f5507d;
    }

    public C0558d(C0558d c0558d) {
        ClipData clipData = c0558d.f5505b;
        clipData.getClass();
        this.f5505b = clipData;
        int i7 = c0558d.f5506c;
        if (i7 < 0) {
            Locale locale = Locale.US;
            throw new IllegalArgumentException("source is out of range of [0, 5] (too low)");
        }
        if (i7 > 5) {
            Locale locale2 = Locale.US;
            throw new IllegalArgumentException("source is out of range of [0, 5] (too high)");
        }
        this.f5506c = i7;
        int i9 = c0558d.f5507d;
        if ((i9 & 1) == i9) {
            this.f5507d = i9;
            this.f5508e = c0558d.f5508e;
            this.f5509f = c0558d.f5509f;
        } else {
            throw new IllegalArgumentException("Requested flags 0x" + Integer.toHexString(i9) + ", but only 0x" + Integer.toHexString(1) + " are allowed");
        }
    }
}
