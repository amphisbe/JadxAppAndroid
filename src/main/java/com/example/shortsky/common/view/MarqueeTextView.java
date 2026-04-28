package com.example.shortsky.common.view;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import n.C3961e0;

/* JADX INFO: loaded from: classes2.dex */
public class MarqueeTextView extends C3961e0 {
    public MarqueeTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setEllipsize(TextUtils.TruncateAt.MARQUEE);
        setSingleLine(true);
        setMarqueeRepeatLimit(-1);
    }

    @Override // android.view.View
    public final boolean isFocused() {
        return true;
    }
}
