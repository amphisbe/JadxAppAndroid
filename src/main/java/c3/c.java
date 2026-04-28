package C3;

import W9.l;
import android.graphics.Color;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends ClickableSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f863a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Typeface f864b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l f865c;

    public c(String color, l lVar) {
        Intrinsics.checkNotNullParameter(color, "color");
        this.f863a = Integer.valueOf(Color.parseColor(color));
        this.f864b = null;
        this.f865c = lVar;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View widget) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        l lVar = this.f865c;
        if (lVar != null) {
            lVar.invoke(widget);
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint ds) {
        Intrinsics.checkNotNullParameter(ds, "ds");
        Integer num = this.f863a;
        if (num != null) {
            ds.setColor(num.intValue());
        }
        Typeface typeface = this.f864b;
        if (typeface != null) {
            ds.setTypeface(typeface);
        }
    }
}
