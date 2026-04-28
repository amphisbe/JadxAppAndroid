package com.applovin.impl;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.applovin.sdk.AppLovinSdkUtils;

/* JADX INFO: renamed from: com.applovin.impl.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class DialogC1115q extends Dialog {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ViewGroup f15257a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AppLovinSdkUtils.Size f15258b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Activity f15259c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private RelativeLayout f15260d;

    public DialogC1115q(ViewGroup viewGroup, AppLovinSdkUtils.Size size, Activity activity) {
        super(activity, R.style.Theme.Translucent.NoTitleBar);
        this.f15257a = viewGroup;
        this.f15258b = size;
        this.f15259c = activity;
        requestWindowFeature(1);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        this.f15260d.removeView(this.f15257a);
        super.dismiss();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(AppLovinSdkUtils.dpToPx(this.f15259c, this.f15258b.getWidth()), AppLovinSdkUtils.dpToPx(this.f15259c, this.f15258b.getHeight()));
        layoutParams.addRule(13);
        this.f15257a.setLayoutParams(layoutParams);
        int iDpToPx = AppLovinSdkUtils.dpToPx(this.f15259c, 60);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(iDpToPx, iDpToPx);
        layoutParams2.addRule(14);
        layoutParams2.addRule(12);
        ImageButton imageButton = new ImageButton(this.f15259c);
        imageButton.setLayoutParams(layoutParams2);
        imageButton.setImageDrawable(this.f15259c.getResources().getDrawable(com.applovin.sdk.R.drawable.applovin_ic_x_mark));
        imageButton.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageButton.setColorFilter(-1);
        imageButton.setBackground(null);
        final int i7 = 0;
        imageButton.setOnClickListener(new View.OnClickListener(this) { // from class: com.applovin.impl.F0

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ DialogC1115q f13397b;

            {
                this.f13397b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i7) {
                    case 0:
                        this.f13397b.a(view);
                        break;
                    default:
                        this.f13397b.b(view);
                        break;
                }
            }
        });
        RelativeLayout relativeLayout = new RelativeLayout(this.f15259c);
        this.f15260d = relativeLayout;
        relativeLayout.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        this.f15260d.setBackgroundColor(Integer.MIN_VALUE);
        this.f15260d.addView(imageButton);
        this.f15260d.addView(this.f15257a);
        final int i9 = 1;
        this.f15260d.setOnClickListener(new View.OnClickListener(this) { // from class: com.applovin.impl.F0

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ DialogC1115q f13397b;

            {
                this.f13397b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i9) {
                    case 0:
                        this.f13397b.a(view);
                        break;
                    default:
                        this.f13397b.b(view);
                        break;
                }
            }
        });
        setContentView(this.f15260d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(View view) {
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(View view) {
        dismiss();
    }
}
