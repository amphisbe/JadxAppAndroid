package H2;

import android.net.Uri;
import android.text.TextUtils;
import java.io.File;
import java.net.URL;

/* JADX INFO: loaded from: classes.dex */
public final class y implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3790a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q f3791b;

    public /* synthetic */ y(q qVar, int i7) {
        this.f3790a = i7;
        this.f3791b = qVar;
    }

    @Override // H2.q
    public final /* bridge */ /* synthetic */ boolean a(Object obj) {
        switch (this.f3790a) {
            case 0:
                break;
            default:
                break;
        }
        return true;
    }

    @Override // H2.q
    public final p b(Object obj, int i7, int i9, B2.h hVar) {
        Uri uriFromFile;
        switch (this.f3790a) {
            case 0:
                String str = (String) obj;
                if (TextUtils.isEmpty(str)) {
                    uriFromFile = null;
                } else if (str.charAt(0) == '/') {
                    uriFromFile = Uri.fromFile(new File(str));
                } else {
                    Uri uri = Uri.parse(str);
                    uriFromFile = uri.getScheme() == null ? Uri.fromFile(new File(str)) : uri;
                }
                if (uriFromFile == null) {
                    return null;
                }
                q qVar = this.f3791b;
                if (qVar.a(uriFromFile)) {
                    return qVar.b(uriFromFile, i7, i9, hVar);
                }
                return null;
            default:
                return this.f3791b.b(new f((URL) obj), i7, i9, hVar);
        }
    }
}
