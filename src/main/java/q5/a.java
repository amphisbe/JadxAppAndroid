package Q5;

import android.content.Context;
import com.facebook.appevents.g;
import com.formal.shortsky.R;
import k6.AbstractC3777b;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f6703f = (int) Math.round(5.1000000000000005d);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f6704a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6705b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f6706c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f6707d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f6708e;

    public a(Context context) {
        boolean zW = AbstractC3777b.w(context, R.attr.elevationOverlayEnabled, false);
        int iQ = g.q(context, R.attr.elevationOverlayColor, 0);
        int iQ2 = g.q(context, R.attr.elevationOverlayAccentColor, 0);
        int iQ3 = g.q(context, R.attr.colorSurface, 0);
        float f5 = context.getResources().getDisplayMetrics().density;
        this.f6704a = zW;
        this.f6705b = iQ;
        this.f6706c = iQ2;
        this.f6707d = iQ3;
        this.f6708e = f5;
    }
}
