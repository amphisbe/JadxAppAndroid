package T5;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.view.View;
import com.formal.shortsky.R;
import d.C3281b;
import k6.AbstractC3777b;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TimeInterpolator f7581a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f7582b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f7583c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f7584d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f7585e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C3281b f7586f;

    public a(View view) {
        this.f7582b = view;
        Context context = view.getContext();
        this.f7581a = AbstractC3777b.y(context, R.attr.motionEasingStandardDecelerateInterpolator, O.a.b(0.0f, 0.0f, 0.0f, 1.0f));
        this.f7583c = AbstractC3777b.x(context, R.attr.motionDurationMedium2, 300);
        this.f7584d = AbstractC3777b.x(context, R.attr.motionDurationShort3, 150);
        this.f7585e = AbstractC3777b.x(context, R.attr.motionDurationShort2, 100);
    }
}
