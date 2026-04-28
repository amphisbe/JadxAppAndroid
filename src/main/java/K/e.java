package K;

import B.AbstractC0342t;
import android.os.Build;
import android.text.PrecomputedText;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextPaint f4596a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextDirectionHeuristic f4597b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4598c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f4599d;

    public e(TextPaint textPaint, TextDirectionHeuristic textDirectionHeuristic, int i7, int i9) {
        if (Build.VERSION.SDK_INT >= 29) {
            AbstractC0342t.k(textPaint).setBreakStrategy(i7).setHyphenationFrequency(i9).setTextDirection(textDirectionHeuristic).build();
        }
        this.f4596a = textPaint;
        this.f4597b = textDirectionHeuristic;
        this.f4598c = i7;
        this.f4599d = i9;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        if (this.f4598c == eVar.f4598c && this.f4599d == eVar.f4599d) {
            TextPaint textPaint = this.f4596a;
            float textSize = textPaint.getTextSize();
            TextPaint textPaint2 = eVar.f4596a;
            return textSize == textPaint2.getTextSize() && textPaint.getTextScaleX() == textPaint2.getTextScaleX() && textPaint.getTextSkewX() == textPaint2.getTextSkewX() && textPaint.getLetterSpacing() == textPaint2.getLetterSpacing() && TextUtils.equals(textPaint.getFontFeatureSettings(), textPaint2.getFontFeatureSettings()) && textPaint.getFlags() == textPaint2.getFlags() && textPaint.getTextLocales().equals(textPaint2.getTextLocales()) && (textPaint.getTypeface() != null ? textPaint.getTypeface().equals(textPaint2.getTypeface()) : textPaint2.getTypeface() == null) && this.f4597b == eVar.f4597b;
        }
        return false;
    }

    public final int hashCode() {
        TextPaint textPaint = this.f4596a;
        return Objects.hash(Float.valueOf(textPaint.getTextSize()), Float.valueOf(textPaint.getTextScaleX()), Float.valueOf(textPaint.getTextSkewX()), Float.valueOf(textPaint.getLetterSpacing()), Integer.valueOf(textPaint.getFlags()), textPaint.getTextLocales(), textPaint.getTypeface(), Boolean.valueOf(textPaint.isElegantTextHeight()), this.f4597b, Integer.valueOf(this.f4598c), Integer.valueOf(this.f4599d));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("{");
        StringBuilder sb3 = new StringBuilder("textSize=");
        TextPaint textPaint = this.f4596a;
        sb3.append(textPaint.getTextSize());
        sb2.append(sb3.toString());
        sb2.append(", textScaleX=" + textPaint.getTextScaleX());
        sb2.append(", textSkewX=" + textPaint.getTextSkewX());
        sb2.append(", letterSpacing=" + textPaint.getLetterSpacing());
        sb2.append(", elegantTextHeight=" + textPaint.isElegantTextHeight());
        sb2.append(", textLocale=" + textPaint.getTextLocales());
        sb2.append(", typeface=" + textPaint.getTypeface());
        sb2.append(", variationSettings=" + textPaint.getFontVariationSettings());
        sb2.append(", textDir=" + this.f4597b);
        sb2.append(", breakStrategy=" + this.f4598c);
        sb2.append(", hyphenationFrequency=" + this.f4599d);
        sb2.append("}");
        return sb2.toString();
    }

    public e(PrecomputedText.Params params) {
        this.f4596a = params.getTextPaint();
        this.f4597b = params.getTextDirection();
        this.f4598c = params.getBreakStrategy();
        this.f4599d = params.getHyphenationFrequency();
    }
}
