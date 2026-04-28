package com.applovin.impl;

import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public class i2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public TextView f14090a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public TextView f14091b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ImageView f14092c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ImageView f14093d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private j2 f14094e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f14095f;

    public void a(int i7) {
        this.f14095f = i7;
    }

    public j2 b() {
        return this.f14094e;
    }

    public int a() {
        return this.f14095f;
    }

    public void a(j2 j2Var) {
        this.f14094e = j2Var;
        this.f14090a.setText(j2Var.k());
        this.f14090a.setTextColor(j2Var.l());
        if (this.f14091b != null) {
            if (!TextUtils.isEmpty(j2Var.f())) {
                this.f14091b.setTypeface(null, 0);
                this.f14091b.setVisibility(0);
                this.f14091b.setText(j2Var.f());
                this.f14091b.setTextColor(j2Var.g());
                if (j2Var.p()) {
                    this.f14091b.setTypeface(null, 1);
                }
            } else {
                this.f14091b.setVisibility(8);
            }
        }
        if (this.f14092c != null) {
            if (j2Var.h() > 0) {
                this.f14092c.setImageResource(j2Var.h());
                this.f14092c.setColorFilter(j2Var.i());
                this.f14092c.setVisibility(0);
            } else {
                this.f14092c.setVisibility(8);
            }
        }
        if (this.f14093d != null) {
            if (j2Var.d() > 0) {
                this.f14093d.setImageResource(j2Var.d());
                this.f14093d.setColorFilter(j2Var.e());
                this.f14093d.setVisibility(0);
                return;
            }
            this.f14093d.setVisibility(8);
        }
    }
}
