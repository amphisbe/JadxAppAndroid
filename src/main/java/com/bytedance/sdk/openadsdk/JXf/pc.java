package com.bytedance.sdk.openadsdk.JXf;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import com.bytedance.sdk.component.utils.hjQ;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract;
import com.bytedance.sdk.openadsdk.utils.DZJ;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class pc extends TTDislikeDialogAbstract {

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private ZAy f18318pc;
    private String ys;

    public interface ZAy {
        void ZAy();

        void ZAy(int i7, FilterWord filterWord);

        void ed();
    }

    public pc(Context context, String str, List<FilterWord> list) {
        super(context, hjQ.HFI(context, "tt_dislikeDialog"));
        this.ZAy = str;
        this.ed = list;
    }

    private void ed() {
        setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.bytedance.sdk.openadsdk.JXf.pc.1
            @Override // android.content.DialogInterface.OnShowListener
            public void onShow(DialogInterface dialogInterface) {
                if (pc.this.f18318pc != null) {
                    ZAy unused = pc.this.f18318pc;
                }
            }
        });
        setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.bytedance.sdk.openadsdk.JXf.pc.2
            @Override // android.content.DialogInterface.OnDismissListener
            public void onDismiss(DialogInterface dialogInterface) {
                if (pc.this.f18318pc != null) {
                    pc.this.f18318pc.ed();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract
    public ViewGroup.LayoutParams getLayoutParams() {
        return new ViewGroup.LayoutParams(DZJ.JXf(getContext()) - 120, -2);
    }

    @Override // com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract
    public View getLayoutView() {
        return new JEb(getContext(), this.JXf, this.ed);
    }

    @Override // com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract, android.app.Dialog
    public void onCreate(Bundle bundle) {
        try {
            super.onCreate(bundle);
            setCanceledOnTouchOutside(true);
            setCancelable(true);
            ZAy();
            ed();
            setMaterialMeta(this.ZAy, this.ed);
        } catch (Throwable unused) {
            dismiss();
        }
    }

    @Override // android.app.Dialog
    public void show() {
        try {
            super.show();
        } catch (WindowManager.BadTokenException unused) {
        }
    }

    public void ZAy(ZAy zAy) {
        this.f18318pc = zAy;
    }

    public void ZAy(String str) {
        this.ys = str;
    }

    @Override // com.bytedance.sdk.openadsdk.JXf.cMH.ed
    public void ZAy(int i7) {
        FilterWord filterWordEd;
        if (cMH.JXf == i7) {
            dismiss();
            return;
        }
        if (cMH.ys == i7) {
            ZAy zAy = this.f18318pc;
            if (zAy != null) {
                zAy.ZAy();
                return;
            }
            return;
        }
        if (cMH.ed != i7 || (filterWordEd = this.JXf.ed()) == null || cMH.ZAy.equals(filterWordEd)) {
            return;
        }
        ZAy zAy2 = this.f18318pc;
        if (zAy2 != null) {
            try {
                zAy2.ZAy(0, filterWordEd);
            } catch (Throwable unused) {
            }
        }
        dismiss();
    }

    private void ZAy() {
        Window window = getWindow();
        if (window == null || window.getAttributes() == null) {
            return;
        }
        window.getAttributes().windowAnimations = 0;
    }
}
