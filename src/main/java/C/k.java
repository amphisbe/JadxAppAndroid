package C;

import android.net.Uri;
import androidx.core.content.FileProvider;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class k implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f636a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f637b = new HashMap();

    public k(String str) {
        this.f636a = str;
    }

    public static boolean a(String str, String str2) {
        String strRemoveTrailingSlash = FileProvider.removeTrailingSlash(str);
        String strRemoveTrailingSlash2 = FileProvider.removeTrailingSlash(str2);
        if (!strRemoveTrailingSlash.equals(strRemoveTrailingSlash2)) {
            if (!strRemoveTrailingSlash.startsWith(strRemoveTrailingSlash2 + '/')) {
                return false;
            }
        }
        return true;
    }

    public final File b(Uri uri) {
        String encodedPath = uri.getEncodedPath();
        int iIndexOf = encodedPath.indexOf(47, 1);
        String strDecode = Uri.decode(encodedPath.substring(1, iIndexOf));
        String strDecode2 = Uri.decode(encodedPath.substring(iIndexOf + 1));
        File file = (File) this.f637b.get(strDecode);
        if (file == null) {
            throw new IllegalArgumentException("Unable to find configured root for " + uri);
        }
        File file2 = new File(file, strDecode2);
        try {
            File canonicalFile = file2.getCanonicalFile();
            if (a(canonicalFile.getPath(), file.getPath())) {
                return canonicalFile;
            }
            throw new SecurityException("Resolved path jumped beyond configured root");
        } catch (IOException unused) {
            throw new IllegalArgumentException("Failed to resolve canonical path for " + file2);
        }
    }
}
