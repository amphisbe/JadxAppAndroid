package P6;

import android.text.TextUtils;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import r6.C4350b;

/* JADX INFO: loaded from: classes3.dex */
public final class k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f6375b = TimeUnit.HOURS.toSeconds(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Pattern f6376c = Pattern.compile("\\AA[\\w-]{38}\\z");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static k f6377d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C4350b f6378a;

    public k(C4350b c4350b) {
        this.f6378a = c4350b;
    }

    public final boolean a(Q6.a aVar) {
        if (TextUtils.isEmpty(aVar.f6711c)) {
            return true;
        }
        long j = aVar.f6714f + aVar.f6713e;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        this.f6378a.getClass();
        return j < timeUnit.toSeconds(System.currentTimeMillis()) + f6375b;
    }
}
