package Pb;

import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.text.DateFormat;
import java.util.Date;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes4.dex */
public final class r {
    public static final Pattern j = Pattern.compile("(\\d{2,4})[^\\d]*");
    public static final Pattern k = Pattern.compile("(?i)(jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec).*");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final Pattern f6629l = Pattern.compile("(\\d{1,2})[^\\d]*");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Pattern f6630m = Pattern.compile("(\\d{1,2}):(\\d{1,2}):(\\d{1,2})[^\\d]*");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6631a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f6632b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f6633c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f6634d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f6635e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f6636f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f6637g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f6638h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f6639i;

    public r(String str, String str2, long j9, String str3, String str4, boolean z3, boolean z7, boolean z10, boolean z11) {
        this.f6631a = str;
        this.f6632b = str2;
        this.f6633c = j9;
        this.f6634d = str3;
        this.f6635e = str4;
        this.f6636f = z3;
        this.f6637g = z7;
        this.f6638h = z10;
        this.f6639i = z11;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof r) {
            r rVar = (r) obj;
            if (Intrinsics.areEqual(rVar.f6631a, this.f6631a) && Intrinsics.areEqual(rVar.f6632b, this.f6632b) && rVar.f6633c == this.f6633c && Intrinsics.areEqual(rVar.f6634d, this.f6634d) && Intrinsics.areEqual(rVar.f6635e, this.f6635e) && rVar.f6636f == this.f6636f && rVar.f6637g == this.f6637g && rVar.f6638h == this.f6638h && rVar.f6639i == this.f6639i) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f6639i) + com.mbridge.msdk.video.bt.component.e.b(com.mbridge.msdk.video.bt.component.e.b(com.mbridge.msdk.video.bt.component.e.b(AbstractC3879d.f(AbstractC3879d.f(AbstractC4549a.c(this.f6633c, AbstractC3879d.f(AbstractC3879d.f(TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER, 31, this.f6631a), 31, this.f6632b), 31), 31, this.f6634d), 31, this.f6635e), 31, this.f6636f), 31, this.f6637g), 31, this.f6638h);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f6631a);
        sb2.append('=');
        sb2.append(this.f6632b);
        if (this.f6638h) {
            long j9 = this.f6633c;
            if (j9 == Long.MIN_VALUE) {
                sb2.append("; max-age=0");
            } else {
                sb2.append("; expires=");
                Date date = new Date(j9);
                Ub.c cVar = Ub.d.f7884a;
                Intrinsics.checkNotNullParameter(date, "<this>");
                String str = ((DateFormat) Ub.d.f7884a.get()).format(date);
                Intrinsics.checkNotNullExpressionValue(str, "STANDARD_DATE_FORMAT.get().format(this)");
                sb2.append(str);
            }
        }
        if (!this.f6639i) {
            sb2.append("; domain=");
            sb2.append(this.f6634d);
        }
        sb2.append("; path=");
        sb2.append(this.f6635e);
        if (this.f6636f) {
            sb2.append("; secure");
        }
        if (this.f6637g) {
            sb2.append("; httponly");
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString()");
        return string;
    }
}
