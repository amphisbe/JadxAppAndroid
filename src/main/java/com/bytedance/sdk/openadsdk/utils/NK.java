package com.bytedance.sdk.openadsdk.utils;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.bytedance.sdk.openadsdk.ApmHelper;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class NK {

    public class ZAy implements ViewTreeObserver.OnGlobalLayoutListener {
        final /* synthetic */ boolean JXf;
        View ZAy = null;
        final /* synthetic */ ViewGroup ed;

        public ZAy(ViewGroup viewGroup, boolean z3) {
            this.ed = viewGroup;
            this.JXf = z3;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            try {
                ed edVar = (ed) this.ed.getTag(520093765);
                if (this.ZAy == null) {
                    ViewGroup viewGroup = this.ed;
                    NK.ed(viewGroup, edVar, (Integer) viewGroup.getTag(520093766), this.JXf);
                    return;
                }
                Rect rect = new Rect();
                this.ZAy.getGlobalVisibleRect(rect);
                Rect rect2 = new Rect();
                this.ed.getGlobalVisibleRect(rect2);
                if (rect.contains(rect2)) {
                    if (edVar != null) {
                        edVar.ZAy(this.ed, false);
                    }
                    this.ed.setTag(520093763, Boolean.FALSE);
                } else {
                    if (edVar != null) {
                        edVar.ZAy(this.ed, true);
                    }
                    this.ed.setTag(520093763, Boolean.TRUE);
                }
            } catch (Exception e2) {
                ApmHelper.reportCustomError("onGlobalLayout exception " + this.ed.getTag(520093765), "ViewUtils", e2);
            }
        }
    }

    public interface ed {
        void ZAy();

        void ZAy(View view, boolean z3);

        void ZAy(boolean z3);

        void ed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void ed(View view, ed edVar, Integer num, boolean z3) {
        if (edVar == null) {
            return;
        }
        if (num == null) {
            num = 0;
        }
        edVar.ZAy(view, ZAy(view, num.intValue(), z3));
    }

    public static void ZAy(final ViewGroup viewGroup, boolean z3, int i7, final boolean z7, ed edVar, List<ViewGroup> list) {
        viewGroup.setTag(520093765, edVar);
        viewGroup.setTag(520093766, Integer.valueOf(i7));
        if (viewGroup.getTag(520093764) == Boolean.TRUE) {
            return;
        }
        final ZAy zAy = new ZAy(viewGroup, z7);
        if (list != null && list.size() > 0) {
            for (int i9 = 0; i9 < list.size(); i9++) {
                list.get(i9).setOnHierarchyChangeListener(new ViewGroup.OnHierarchyChangeListener() { // from class: com.bytedance.sdk.openadsdk.utils.NK.1
                    @Override // android.view.ViewGroup.OnHierarchyChangeListener
                    public void onChildViewAdded(View view, View view2) {
                        zAy.ZAy = view2;
                    }

                    @Override // android.view.ViewGroup.OnHierarchyChangeListener
                    public void onChildViewRemoved(View view, View view2) {
                        zAy.ZAy = null;
                    }
                });
            }
        }
        viewGroup.getViewTreeObserver().addOnGlobalLayoutListener(zAy);
        if (z3) {
            viewGroup.getViewTreeObserver().addOnScrollChangedListener(new ViewTreeObserver.OnScrollChangedListener() { // from class: com.bytedance.sdk.openadsdk.utils.NK.2
                @Override // android.view.ViewTreeObserver.OnScrollChangedListener
                public void onScrollChanged() {
                    try {
                        ed edVar2 = (ed) viewGroup.getTag(520093765);
                        ViewGroup viewGroup2 = viewGroup;
                        NK.ed(viewGroup2, edVar2, (Integer) viewGroup2.getTag(520093766), z7);
                    } catch (Exception e2) {
                        ApmHelper.reportCustomError("onScrollChanged exception " + viewGroup.getTag(520093765), "ViewUtils", e2);
                    }
                }
            });
        }
        viewGroup.getViewTreeObserver().addOnWindowFocusChangeListener(new ViewTreeObserver.OnWindowFocusChangeListener() { // from class: com.bytedance.sdk.openadsdk.utils.NK.3
            @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
            public void onWindowFocusChanged(boolean z10) {
                try {
                    ed edVar2 = (ed) viewGroup.getTag(520093765);
                    if (edVar2 != null) {
                        edVar2.ZAy(z10);
                        ViewGroup viewGroup2 = viewGroup;
                        NK.ed(viewGroup2, edVar2, (Integer) viewGroup2.getTag(520093766), z7);
                    }
                } catch (Exception e2) {
                    ApmHelper.reportCustomError("onWindowFocusChanged exception " + viewGroup.getTag(520093765), "ViewUtils", e2);
                }
            }
        });
        viewGroup.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.bytedance.sdk.openadsdk.utils.NK.4
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view) {
                ed edVar2 = (ed) viewGroup.getTag(520093765);
                if (edVar2 != null) {
                    edVar2.ZAy();
                }
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view) {
                ed edVar2 = (ed) viewGroup.getTag(520093765);
                if (edVar2 != null) {
                    edVar2.ed();
                }
            }
        });
        viewGroup.setTag(520093764, Boolean.TRUE);
    }

    private static boolean ZAy(View view, int i7, boolean z3) {
        return com.bytedance.sdk.openadsdk.core.uBq.ZAy(view, 20, i7, z3);
    }
}
