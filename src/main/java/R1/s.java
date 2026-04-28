package R1;

import android.content.pm.PackageInfo;
import android.os.Build;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class s extends c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Pattern f6943d;

    public s() {
        super("ALGORITHMIC_DARKENING", "ALGORITHMIC_DARKENING");
        this.f6943d = Pattern.compile("\\A\\d+");
    }

    @Override // R1.c
    public final boolean a() {
        return Build.VERSION.SDK_INT >= 33;
    }

    @Override // R1.c
    public final boolean b() {
        boolean zB = super.b();
        if (!zB || Build.VERSION.SDK_INT >= 29) {
            return zB;
        }
        int i7 = Q1.i.f6657a;
        PackageInfo packageInfoA = h.a();
        if (packageInfoA == null) {
            return false;
        }
        Matcher matcher = this.f6943d.matcher(packageInfoA.versionName);
        return matcher.find() && Integer.parseInt(packageInfoA.versionName.substring(matcher.start(), matcher.end())) >= 105;
    }
}
