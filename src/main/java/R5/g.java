package R5;

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes3.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public CharSequence f7027a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextPaint f7028b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f7029c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f7030d;
    public boolean j;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Layout.Alignment f7031e = Layout.Alignment.ALIGN_NORMAL;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f7032f = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f7033g = 1.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f7034h = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f7035i = true;
    public TextUtils.TruncateAt k = null;

    public g(CharSequence charSequence, TextPaint textPaint, int i7) {
        this.f7027a = charSequence;
        this.f7028b = textPaint;
        this.f7029c = i7;
        this.f7030d = charSequence.length();
    }

    public final StaticLayout a() {
        if (this.f7027a == null) {
            this.f7027a = "";
        }
        int iMax = Math.max(0, this.f7029c);
        CharSequence charSequenceEllipsize = this.f7027a;
        int i7 = this.f7032f;
        TextPaint textPaint = this.f7028b;
        if (i7 == 1) {
            charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, textPaint, iMax, this.k);
        }
        int iMin = Math.min(charSequenceEllipsize.length(), this.f7030d);
        this.f7030d = iMin;
        if (this.j && this.f7032f == 1) {
            this.f7031e = Layout.Alignment.ALIGN_OPPOSITE;
        }
        StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(charSequenceEllipsize, 0, iMin, textPaint, iMax);
        builderObtain.setAlignment(this.f7031e);
        builderObtain.setIncludePad(this.f7035i);
        builderObtain.setTextDirection(this.j ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR);
        TextUtils.TruncateAt truncateAt = this.k;
        if (truncateAt != null) {
            builderObtain.setEllipsize(truncateAt);
        }
        builderObtain.setMaxLines(this.f7032f);
        float f5 = this.f7033g;
        if (f5 != 1.0f) {
            builderObtain.setLineSpacing(0.0f, f5);
        }
        if (this.f7032f > 1) {
            builderObtain.setHyphenationFrequency(this.f7034h);
        }
        return builderObtain.build();
    }
}
