package com.applovin.impl;

import android.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class k2 extends BaseAdapter implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected Context f14214a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List f14215b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map f14216c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a f14217d;

    public interface a {
        void a(d2 d2Var, j2 j2Var);
    }

    public k2(Context context) {
        this.f14214a = context.getApplicationContext();
    }

    public j2 a() {
        return null;
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public boolean areAllItemsEnabled() {
        return false;
    }

    public abstract int b();

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public j2 getItem(int i7) {
        return (j2) this.f14215b.get(i7);
    }

    public abstract List c(int i7);

    public void c() {
        AppLovinSdkUtils.runOnUiThread(new M(this, 5));
    }

    public abstract int d(int i7);

    public abstract j2 e(int i7);

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f14215b.size();
    }

    @Override // android.widget.Adapter
    public long getItemId(int i7) {
        return i7;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int i7) {
        return getItem(i7).m();
    }

    @Override // android.widget.Adapter
    public View getView(int i7, View view, ViewGroup viewGroup) {
        i2 i2Var;
        j2 item = getItem(i7);
        if (view == null) {
            view = LayoutInflater.from(viewGroup.getContext()).inflate(item.j(), viewGroup, false);
            i2Var = new i2();
            i2Var.f14090a = (TextView) view.findViewById(R.id.text1);
            i2Var.f14091b = (TextView) view.findViewById(R.id.text2);
            i2Var.f14092c = (ImageView) view.findViewById(com.applovin.sdk.R.id.imageView);
            i2Var.f14093d = (ImageView) view.findViewById(com.applovin.sdk.R.id.detailImageView);
            view.setTag(i2Var);
            view.setOnClickListener(this);
            view.setBackground(a(view));
        } else {
            i2Var = (i2) view.getTag();
        }
        i2Var.a(i7);
        i2Var.a(item);
        view.setEnabled(item.o());
        return view;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return j2.n();
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public boolean isEnabled(int i7) {
        return getItem(i7).o();
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        int i7;
        this.f14215b = new ArrayList();
        int iB = b();
        this.f14216c = new HashMap(iB);
        j2 j2VarA = a();
        if (j2VarA != null) {
            this.f14215b.add(j2VarA);
            i7 = 1;
        } else {
            i7 = 0;
        }
        for (int i9 = 0; i9 < iB; i9++) {
            int iD = d(i9);
            if (iD != 0) {
                this.f14215b.add(e(i9));
                this.f14215b.addAll(c(i9));
                this.f14216c.put(Integer.valueOf(i9), Integer.valueOf(i7));
                i7 = iD + 1 + i7;
            }
        }
        this.f14215b.add(new j4(""));
        super.notifyDataSetChanged();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        i2 i2Var = (i2) view.getTag();
        j2 j2VarB = i2Var.b();
        d2 d2VarA = a(i2Var.a());
        a aVar = this.f14217d;
        if (aVar == null || d2VarA == null) {
            return;
        }
        aVar.a(d2VarA, j2VarB);
    }

    public void a(a aVar) {
        this.f14217d = aVar;
    }

    private d2 a(int i7) {
        for (int i9 = 0; i9 < b(); i9++) {
            Integer num = (Integer) this.f14216c.get(Integer.valueOf(i9));
            if (num != null) {
                if (i7 <= num.intValue() + d(i9)) {
                    return new d2(i9, i7 - (num.intValue() + 1));
                }
            }
        }
        return null;
    }

    private Drawable a(View view) {
        Drawable background = view.getBackground();
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(AbstractC1100i0.a(com.applovin.sdk.R.color.applovin_sdk_highlightListItemColor, this.f14214a));
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_pressed}, gradientDrawable);
        stateListDrawable.addState(new int[0], background);
        return stateListDrawable;
    }
}
