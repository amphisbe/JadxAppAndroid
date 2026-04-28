package com.mbridge.msdk.dycreator.baseview.cusview;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.mbridge.msdk.foundation.tools.h0;

/* JADX INFO: loaded from: classes3.dex */
public class SoundImageView extends ImageView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f24771a;

    public SoundImageView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f24771a = true;
    }

    public boolean getStatus() {
        return this.f24771a;
    }

    public void setSoundStatus(boolean z3) {
        this.f24771a = z3;
        if (z3) {
            setImageResource(h0.a(getContext(), "mbridge_reward_sound_open", "drawable"));
        } else {
            setImageResource(h0.a(getContext(), "mbridge_reward_sound_close", "drawable"));
        }
    }

    public SoundImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f24771a = true;
    }

    public SoundImageView(Context context) {
        super(context);
        this.f24771a = true;
    }
}
