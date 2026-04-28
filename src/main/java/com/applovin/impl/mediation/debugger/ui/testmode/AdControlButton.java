package com.applovin.impl.mediation.debugger.ui.testmode;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.applovin.impl.AbstractC1100i0;
import com.applovin.impl.C1083a;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.sdk.R;

/* JADX INFO: loaded from: classes.dex */
public class AdControlButton extends RelativeLayout implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final GradientDrawable f14898a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Button f14899b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C1083a f14900c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private b f14901d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private MaxAdFormat f14902e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private a f14903f;

    public interface a {
        void onClick(AdControlButton adControlButton);
    }

    public enum b {
        LOAD,
        LOADING,
        SHOW
    }

    public AdControlButton(Context context) {
        this(context, null, 0);
    }

    private int a(b bVar) {
        return b.LOAD == bVar ? AbstractC1100i0.a(R.color.applovin_sdk_brand_color, getContext()) : b.LOADING == bVar ? AbstractC1100i0.a(R.color.applovin_sdk_brand_color, getContext()) : AbstractC1100i0.a(R.color.applovin_sdk_adControlbutton_brightBlueColor, getContext());
    }

    private String b(b bVar) {
        return b.LOAD == bVar ? "Load" : b.LOADING == bVar ? "" : "Show";
    }

    private void c(b bVar) {
        if (b.LOADING == bVar) {
            setEnabled(false);
            this.f14900c.a();
        } else {
            setEnabled(true);
            this.f14900c.b();
        }
        this.f14899b.setText(b(bVar));
        this.f14898a.setColor(a(bVar));
    }

    public b getControlState() {
        return this.f14901d;
    }

    public MaxAdFormat getFormat() {
        return this.f14902e;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        a aVar = this.f14903f;
        if (aVar != null) {
            aVar.onClick(this);
        }
    }

    public void setControlState(b bVar) {
        if (this.f14901d != bVar) {
            c(bVar);
        }
        this.f14901d = bVar;
    }

    public void setFormat(MaxAdFormat maxAdFormat) {
        this.f14902e = maxAdFormat;
    }

    public void setOnClickListener(a aVar) {
        this.f14903f = aVar;
    }

    public AdControlButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AdControlButton(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        GradientDrawable gradientDrawable = new GradientDrawable();
        this.f14898a = gradientDrawable;
        Button button = new Button(getContext());
        this.f14899b = button;
        C1083a c1083a = new C1083a(getContext(), 20, android.R.attr.progressBarStyleSmall);
        this.f14900c = c1083a;
        b bVar = b.LOAD;
        this.f14901d = bVar;
        setBackgroundColor(0);
        FrameLayout frameLayout = new FrameLayout(context);
        addView(frameLayout, new FrameLayout.LayoutParams(-1, -1, 17));
        button.setOnClickListener(this);
        frameLayout.addView(button, new FrameLayout.LayoutParams(-1, -1, 17));
        gradientDrawable.setCornerRadius(20.0f);
        button.setBackground(gradientDrawable);
        a();
        c1083a.setColor(-1);
        addView(c1083a, new FrameLayout.LayoutParams(-1, -1, 17));
        c(bVar);
    }

    private void a() {
        this.f14899b.setTextColor(new ColorStateList(new int[][]{new int[]{android.R.attr.state_pressed}, new int[0]}, new int[]{AbstractC1100i0.a(R.color.applovin_sdk_highlightTextColor, getContext()), -1}));
    }
}
