package I0;

import H0.o;
import android.os.Looper;
import com.facebook.ads.AdError;
import y0.C4655q;

/* JADX INFO: loaded from: classes.dex */
public final class f implements h {
    @Override // I0.h
    public final int a(C4655q c4655q) {
        return c4655q.f39181o != null ? 1 : 0;
    }

    @Override // I0.h
    public final V6.c b(Looper looper, d dVar, C4655q c4655q) {
        if (c4655q.f39181o == null) {
            return null;
        }
        return new V6.c(new b(new o(), AdError.MEDIAVIEW_MISSING_ERROR_CODE), 12);
    }
}
