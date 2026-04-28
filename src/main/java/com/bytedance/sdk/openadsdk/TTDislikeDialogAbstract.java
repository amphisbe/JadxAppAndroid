package com.bytedance.sdk.openadsdk;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.JXf.cMH;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class TTDislikeDialogAbstract extends Dialog implements cMH.ed {
    protected final cMH JXf;
    protected String ZAy;
    protected List<FilterWord> ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private View f18325pc;

    public TTDislikeDialogAbstract(Context context) {
        super(context);
        cMH cmh = new cMH();
        this.JXf = cmh;
        cmh.ZAy(this);
    }

    public void destroy() {
        cMH cmh = this.JXf;
        if (cmh != null) {
            cmh.ZAy();
        }
    }

    public cMH getDislikeManager() {
        return this.JXf;
    }

    public abstract ViewGroup.LayoutParams getLayoutParams();

    public abstract View getLayoutView();

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f18325pc = getLayoutView();
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        View view = this.f18325pc;
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(-1, -1);
        }
        setContentView(view, layoutParams);
    }

    public void onSuggestionSubmit(String str) {
        cMH cmh = this.JXf;
        if (cmh != null) {
            cmh.JXf(str);
        }
    }

    public void setMaterialMeta(String str, List<FilterWord> list) {
        this.ZAy = str;
        this.ed = list;
        this.JXf.ZAy(str);
        this.JXf.ZAy(this.ed);
    }

    public TTDislikeDialogAbstract(Context context, int i7) {
        super(context, i7);
        cMH cmh = new cMH();
        this.JXf = cmh;
        cmh.ZAy(this);
    }
}
