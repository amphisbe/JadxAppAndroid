package com.bytedance.sdk.openadsdk.core.JXf;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.core.JXf.HFI;
import com.bytedance.sdk.openadsdk.core.model.lw;
import com.bytedance.sdk.openadsdk.utils.DZJ;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ys {
    private final HFI.ZAy CjQ;
    private final HFI.ed HFI;
    private lw ZAy;
    private HFI ed;
    private final View.OnAttachStateChangeListener qQ;
    private List<ZAy> JXf = new ArrayList();

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final String f18488pc = "BannerSwiperManager";
    private int ys = -1;

    public ys(lw lwVar, Context context, int i7, int i9) {
        HFI.ed edVar = new HFI.ed() { // from class: com.bytedance.sdk.openadsdk.core.JXf.ys.1
            @Override // com.bytedance.sdk.openadsdk.core.JXf.HFI.ed
            public void ZAy(boolean z3) {
                try {
                    if (z3) {
                        ys.this.pc();
                    } else {
                        ys.this.JXf();
                    }
                } catch (Throwable unused) {
                }
            }
        };
        this.HFI = edVar;
        View.OnAttachStateChangeListener onAttachStateChangeListener = new View.OnAttachStateChangeListener() { // from class: com.bytedance.sdk.openadsdk.core.JXf.ys.2
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view) {
                ys.this.ys();
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view) {
                if (ys.this.JXf != null && !ys.this.JXf.isEmpty()) {
                    for (int i10 = 0; i10 < ys.this.JXf.size(); i10++) {
                        ((ZAy) ys.this.JXf.get(i10)).HFI();
                    }
                }
                ys.this.ys = -1;
                if (ys.this.ed != null) {
                    ys.this.ed.pc();
                }
            }
        };
        this.qQ = onAttachStateChangeListener;
        HFI.ZAy zAy = new HFI.ZAy() { // from class: com.bytedance.sdk.openadsdk.core.JXf.ys.3
            @Override // com.bytedance.sdk.openadsdk.core.JXf.HFI.ZAy
            public void ZAy(boolean z3) {
                if (z3) {
                    ys.this.pc();
                } else {
                    ys.this.JXf();
                }
            }
        };
        this.CjQ = zAy;
        this.ZAy = lwVar;
        HFI hfi = new HFI(context);
        this.ed = hfi;
        hfi.addOnAttachStateChangeListener(onAttachStateChangeListener);
        this.ed.setSwiperWindowFocusChangedListener(edVar);
        this.ed.setSwiperVisibleChangeListener(zAy);
        ZAy(context, i7, i9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void JXf() {
        HFI hfi;
        lw lwVar = this.ZAy;
        if (lwVar != null && lwVar.ed() == 1 && (hfi = this.ed) != null) {
            hfi.HFI();
        }
        if (this.ys >= 0) {
            ed(-1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pc() {
        HFI hfi;
        lw lwVar = this.ZAy;
        if (lwVar != null && lwVar.ed() == 1 && (hfi = this.ed) != null) {
            hfi.ys();
        }
        int i7 = this.ys;
        if (i7 >= 0) {
            ZAy(i7);
            ed(this.ys);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void ys() {
        if (this.ZAy == null) {
            this.ZAy = new lw();
        }
        this.ed.ZAy(TextUtils.equals(this.ZAy.ZAy(), "vertical") ? 1 : 0).ZAy("dot").JXf(false).pc(this.ZAy.pc() == 1).ZAy(this.ZAy.ed() == 1).JXf(this.ZAy.JEb()).ys(this.ZAy.cMH() == 1).pc(this.ZAy.CjQ()).ed(this.ZAy.JXf() == 1).CjQ(this.ZAy.ys()).JEb(this.ZAy.HFI()).qQ(this.ZAy.qQ());
        this.ed.setOnPageChangeListener(new com.bytedance.adsdk.ugeno.HFI.JXf() { // from class: com.bytedance.sdk.openadsdk.core.JXf.ys.4
            @Override // com.bytedance.adsdk.ugeno.HFI.JXf
            public void ZAy(boolean z3, int i7, float f5, int i9) {
            }

            @Override // com.bytedance.adsdk.ugeno.HFI.JXf
            public void ZAy(boolean z3, int i7, int i9, boolean z7, boolean z10) {
                ys.this.JXf(i7);
                ys.this.ys = i7;
                ys.this.ZAy(i7);
                ys.this.ed(i7);
            }

            @Override // com.bytedance.adsdk.ugeno.HFI.JXf
            public void ZAy(boolean z3, int i7) {
                if (i7 == 1 || i7 == 2) {
                    ys.this.ed(-1);
                } else if (i7 == 0) {
                    ys ysVar = ys.this;
                    ysVar.ZAy(ysVar.ys);
                }
            }
        });
        ed(this.JXf);
        this.ed.JXf();
    }

    public void ZAy(Context context, float f5, float f10) {
        int iEd = DZJ.ed(context, f5);
        int iEd2 = DZJ.ed(context, f10);
        ViewGroup.LayoutParams layoutParams = this.ed.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(iEd, iEd2);
        }
        layoutParams.width = iEd;
        layoutParams.height = iEd2;
        this.ed.setLayoutParams(layoutParams);
    }

    public void ed(int i7) {
        ZAy zAy;
        for (int i9 = 0; i9 < this.JXf.size(); i9++) {
            try {
                if (i9 != i7 && (zAy = this.JXf.get(i9)) != null) {
                    zAy.JEb();
                }
            } catch (Throwable th) {
                th.getMessage();
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void JXf(int i7) {
        ZAy zAy;
        try {
            int i9 = this.ys;
            if (i9 != -1 && i9 != i7 && (zAy = this.JXf.get(i9)) != null) {
                zAy.pc();
                zAy.CjQ();
            }
            ZAy zAy2 = this.JXf.get(i7);
            if (zAy2 != null) {
                zAy2.ys();
            }
        } catch (Throwable unused) {
        }
    }

    private void ed(List<ZAy> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i7 = 0; i7 < list.size(); i7++) {
            this.ed.ZAy(list.get(i7).ZAy());
        }
    }

    public void ZAy(List<ZAy> list) {
        this.JXf = list;
    }

    public View ed() {
        return this.ed;
    }

    public void ZAy(final int i7) {
        ZAy zAy;
        try {
            final int size = this.JXf.size();
            if (i7 < size && (zAy = this.JXf.get(i7)) != null) {
                zAy.ZAy(new com.bytedance.sdk.openadsdk.ZAy.ZAy.ed() { // from class: com.bytedance.sdk.openadsdk.core.JXf.ys.5
                    @Override // com.bytedance.sdk.openadsdk.ZAy.ZAy.ed
                    public void ZAy() {
                        int i9 = i7 + 1;
                        if (i9 >= size) {
                            return;
                        }
                        ys.this.ZAy(i9);
                    }
                });
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public void ZAy() {
        if (this.ed != null) {
            try {
                List<ZAy> list = this.JXf;
                if (list != null && !list.isEmpty()) {
                    for (int i7 = 0; i7 < this.JXf.size(); i7++) {
                        this.JXf.get(i7).qQ();
                    }
                }
                this.ys = -1;
                this.ed.pc();
                this.ed.setSwiperWindowFocusChangedListener(null);
                this.ed.setSwiperVisibleChangeListener(null);
                this.ed.removeOnAttachStateChangeListener(this.qQ);
                this.ed = null;
            } catch (Throwable unused) {
            }
        }
    }
}
