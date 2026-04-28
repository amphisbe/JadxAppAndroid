package com.bytedance.sdk.openadsdk.core.cMH.ed.JXf;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.adsdk.ugeno.ed.JXf;
import com.bytedance.adsdk.ugeno.pc;
import com.bytedance.adsdk.ugeno.yoga.ed.JXf;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public class ZAy extends FrameLayout {
    private final C0124ZAy JXf;
    private final RecyclerView ZAy;
    private final List<JXf> ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private pc f18520pc;

    public static class ed extends RecyclerView.ViewHolder {
        private final ViewGroup ZAy;

        public ed(View view) {
            super(view);
            this.ZAy = (ViewGroup) view;
        }

        public void ZAy(JXf jXf) {
            View viewPar = jXf.par();
            ViewParent parent = viewPar.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(viewPar);
            }
            this.ZAy.removeAllViews();
            this.ZAy.addView(viewPar, new JXf.ZAy(jXf.Dvk(), jXf.OB()));
        }
    }

    public ZAy(Context context) {
        super(context);
        this.ed = new CopyOnWriteArrayList();
        C0124ZAy c0124ZAy = new C0124ZAy();
        this.JXf = c0124ZAy;
        RecyclerView recyclerView = new RecyclerView(context);
        this.ZAy = recyclerView;
        addView(recyclerView);
        recyclerView.setAdapter(c0124ZAy);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        pc pcVar = this.f18520pc;
        if (pcVar != null) {
            pcVar.qQ();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        pc pcVar = this.f18520pc;
        if (pcVar != null) {
            pcVar.CjQ();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z3, int i7, int i9, int i10, int i11) {
        pc pcVar = this.f18520pc;
        if (pcVar != null) {
            pcVar.HFI();
        }
        super.onLayout(z3, i7, i9, i10, i11);
        pc pcVar2 = this.f18520pc;
        if (pcVar2 != null) {
            pcVar2.ZAy(i7, i9, i10, i11);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i7, int i9) {
        pc pcVar = this.f18520pc;
        if (pcVar != null) {
            int[] iArrZAy = pcVar.ZAy(i7, i9);
            super.onMeasure(iArrZAy[0], iArrZAy[1]);
        } else {
            super.onMeasure(i7, i9);
        }
        pc pcVar2 = this.f18520pc;
        if (pcVar2 != null) {
            pcVar2.ys();
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i7, int i9, int i10, int i11) {
        super.onSizeChanged(i7, i9, i10, i11);
        pc pcVar = this.f18520pc;
        if (pcVar != null) {
            pcVar.ed(i7, i9, i10, i11);
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z3) {
        super.onWindowFocusChanged(z3);
    }

    public void setOrientation(int i7) {
        if (i7 == 1) {
            this.ZAy.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        } else {
            this.ZAy.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        }
    }

    public void ZAy(com.bytedance.adsdk.ugeno.ed.JXf<View> jXf) {
        if (jXf == null) {
            return;
        }
        this.ed.add(jXf);
        C0124ZAy c0124ZAy = this.JXf;
        if (c0124ZAy != null) {
            c0124ZAy.notifyDataSetChanged();
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.cMH.ed.JXf.ZAy$ZAy, reason: collision with other inner class name */
    public class C0124ZAy extends RecyclerView.Adapter<ed> {
        private C0124ZAy() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* JADX INFO: renamed from: ZAy, reason: merged with bridge method [inline-methods] */
        public ed onCreateViewHolder(ViewGroup viewGroup, int i7) {
            com.bytedance.adsdk.ugeno.yoga.ed.JXf jXf = new com.bytedance.adsdk.ugeno.yoga.ed.JXf(viewGroup.getContext());
            com.bytedance.adsdk.ugeno.ed.JXf jXf2 = (com.bytedance.adsdk.ugeno.ed.JXf) ZAy.this.ed.get(i7);
            jXf.setLayoutParams(new ViewGroup.LayoutParams(jXf2.Dvk(), jXf2.OB()));
            return new ed(jXf);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return ZAy.this.ed.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemViewType(int i7) {
            return i7;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* JADX INFO: renamed from: ZAy, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(ed edVar, int i7) {
            edVar.ZAy((com.bytedance.adsdk.ugeno.ed.JXf) ZAy.this.ed.get(i7));
        }
    }

    public void ZAy(pc pcVar) {
        this.f18520pc = pcVar;
    }

    public void ZAy(com.bytedance.sdk.openadsdk.core.cMH.ed.JXf.ed edVar) {
        ViewGroup.LayoutParams layoutParams = this.ZAy.getLayoutParams();
        layoutParams.width = edVar.Dvk();
        layoutParams.height = edVar.OB();
        this.ZAy.setLayoutParams(layoutParams);
    }
}
