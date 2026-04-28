package com.bytedance.sdk.shortplay.api.view;

import android.content.Context;
import android.graphics.Color;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.shortplay.a.p;
import com.bytedance.sdk.shortplay.api.view.PSSeekBar;

/* JADX INFO: loaded from: classes2.dex */
public class PSVideoProgressBar extends FrameLayout implements Handler.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Handler f19117a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextView f19118b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TextView f19119c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private LinearLayout f19120d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private PSSeekBar.OnSeekBarChangeListener f19121e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f19122f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private PSSeekBar f19123g;

    public PSVideoProgressBar(@NonNull Context context) {
        super(context);
        this.f19117a = new Handler(Looper.getMainLooper(), this);
        a();
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(@NonNull Message message) {
        if (message.what == 1) {
            showDragState(false);
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f19117a.removeCallbacksAndMessages(null);
    }

    public void setMaxSeconds(int i7) {
        this.f19123g.setMax(i7);
        long[] jArrA = p.a(i7);
        StringBuilder sb2 = new StringBuilder();
        long j = jArrA[0];
        if (j <= 9) {
            sb2.append(0);
            j = jArrA[0];
        }
        sb2.append(j);
        sb2.append(":");
        long j9 = jArrA[1];
        if (j9 > 9) {
            sb2.append(j9);
        } else {
            sb2.append(0);
            sb2.append(jArrA[1]);
        }
        this.f19119c.setText(sb2.toString());
        if (getVisibility() != 0) {
            setVisibility(0);
        }
    }

    public void setProgressSeconds(int i7) {
        if (this.f19122f) {
            return;
        }
        this.f19123g.setProgress(i7, false);
        if (getVisibility() != 0) {
            setVisibility(0);
        }
    }

    public void setSeekBarChangeListener(PSSeekBar.OnSeekBarChangeListener onSeekBarChangeListener) {
        this.f19121e = onSeekBarChangeListener;
    }

    public void showDragState(boolean z3) {
        PSSeekBar pSSeekBar = this.f19123g;
        if (pSSeekBar == null) {
            return;
        }
        pSSeekBar.setDragging(z3);
    }

    public PSVideoProgressBar(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f19117a = new Handler(Looper.getMainLooper(), this);
        a();
    }

    private void a() {
        setVisibility(4);
        this.f19120d = new LinearLayout(getContext());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 80;
        layoutParams.bottomMargin = p.a(getContext(), 120);
        this.f19120d.setGravity(17);
        this.f19120d.setOrientation(0);
        this.f19120d.setVisibility(8);
        addView(this.f19120d, layoutParams);
        this.f19118b = new TextView(getContext());
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, -2);
        layoutParams2.weight = 1.0f;
        this.f19118b.setGravity(5);
        this.f19118b.setTextColor(-1);
        this.f19118b.setTextSize(22.0f);
        this.f19120d.addView(this.f19118b, layoutParams2);
        TextView textView = new TextView(getContext());
        textView.setPadding(p.a(getContext(), 14), 0, p.a(getContext(), 14), 0);
        textView.setText("|");
        int color = Color.parseColor("#99FFFFFF");
        textView.setTextColor(color);
        textView.setTextSize(22.0f);
        this.f19120d.addView(textView, new LinearLayout.LayoutParams(-2, -2));
        TextView textView2 = new TextView(getContext());
        this.f19119c = textView2;
        textView2.setGravity(3);
        this.f19119c.setTextColor(color);
        this.f19119c.setTextSize(22.0f);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(0, -2);
        layoutParams3.weight = 1.0f;
        this.f19120d.addView(this.f19119c, layoutParams3);
        this.f19123g = new PSSeekBar(getContext());
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-1, p.a(getContext(), 40));
        layoutParams4.gravity = 80;
        int iA = p.a(getContext(), 24);
        layoutParams4.rightMargin = iA;
        layoutParams4.leftMargin = iA;
        addView(this.f19123g, layoutParams4);
        this.f19123g.setSeekBarChangeListener(new PSSeekBar.OnSeekBarChangeListener() { // from class: com.bytedance.sdk.shortplay.api.view.PSVideoProgressBar.1
            @Override // com.bytedance.sdk.shortplay.api.view.PSSeekBar.OnSeekBarChangeListener
            public void onProgressChanged(int i7, boolean z3) {
                if (z3) {
                    PSVideoProgressBar.a(PSVideoProgressBar.this, i7);
                }
                if (PSVideoProgressBar.this.f19121e != null) {
                    PSVideoProgressBar.this.f19121e.onProgressChanged(i7, z3);
                }
            }

            @Override // com.bytedance.sdk.shortplay.api.view.PSSeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(PSSeekBar pSSeekBar) {
                PSVideoProgressBar.this.f19122f = true;
                PSVideoProgressBar.this.f19120d.setVisibility(0);
                PSVideoProgressBar.a(PSVideoProgressBar.this, pSSeekBar.getProgress());
                PSVideoProgressBar.this.showDragState(true);
                if (PSVideoProgressBar.this.f19121e != null) {
                    PSVideoProgressBar.this.f19121e.onStartTrackingTouch(pSSeekBar);
                }
            }

            @Override // com.bytedance.sdk.shortplay.api.view.PSSeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(PSSeekBar pSSeekBar) {
                PSVideoProgressBar.this.f19122f = false;
                PSVideoProgressBar.this.f19120d.setVisibility(8);
                PSVideoProgressBar.this.f19117a.sendEmptyMessageDelayed(1, 1000L);
                if (PSVideoProgressBar.this.f19121e != null) {
                    PSVideoProgressBar.this.f19121e.onStopTrackingTouch(pSSeekBar);
                }
            }
        });
    }

    public PSVideoProgressBar(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f19117a = new Handler(Looper.getMainLooper(), this);
        a();
    }

    public static /* synthetic */ void a(PSVideoProgressBar pSVideoProgressBar, long j) {
        long[] jArrA = p.a(j);
        StringBuilder sb2 = new StringBuilder();
        long j9 = jArrA[0];
        if (j9 <= 9) {
            sb2.append(0);
            j9 = jArrA[0];
        }
        sb2.append(j9);
        sb2.append(":");
        long j10 = jArrA[1];
        if (j10 > 9) {
            sb2.append(j10);
        } else {
            sb2.append(0);
            sb2.append(jArrA[1]);
        }
        pSVideoProgressBar.f19118b.setText(sb2.toString());
    }
}
