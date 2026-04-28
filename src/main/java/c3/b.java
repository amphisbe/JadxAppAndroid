package C3;

import android.graphics.Color;
import android.text.style.ForegroundColorSpan;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends ForegroundColorSpan {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(String color) {
        super(Color.parseColor(color));
        Intrinsics.checkNotNullParameter(color, "color");
    }
}
