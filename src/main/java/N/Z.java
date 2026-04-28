package n;

import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public abstract class Z {
    public static int a(TextView textView) {
        return textView.getAutoSizeStepGranularity();
    }

    public static void b(TextView textView, int i7, int i9, int i10, int i11) {
        textView.setAutoSizeTextTypeUniformWithConfiguration(i7, i9, i10, i11);
    }

    public static void c(TextView textView, int[] iArr, int i7) {
        textView.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i7);
    }

    public static boolean d(TextView textView, String str) {
        return textView.setFontVariationSettings(str);
    }
}
