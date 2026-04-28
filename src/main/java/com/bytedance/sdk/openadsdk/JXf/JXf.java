package com.bytedance.sdk.openadsdk.JXf;

import android.app.Activity;
import android.content.Context;
import com.bytedance.sdk.component.utils.VN;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.JXf.QgL;
import com.bytedance.sdk.openadsdk.JXf.pc;
import com.bytedance.sdk.openadsdk.core.Ztl;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class JXf implements Ztl {
    private pc JXf;
    public QgL ZAy;
    private final Context ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private boolean f18314pc;
    private Ztl.ZAy ys;

    public JXf(Context context, String str, List<FilterWord> list, String str2, hjQ hjq) {
        this.ed = context;
        ZAy(str, list, str2, hjq);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pc() {
        Context context = this.ed;
        if (!(context instanceof Activity) || ((Activity) context).isFinishing() || this.ZAy.isShowing()) {
            return;
        }
        this.ZAy.show();
    }

    private void ZAy(String str, List<FilterWord> list, String str2, hjQ hjq) {
        this.JXf = new pc(this.ed, str, list);
        QgL qgL = new QgL(this.ed, this.JXf.getDislikeManager());
        this.ZAy = qgL;
        qgL.ZAy(str2, hjq);
        this.ZAy.ZAy(new QgL.ZAy() { // from class: com.bytedance.sdk.openadsdk.JXf.JXf.1
            @Override // com.bytedance.sdk.openadsdk.JXf.QgL.ZAy
            public void JXf() {
                JXf.this.ZAy();
            }

            @Override // com.bytedance.sdk.openadsdk.JXf.QgL.ZAy
            public void ZAy() {
            }

            @Override // com.bytedance.sdk.openadsdk.JXf.QgL.ZAy
            public void ed() {
                JXf.this.ZAy();
            }

            @Override // com.bytedance.sdk.openadsdk.JXf.QgL.ZAy
            public void ZAy(int i7, FilterWord filterWord, String str3) {
                JXf.this.JXf.onSuggestionSubmit(str3);
                JXf.this.ZAy();
            }
        });
        this.JXf.ZAy(new pc.ZAy() { // from class: com.bytedance.sdk.openadsdk.JXf.JXf.2
            @Override // com.bytedance.sdk.openadsdk.JXf.pc.ZAy
            public void ZAy() {
                JXf.this.ZAy(true);
                if (JXf.this.JXf != null && JXf.this.JXf.isShowing()) {
                    JXf.this.JXf.hide();
                }
                JXf.this.pc();
            }

            @Override // com.bytedance.sdk.openadsdk.JXf.pc.ZAy
            public void ed() {
                try {
                    if (JXf.this.ys != null) {
                        JXf.this.ys.ZAy();
                    }
                } catch (Throwable th) {
                    VN.ZAy("TTAdDislikeImpl", "dislike callback cancel error: ", th);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.JXf.pc.ZAy
            public void ZAy(int i7, FilterWord filterWord) {
                try {
                    if (!filterWord.hasSecondOptions() && JXf.this.ys != null) {
                        JXf.this.ys.ZAy(i7, filterWord.getName());
                    }
                    filterWord.getName();
                } catch (Throwable unused) {
                }
            }
        });
    }

    public boolean JXf() {
        return this.f18314pc;
    }

    @Override // com.bytedance.sdk.openadsdk.core.Ztl
    public void ed() {
        pc pcVar = this.JXf;
        if (pcVar != null) {
            pcVar.destroy();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.Ztl
    public void ZAy() {
        Context context = this.ed;
        if (!(context instanceof Activity) || ((Activity) context).isFinishing() || this.JXf.isShowing()) {
            return;
        }
        this.JXf.show();
    }

    @Override // com.bytedance.sdk.openadsdk.core.Ztl
    public void ZAy(Ztl.ZAy zAy) {
        this.ys = zAy;
    }

    public void ZAy(String str) {
        pc pcVar = this.JXf;
        if (pcVar != null) {
            pcVar.ZAy(str);
        }
    }

    public void ZAy(boolean z3) {
        this.f18314pc = z3;
    }
}
