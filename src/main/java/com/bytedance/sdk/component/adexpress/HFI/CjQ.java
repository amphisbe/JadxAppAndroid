package com.bytedance.sdk.component.adexpress.HFI;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import com.ss.ttm.player.MediaPlayer;

/* JADX INFO: loaded from: classes.dex */
public class CjQ extends lw {
    private AnimatorSet HFI;
    private ImageView JXf;
    private TextView ZAy;
    private ImageView ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private ImageView f18159pc;
    private int ys;

    public CjQ(Context context) {
        super(context);
        this.HFI = new AnimatorSet();
        ed(context);
    }

    private void ed(Context context) {
        addView(com.bytedance.sdk.component.adexpress.JXf.ZAy.ed(context));
        this.ed = (ImageView) findViewById(2097610751);
        this.JXf = (ImageView) findViewById(2097610750);
        this.f18159pc = (ImageView) findViewById(2097610749);
        this.ZAy = (TextView) findViewById(2097610748);
    }

    private void pc() {
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(this, "alphaColor", 0, 60);
        objectAnimatorOfInt.setInterpolator(new LinearInterpolator());
        objectAnimatorOfInt.setDuration(2000L);
        objectAnimatorOfInt.setRepeatCount(-1);
        objectAnimatorOfInt.start();
    }

    @Override // com.bytedance.sdk.component.adexpress.HFI.lw
    public void ZAy(Context context) {
    }

    public float getAlphaColor() {
        return this.ys;
    }

    public void setAlphaColor(int i7) {
        if (i7 < 0 || i7 > 60) {
            return;
        }
        int i9 = i7 + MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_PERFER_VIDEO;
        ImageView imageView = this.f18159pc;
        int iRgb = Color.rgb(i9, i9, i9);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(iRgb, mode);
        int i10 = ((i7 + 20) % 60) + MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_PERFER_VIDEO;
        this.JXf.setColorFilter(Color.rgb(i10, i10, i10), mode);
        int i11 = ((i7 + 40) % 60) + MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_PERFER_VIDEO;
        this.ed.setColorFilter(Color.rgb(i11, i11, i11), mode);
    }

    public void setButtonText(String str) {
        if (this.ZAy == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.ZAy.setText(str);
    }

    @Override // com.bytedance.sdk.component.adexpress.HFI.lw
    public void ZAy() {
        pc();
    }

    @Override // com.bytedance.sdk.component.adexpress.HFI.lw
    public void ed() {
        this.HFI.cancel();
    }
}
