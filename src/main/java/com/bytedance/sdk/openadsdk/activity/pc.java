package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.activity.ed;
import com.bytedance.sdk.openadsdk.component.reward.ZAy.QgL;
import com.bytedance.sdk.openadsdk.component.reward.top.TopLayoutDislike2;
import com.bytedance.sdk.openadsdk.core.VN;
import com.bytedance.sdk.openadsdk.core.bzE;
import com.bytedance.sdk.openadsdk.core.lw;
import com.bytedance.sdk.openadsdk.core.model.Vgq;
import com.bytedance.sdk.openadsdk.core.model.Ztl;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.core.model.ycf;
import com.bytedance.sdk.openadsdk.core.model.zJF;
import com.bytedance.sdk.openadsdk.core.nZD;
import com.bytedance.sdk.openadsdk.core.uLe;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.utils.DZJ;
import com.bytedance.sdk.openadsdk.utils.Dvk;
import com.kuaishou.weapon.p0.t;
import com.ss.ttvideoengine.strategrycenter.IPortraitService;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class pc extends com.bytedance.sdk.openadsdk.activity.JXf implements Handler.Callback {
    private HFI Al;
    private JSONObject Bc;
    private final TopLayoutDislike2 CjQ;
    private FrameLayout DZJ;
    private Message Dh;
    private int Dvk;
    private final boolean GEA;
    private final ZAy HFI;
    private final Handler JEb;
    private final HashSet<Integer> NJ;
    private boolean NK;
    private JSONObject OB;
    private final AtomicBoolean QgL;
    private ed.ys RMZ;
    private boolean RW;
    private ycf.ZAy SEt;
    private final HashSet<String> TH;
    private int VN;
    private boolean Vgq;
    private long XC;
    private final ArrayList<Message> YF;
    private long Zei;
    private int Ztl;
    private long Zv;
    private JSONObject bE;
    private boolean bkN;
    private boolean blP;
    private final boolean bzE;
    private final FrameLayout cMH;
    private boolean gon;
    private int gp;
    private int hjQ;
    private boolean iXK;
    private CjQ lU;
    private boolean lw;
    private com.bytedance.sdk.openadsdk.activity.ys ms;
    private int nZD;
    private boolean pOH;
    private final boolean par;
    private final LinearLayoutManager qQ;
    private View qld;
    private boolean uBq;
    private boolean uH;
    private final PAGLogoView uLe;
    private boolean uk;
    private boolean yZ;
    private boolean ycf;
    private final RecyclerView ys;
    private int zJF;

    public static abstract class HFI implements Runnable {
        private long JXf;
        private final Handler ZAy = new Handler(Looper.getMainLooper());
        private final long ed;

        /* JADX INFO: renamed from: pc, reason: collision with root package name */
        private long f18367pc;

        public HFI(long j) {
            this.ed = j;
        }

        public void JXf() {
            long j = this.ed - this.f18367pc;
            if (j < 0) {
                return;
            }
            this.ZAy.removeCallbacks(this);
            this.ZAy.postDelayed(this, j);
            this.JXf = SystemClock.elapsedRealtime();
        }

        public abstract void ZAy();

        public void ed() {
            this.ZAy.removeCallbacks(this);
            this.f18367pc = (SystemClock.elapsedRealtime() - this.JXf) + this.f18367pc;
        }

        public void pc() {
            this.ZAy.removeCallbacks(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            ZAy();
        }

        public void ys() {
            this.ZAy.postDelayed(this, this.ed);
            this.JXf = SystemClock.elapsedRealtime();
        }
    }

    public static class JXf extends ys {
        private final TextView ZAy;

        public JXf(View view) {
            super(view);
            com.bytedance.sdk.openadsdk.core.ys.CjQ cjQ = new com.bytedance.sdk.openadsdk.core.ys.CjQ(view.getContext());
            this.ZAy = cjQ;
            cjQ.setTextColor(Color.parseColor("#99FFFFFF"));
            cjQ.setTextSize(14.0f);
            cjQ.setGravity(17);
            cjQ.setPadding(0, 24, 0, 24);
            ((FrameLayout) view).addView(cjQ, new FrameLayout.LayoutParams(-1, -2));
        }

        @Override // com.bytedance.sdk.openadsdk.activity.pc.ys
        public void ZAy(pc pcVar, C0104pc c0104pc, int i7) {
            this.ZAy.setText(c0104pc.JXf);
        }
    }

    public static class ed extends ys {
        private CjQ JXf;
        private final ZAy ZAy;
        private final com.bytedance.sdk.openadsdk.component.reward.view.ed ed;

        public ed(ZAy zAy, View view) {
            super(view);
            this.ZAy = zAy;
            this.ed = (com.bytedance.sdk.openadsdk.component.reward.view.ed) view;
        }

        public void ed() {
            CjQ cjQ = this.JXf;
            if (cjQ == null) {
                return;
            }
            cjQ.VN();
            this.JXf = null;
            this.ed.ZAy();
        }

        public CjQ ZAy() {
            return this.JXf;
        }

        @Override // com.bytedance.sdk.openadsdk.activity.pc.ys
        public void ZAy(pc pcVar, C0104pc c0104pc, int i7) {
            int bindingAdapterPosition = getBindingAdapterPosition();
            if (this.JXf == null) {
                hjQ hjq = c0104pc.ed;
                com.bytedance.sdk.openadsdk.activity.ed edVar = pcVar.f18345pc;
                this.JXf = hjq.Cxj() ? new qQ(edVar, hjq, bindingAdapterPosition, i7, false) : new com.bytedance.sdk.openadsdk.activity.HFI(edVar, hjq, bindingAdapterPosition, i7, false);
                ed.ys ysVar = new ed.ys(1, null);
                ysVar.f18363pc = pcVar.uH;
                this.JXf.ed(edVar.ys(), ysVar);
                this.ZAy.ZAy(this.JXf);
                com.bytedance.sdk.openadsdk.component.reward.view.JEb jEbZAy = this.JXf.ZAy();
                if (jEbZAy == null) {
                    return;
                }
                ViewParent parent = jEbZAy.getParent();
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(jEbZAy);
                }
                if (!pcVar.bzE) {
                    float fHg = hjq.Hg();
                    if (fHg > 0.0f) {
                        this.ed.setWidthAndHeightRatio(fHg);
                    } else {
                        this.ed.setWidthOrHeightInParentRatio(0.8f);
                    }
                }
                this.ed.ZAy(jEbZAy, new FrameLayout.LayoutParams(-1, -1));
                this.ed.setScene(this.JXf);
            }
        }
    }

    public static abstract class ys extends RecyclerView.ViewHolder {
        public ys(View view) {
            super(view);
        }

        public abstract void ZAy(pc pcVar, C0104pc c0104pc, int i7);
    }

    public pc(Activity activity, final hjQ hjq, final com.bytedance.sdk.openadsdk.activity.ed edVar) {
        ycf ycfVarQgL;
        super(activity, hjq, edVar);
        this.JEb = new Handler(Looper.getMainLooper(), this);
        boolean z3 = false;
        this.QgL = new AtomicBoolean(false);
        this.TH = new HashSet<>();
        this.NJ = new HashSet<>();
        this.YF = new ArrayList<>();
        this.VN = 5;
        this.nZD = 3;
        this.Ztl = -1;
        int i7 = 1;
        this.RMZ = new ed.ys(1, null);
        boolean z7 = hjq.iXK() == 44;
        this.bzE = z7;
        boolean zCxj = hjq.Cxj();
        this.par = zCxj;
        this.GEA = QgL.ZAy(activity, hjq) == 1;
        com.bytedance.sdk.openadsdk.core.ys.JXf jXf = new com.bytedance.sdk.openadsdk.core.ys.JXf(activity) { // from class: com.bytedance.sdk.openadsdk.activity.pc.1
            @Override // android.view.ViewGroup, android.view.View
            public boolean dispatchTouchEvent(MotionEvent motionEvent) {
                pc.this.bE = null;
                return super.dispatchTouchEvent(motionEvent);
            }
        };
        this.cMH = jXf;
        if (Build.VERSION.SDK_INT >= 35) {
            jXf.setFitsSystemWindows(true);
        }
        activity.setContentView(jXf);
        com.bytedance.sdk.openadsdk.core.model.ZAy zAyJXf = hjq.JXf();
        if (zAyJXf != null && (ycfVarQgL = zAyJXf.QgL()) != null) {
            this.uBq = ycfVarQgL.GEA();
            this.SEt = ycfVarQgL.HFI();
            this.gp = Math.max(0, ycfVarQgL.JEb());
            this.Vgq = ycfVarQgL.bzE();
            this.ycf = ycfVarQgL.par();
            this.hjQ = ycfVarQgL.CjQ();
            this.OB = ycfVarQgL.QgL();
            this.lw = ycfVarQgL.cMH();
            this.blP = ycfVarQgL.ZAy();
            this.pOH = this.hjQ > 0;
            this.VN = ycfVarQgL.pc();
            this.nZD = ycfVarQgL.ys();
            this.bE = ycfVarQgL.ed();
            this.Bc = ycfVarQgL.JXf();
            if (!this.ycf) {
                this.uBq = false;
            }
        }
        if (zCxj) {
            this.zJF = (int) ((1.0f - (Math.max(0, Math.min(100, hjq.Ka() < 0 ? uLe.pc().zJF(String.valueOf(hjq.mwh())).HFI : r3)) / 100.0f)) * this.gp);
        }
        RecyclerView recyclerView = new RecyclerView(activity);
        this.ys = recyclerView;
        ycf.ZAy zAy = this.SEt;
        if (zAy != null) {
            int iJXf = zAy.JXf();
            int iPc = this.SEt.pc();
            if (iJXf > 0 || iPc > 0) {
                recyclerView.setPadding(DZJ.ed(activity, iJXf), 0, DZJ.ed(activity, iPc), 0);
            }
            int iEd = this.SEt.ed();
            int iZAy = this.SEt.ZAy();
            int iYs = this.SEt.ys();
            if (iEd > 0 || iYs > 0 || iZAy > 0) {
                final int iEd2 = DZJ.ed(activity, iEd);
                final int iEd3 = DZJ.ed(activity, iZAy);
                final int iEd4 = DZJ.ed(activity, iYs);
                recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.bytedance.sdk.openadsdk.activity.pc.12
                    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView2, RecyclerView.State state) {
                        int childAdapterPosition = recyclerView2.getChildAdapterPosition(view);
                        int itemCount = recyclerView2.getAdapter().getItemCount();
                        if (childAdapterPosition == 0) {
                            rect.top = iEd2;
                        } else {
                            rect.top = iEd4 / 2;
                        }
                        if (childAdapterPosition == itemCount - 1) {
                            rect.bottom = iEd3;
                        } else {
                            rect.bottom = iEd4 / 2;
                        }
                    }
                });
            }
        }
        jXf.addView(recyclerView, new FrameLayout.LayoutParams(-1, -1));
        TopLayoutDislike2 topLayoutDislike2 = new TopLayoutDislike2(activity);
        this.CjQ = topLayoutDislike2;
        jXf.addView(topLayoutDislike2, new FrameLayout.LayoutParams(-1, -2));
        topLayoutDislike2.load(hjq);
        topLayoutDislike2.setShowDislike(true);
        topLayoutDislike2.setShowSound(true);
        boolean zNJ = uLe.pc().NJ(String.valueOf(hjq.mwh()));
        this.uH = zNJ;
        topLayoutDislike2.setSoundMute(zNJ);
        topLayoutDislike2.setListener(new com.bytedance.sdk.openadsdk.component.reward.top.ed() { // from class: com.bytedance.sdk.openadsdk.activity.pc.13
            @Override // com.bytedance.sdk.openadsdk.component.reward.top.ed
            public void JXf(View view) {
                edVar.pc();
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.ed
            public void ZAy(View view) {
                com.bytedance.sdk.openadsdk.core.par.pc pcVarZAy;
                hjQ hjq2 = hjq;
                com.bytedance.sdk.openadsdk.pc.JXf.ZAy("skip", hjq2, hjq2.pc(), (Map<String, Object>) null);
                com.bytedance.sdk.openadsdk.core.model.pc pcVarAM = hjq.AM();
                if (pcVarAM != null && (pcVarZAy = pcVarAM.ZAy()) != null) {
                    pcVarZAy.HFI(0L);
                    pcVarZAy.ys(0L);
                }
                pc.this.ycf();
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.ed
            public void ed(View view) {
                if (pc.this.lU != null) {
                    pc.this.lU.c_();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.ed
            public void pc(View view) {
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.ed
            public void ZAy(View view, String str) {
                if (pc.this.lU != null) {
                    pc.this.lU.ZAy(str);
                    pc.this.uH = !r1.uH;
                }
            }
        });
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(activity, i7, z3) { // from class: com.bytedance.sdk.openadsdk.activity.pc.14
            @Override // androidx.recyclerview.widget.LinearLayoutManager
            public void calculateExtraLayoutSpace(RecyclerView.State state, int[] iArr) {
                super.calculateExtraLayoutSpace(state, iArr);
                int height = pc.this.ys.getHeight();
                iArr[0] = height;
                iArr[1] = height;
            }
        };
        this.qQ = linearLayoutManager;
        recyclerView.setLayoutManager(linearLayoutManager);
        ZAy zAy2 = new ZAy(this, hjq.OEd());
        this.HFI = zAy2;
        recyclerView.setAdapter(zAy2);
        if (!this.pOH && !this.lw) {
            zAy2.ZAy(com.bytedance.sdk.component.utils.hjQ.ZAy(activity, "tt_list_end_tip"));
        }
        if (z7) {
            new PagerSnapHelper().attachToRecyclerView(recyclerView);
        } else if (this.ycf) {
            new com.bytedance.sdk.openadsdk.component.reward.view.ZAy().attachToRecyclerView(recyclerView);
        }
        recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.bytedance.sdk.openadsdk.activity.pc.15

            /* JADX INFO: renamed from: pc, reason: collision with root package name */
            private int f18365pc;
            private final Rect ed = new Rect();
            private int JXf = -1;

            /* JADX WARN: Removed duplicated region for block: B:22:0x006b  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            private void ZAy() {
                /*
                    r8 = this;
                    com.bytedance.sdk.openadsdk.activity.pc r0 = com.bytedance.sdk.openadsdk.activity.pc.this
                    boolean r0 = com.bytedance.sdk.openadsdk.activity.pc.ys(r0)
                    if (r0 != 0) goto L9
                    return
                L9:
                    com.bytedance.sdk.openadsdk.activity.pc r0 = com.bytedance.sdk.openadsdk.activity.pc.this
                    com.bytedance.sdk.openadsdk.activity.pc$ZAy r0 = com.bytedance.sdk.openadsdk.activity.pc.HFI(r0)
                    int r0 = r0.pc()
                    if (r0 != 0) goto L16
                    return
                L16:
                    com.bytedance.sdk.openadsdk.activity.pc r1 = com.bytedance.sdk.openadsdk.activity.pc.this
                    androidx.recyclerview.widget.LinearLayoutManager r1 = com.bytedance.sdk.openadsdk.activity.pc.qQ(r1)
                    int r1 = r1.findFirstVisibleItemPosition()
                    com.bytedance.sdk.openadsdk.activity.pc r2 = com.bytedance.sdk.openadsdk.activity.pc.this
                    androidx.recyclerview.widget.LinearLayoutManager r2 = com.bytedance.sdk.openadsdk.activity.pc.qQ(r2)
                    int r2 = r2.findLastVisibleItemPosition()
                    int r3 = r2 % r0
                    int r4 = r8.JXf
                    if (r3 <= r4) goto L8b
                    r3 = r1
                L31:
                    if (r3 > r2) goto L8b
                    int r4 = r3 % r0
                    int r5 = r8.JXf
                    if (r4 <= r5) goto L88
                    if (r3 == r1) goto L3d
                    if (r3 != r2) goto L6b
                L3d:
                    com.bytedance.sdk.openadsdk.activity.pc r5 = com.bytedance.sdk.openadsdk.activity.pc.this
                    androidx.recyclerview.widget.LinearLayoutManager r5 = com.bytedance.sdk.openadsdk.activity.pc.qQ(r5)
                    android.view.View r5 = r5.findViewByPosition(r3)
                    if (r5 == 0) goto L6b
                    android.graphics.Rect r6 = r8.ed
                    r6.setEmpty()
                    android.graphics.Rect r6 = r8.ed
                    r5.getGlobalVisibleRect(r6)
                    int r5 = r5.getHeight()
                    if (r5 <= 0) goto L88
                    android.graphics.Rect r6 = r8.ed
                    int r6 = r6.height()
                    float r6 = (float) r6
                    r7 = 1065353216(0x3f800000, float:1.0)
                    float r6 = r6 * r7
                    float r5 = (float) r5
                    float r6 = r6 / r5
                    r5 = 1056964608(0x3f000000, float:0.5)
                    int r5 = (r6 > r5 ? 1 : (r6 == r5 ? 0 : -1))
                    if (r5 < 0) goto L88
                L6b:
                    com.bytedance.sdk.openadsdk.activity.pc r5 = com.bytedance.sdk.openadsdk.activity.pc.this
                    androidx.recyclerview.widget.RecyclerView r5 = com.bytedance.sdk.openadsdk.activity.pc.pc(r5)
                    androidx.recyclerview.widget.RecyclerView$ViewHolder r5 = r5.findViewHolderForAdapterPosition(r3)
                    boolean r6 = r5 instanceof com.bytedance.sdk.openadsdk.activity.pc.ed
                    if (r6 == 0) goto L82
                    com.bytedance.sdk.openadsdk.activity.pc$ed r5 = (com.bytedance.sdk.openadsdk.activity.pc.ed) r5
                    com.bytedance.sdk.openadsdk.activity.CjQ r5 = com.bytedance.sdk.openadsdk.activity.pc.ed.ZAy(r5)
                    r5.lU()
                L82:
                    int r5 = r8.JXf
                    if (r4 <= r5) goto L88
                    r8.JXf = r4
                L88:
                    int r3 = r3 + 1
                    goto L31
                L8b:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.activity.pc.AnonymousClass15.ZAy():void");
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(RecyclerView recyclerView2, int i9) {
                super.onScrollStateChanged(recyclerView2, i9);
                int iFindFirstCompletelyVisibleItemPosition = pc.this.qQ.findFirstCompletelyVisibleItemPosition();
                pc.this.qQ.findFirstVisibleItemPosition();
                int iFindLastVisibleItemPosition = pc.this.qQ.findLastVisibleItemPosition();
                if (iFindFirstCompletelyVisibleItemPosition < 0) {
                    return;
                }
                if (i9 == 0 && iFindFirstCompletelyVisibleItemPosition != pc.this.Ztl) {
                    boolean z10 = iFindFirstCompletelyVisibleItemPosition == pc.this.Dvk;
                    pc pcVar = pc.this;
                    pcVar.ZAy(iFindFirstCompletelyVisibleItemPosition, pcVar.uBq && z10);
                    if (pc.this.uBq && !z10 && pc.this.Vgq) {
                        pc.this.uBq = false;
                    }
                    if (pc.this.Al != null) {
                        pc.this.Al.pc();
                        pc.this.Al = null;
                    }
                }
                if (i9 == 0) {
                    pc.this.Dvk = -1;
                }
                if (!pc.this.pOH || pc.this.hjQ <= 0 || iFindLastVisibleItemPosition < pc.this.HFI.ZAy() - pc.this.hjQ) {
                    return;
                }
                pc.this.nZD();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView2, int i9, int i10) {
                super.onScrolled(recyclerView2, i9, i10);
                if (i10 == 0) {
                    return;
                }
                ZAy();
                int iFindLastVisibleItemPosition = pc.this.qQ.findLastVisibleItemPosition();
                if (i10 > 0 && pc.this.pOH && pc.this.hjQ > 0 && iFindLastVisibleItemPosition >= pc.this.HFI.ZAy() - pc.this.hjQ) {
                    pc.this.nZD();
                }
                if (this.f18365pc != iFindLastVisibleItemPosition) {
                    this.f18365pc = iFindLastVisibleItemPosition;
                    if (!pc.this.NJ.isEmpty() && pc.this.NJ.contains(Integer.valueOf(iFindLastVisibleItemPosition))) {
                        pc.this.NJ.remove(Integer.valueOf(iFindLastVisibleItemPosition));
                        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = recyclerView2.findViewHolderForAdapterPosition(iFindLastVisibleItemPosition);
                        if (viewHolderFindViewHolderForAdapterPosition instanceof ed) {
                            ed edVar2 = (ed) viewHolderFindViewHolderForAdapterPosition;
                            edVar2.JXf.ys(true);
                            edVar2.JXf.gp();
                            return;
                        }
                        return;
                    }
                    if (pc.this.RW) {
                        pc.this.RW = false;
                        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition2 = recyclerView2.findViewHolderForAdapterPosition(iFindLastVisibleItemPosition);
                        if (viewHolderFindViewHolderForAdapterPosition2 instanceof ed) {
                            ed edVar3 = (ed) viewHolderFindViewHolderForAdapterPosition2;
                            if (edVar3.JXf instanceof com.bytedance.sdk.openadsdk.activity.ZAy) {
                                edVar3.JXf.ys(true);
                                ((com.bytedance.sdk.openadsdk.activity.ZAy) edVar3.JXf).RMZ();
                            }
                        }
                    }
                }
            }
        });
        RMZ();
        final int iVN = VN();
        recyclerView.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.pc.16
            @Override // java.lang.Runnable
            public void run() {
                pc.this.ZAy(iVN, true);
            }
        });
        PAGLogoView pAGLogoViewCreatePAGLogoViewByMaterial = PAGLogoView.createPAGLogoViewByMaterial(activity, hjq);
        this.uLe = pAGLogoViewCreatePAGLogoViewByMaterial;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 83;
        layoutParams.leftMargin = DZJ.ed(activity, 16.0f);
        jXf.addView(pAGLogoViewCreatePAGLogoViewByMaterial, layoutParams);
        pAGLogoViewCreatePAGLogoViewByMaterial.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.pc.17
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Context context = view.getContext();
                hjQ hjq2 = hjq;
                TTWebsiteActivity.ZAy(context, hjq2, hjq2.pc());
            }
        });
    }

    private void RMZ() {
        ycf ycfVarQgL;
        com.bytedance.sdk.openadsdk.core.model.ZAy zAyJXf = this.ed.JXf();
        if (zAyJXf == null || (ycfVarQgL = zAyJXf.QgL()) == null || TextUtils.isEmpty(ycfVarQgL.qQ())) {
            return;
        }
        this.ms = new com.bytedance.sdk.openadsdk.activity.ys(this.f18345pc, this.ed, -1, 1, false, false, true);
    }

    private void Vgq() {
        CjQ cjQ;
        if (!this.par || this.f18345pc.TH() || (cjQ = this.lU) == null) {
            return;
        }
        cjQ.Zv();
    }

    private void Ztl() {
        if (this.bE == null) {
            return;
        }
        new com.bytedance.sdk.openadsdk.core.cMH.JEb.ZAy(this.ZAy).ZAy(this.bE, com.bytedance.sdk.openadsdk.core.CjQ.ZAy.ed.ed(), this.Bc, new com.bytedance.sdk.openadsdk.core.cMH.qQ.pc() { // from class: com.bytedance.sdk.openadsdk.activity.pc.9
            @Override // com.bytedance.sdk.openadsdk.core.cMH.qQ.pc
            public void ZAy(int i7, String str) {
                pc.this.bkN = true;
            }

            @Override // com.bytedance.sdk.openadsdk.core.cMH.qQ.pc
            public void ZAy(com.bytedance.adsdk.ugeno.ed.JXf<View> jXf) {
                View viewPar = jXf.par();
                ViewGroup viewGroup = (ViewGroup) viewPar.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(viewPar);
                }
                pc.this.qld = viewPar;
                if (pc.this.DZJ != null) {
                    pc.this.DZJ.addView(viewPar, new FrameLayout.LayoutParams(-1, -1));
                }
            }
        });
    }

    private boolean gp() {
        FrameLayout frameLayout = this.DZJ;
        return (frameLayout == null || frameLayout.getParent() == null) ? false : true;
    }

    private void lU() {
        if (this.DZJ != null || this.bE == null || this.bkN) {
            return;
        }
        this.NK = true;
        this.DZJ = new com.bytedance.sdk.openadsdk.core.ys.JXf(this.ZAy) { // from class: com.bytedance.sdk.openadsdk.activity.pc.10
            @Override // android.view.ViewGroup, android.view.View
            public boolean dispatchTouchEvent(MotionEvent motionEvent) {
                pc.this.JEb.removeMessages(4);
                pc.this.JEb.sendEmptyMessage(4);
                return super.dispatchTouchEvent(motionEvent);
            }
        };
        View view = this.qld;
        if (view != null && view.getParent() == null) {
            this.DZJ.addView(this.qld, new FrameLayout.LayoutParams(-1, -1));
        }
        this.cMH.addView(this.DZJ, new FrameLayout.LayoutParams(-1, -1));
        this.JEb.sendEmptyMessageDelayed(4, ((long) this.nZD) * 1000);
        CjQ cjQ = this.lU;
        if (cjQ instanceof com.bytedance.sdk.openadsdk.activity.ZAy) {
            ((com.bytedance.sdk.openadsdk.activity.ZAy) cjQ).ms();
        }
        uBq();
    }

    private void ms() {
        if (this.Zei != 0) {
            CjQ cjQ = this.lU;
            if (cjQ != null && Ztl.ed(cjQ.JEb)) {
                int iCurrentTimeMillis = this.gp - ((int) ((System.currentTimeMillis() - this.Zei) / 1000));
                this.gp = iCurrentTimeMillis;
                if (iCurrentTimeMillis < 0) {
                    this.gp = 0;
                }
            }
            this.Zei = 0L;
        }
        if (this.gp >= 0) {
            this.JEb.removeMessages(1);
            this.JEb.sendEmptyMessage(1);
        }
        HFI hfi = this.Al;
        if (hfi != null) {
            hfi.JXf();
        }
    }

    private void uBq() {
        if (this.gon) {
            this.Zei = System.currentTimeMillis();
        }
        this.JEb.removeMessages(1);
        HFI hfi = this.Al;
        if (hfi != null) {
            hfi.ed();
        }
    }

    private void uH() {
        if (this.NK || this.bE == null) {
            return;
        }
        this.JEb.removeMessages(3);
        this.JEb.sendEmptyMessageDelayed(3, ((long) this.VN) * 1000);
    }

    private void zJF() {
        FrameLayout frameLayout = this.DZJ;
        if (frameLayout == null) {
            return;
        }
        ViewParent parent = frameLayout.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.DZJ);
        }
        this.DZJ = null;
        CjQ cjQ = this.lU;
        if (cjQ instanceof com.bytedance.sdk.openadsdk.activity.ZAy) {
            ((com.bytedance.sdk.openadsdk.activity.ZAy) cjQ).uBq();
        }
        ms();
        Message message = this.Dh;
        if (message != null) {
            handleMessage(message);
            this.Dh = null;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.JXf
    public com.bytedance.sdk.openadsdk.component.reward.top.JXf TH() {
        return null;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (this.uk) {
            this.YF.add(this.JEb.obtainMessage(message.what, message.arg1, message.arg2, message.obj));
            return false;
        }
        int i7 = message.what;
        if (i7 == 1) {
            int i9 = this.gp;
            if (i9 > 0) {
                if (i9 <= this.zJF) {
                    Vgq();
                }
                TopLayoutDislike2 topLayoutDislike2 = this.CjQ;
                StringBuilder sb2 = new StringBuilder();
                int i10 = this.gp;
                this.gp = i10 - 1;
                sb2.append(i10);
                sb2.append(t.f21490g);
                topLayoutDislike2.setSkipText(sb2.toString());
                if (this.gp >= 0) {
                    this.JEb.removeMessages(message.what);
                    this.JEb.sendEmptyMessageDelayed(message.what, 1000L);
                }
            } else {
                Vgq();
                if (ys()) {
                    this.CjQ.showSkipButton();
                } else {
                    this.CjQ.showCloseButton();
                }
            }
        } else if (i7 == 3) {
            lU();
        } else if (i7 == 4) {
            zJF();
        }
        return false;
    }

    private int VN() {
        if (!this.lw || this.HFI.JXf() || this.QgL.get() || this.pOH) {
            return 0;
        }
        int iZAy = ZAy(this.Ztl, this.HFI.pc(), 1073741823);
        this.HFI.ZAy(this.Ztl, iZAy);
        if (this.Ztl < 0) {
            this.ys.scrollToPosition(iZAy);
        } else {
            this.Ztl = iZAy;
        }
        return iZAy;
    }

    private void hjQ() {
        Dvk.ZAy(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.pc.5
            @Override // java.lang.Runnable
            public void run() {
                pc.this.QgL.set(false);
                if (!pc.this.lw) {
                    pc.this.HFI.ZAy(com.bytedance.sdk.component.utils.hjQ.ZAy(uLe.ZAy(), "tt_list_end_tip"));
                } else {
                    pc.this.HFI.ZAy("");
                    pc.this.lw();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lw() {
        if (this.pOH) {
            return;
        }
        if (this.lw) {
            VN();
        } else {
            Dvk.ZAy(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.pc.2
                @Override // java.lang.Runnable
                public void run() {
                    pc.this.HFI.ZAy(com.bytedance.sdk.component.utils.hjQ.ZAy(uLe.ZAy(), "tt_list_end_tip"));
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void nZD() {
        if (this.QgL.compareAndSet(false, true)) {
            AdSlot adSlotQzz = this.ed.qzz();
            Vgq vgq = new Vgq();
            vgq.HFI = true;
            if (this.ed.Tw() != null || this.ed.DE() != null) {
                vgq.JEb = 2;
            }
            vgq.qQ = this.OB;
            this.HFI.ZAy(com.bytedance.sdk.component.utils.hjQ.ZAy(this.ZAy, "tt_loading_more"));
            if (com.bytedance.sdk.openadsdk.utils.ed.ZAy()) {
                uLe.JXf().ZAy(adSlotQzz, vgq, this.ed.uyq(), (VN) new nZD() { // from class: com.bytedance.sdk.openadsdk.activity.pc.18
                    @Override // com.bytedance.sdk.openadsdk.core.nZD, com.bytedance.sdk.openadsdk.core.lw.ZAy
                    public void ZAy(int i7, String str) {
                        pc.this.ZAy(i7, str);
                    }

                    @Override // com.bytedance.sdk.openadsdk.core.nZD, com.bytedance.sdk.openadsdk.core.lw.ZAy
                    public void ZAy(com.bytedance.sdk.openadsdk.core.model.ZAy zAy, com.bytedance.sdk.openadsdk.core.model.JXf jXf) {
                        pc.this.ZAy(zAy, jXf);
                    }
                });
            } else {
                uLe.JXf().ZAy(adSlotQzz, vgq, this.ed.uyq(), new lw.ZAy() { // from class: com.bytedance.sdk.openadsdk.activity.pc.19
                    @Override // com.bytedance.sdk.openadsdk.core.lw.ZAy
                    public void ZAy(int i7, String str) {
                        pc.this.ZAy(i7, str);
                    }

                    @Override // com.bytedance.sdk.openadsdk.core.lw.ZAy
                    public void ZAy(com.bytedance.sdk.openadsdk.core.model.ZAy zAy, com.bytedance.sdk.openadsdk.core.model.JXf jXf) {
                        pc.this.ZAy(zAy, jXf);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ycf() {
        com.bytedance.sdk.openadsdk.activity.ys ysVar = this.ms;
        if (ysVar == null || !ysVar.RMZ()) {
            this.f18345pc.pc();
            return;
        }
        ed(this.ms);
        this.cMH.removeView(this.ys);
        this.CjQ.setVisibility(8);
        this.uLe.setVisibility(8);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.JXf
    public boolean HFI() {
        return this.uH;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.JXf
    public int JEb() {
        return this.gp;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.JXf
    public List<hjQ> NJ() {
        return this.HFI.ys();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.JXf
    public CjQ QgL() {
        return this.lU;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.JXf
    public void YF() {
        super.YF();
        this.gon = true;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.JXf
    /* JADX INFO: renamed from: blP, reason: merged with bridge method [inline-methods] */
    public com.bytedance.sdk.openadsdk.activity.ZAy bzE() {
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = this.ys.findViewHolderForAdapterPosition(this.Ztl + 1);
        if (!(viewHolderFindViewHolderForAdapterPosition instanceof ed)) {
            return null;
        }
        CjQ cjQZAy = ((ed) viewHolderFindViewHolderForAdapterPosition).ZAy();
        if (cjQZAy instanceof com.bytedance.sdk.openadsdk.activity.ZAy) {
            return (com.bytedance.sdk.openadsdk.activity.ZAy) cjQZAy;
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.JXf
    public int par() {
        return this.TH.size();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.JXf
    public void uLe() {
        if (this.yZ) {
            return;
        }
        this.yZ = true;
        final long jElapsedRealtime = SystemClock.elapsedRealtime() - this.Zv;
        long jCurrentTimeMillis = System.currentTimeMillis();
        hjQ hjq = this.ed;
        com.bytedance.sdk.openadsdk.pc.JXf.ZAy(jCurrentTimeMillis, hjq, hjq.pc(), "first_ad_loaded", new com.bytedance.sdk.openadsdk.GEA.JXf.ZAy() { // from class: com.bytedance.sdk.openadsdk.activity.pc.11
            @Override // com.bytedance.sdk.openadsdk.GEA.JXf.ZAy
            public JSONObject ZAy() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("duration", jElapsedRealtime);
                } catch (Throwable unused) {
                }
                return jSONObject;
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.activity.JXf
    public boolean ys() {
        return this.ms != null;
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.activity.pc$pc, reason: collision with other inner class name */
    public static class C0104pc {
        public String JXf;
        public int ZAy = 0;
        public hjQ ed;

        public C0104pc(hjQ hjq) {
            this.ed = hjq;
        }

        public C0104pc(String str) {
            this.JXf = str;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void JXf(CjQ cjQ) {
        CjQ cjQ2 = this.lU;
        if (cjQ != cjQ2) {
            return;
        }
        if (this.uBq) {
            if (this.Ztl < this.HFI.ZAy() - 1) {
                int i7 = this.Ztl + 1;
                this.Dvk = i7;
                if (this.bzE) {
                    this.ys.smoothScrollToPosition(i7);
                } else {
                    ZAy(i7);
                }
            } else {
                this.Dvk = 0;
                this.ys.scrollToPosition(0);
                this.ys.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.pc.8
                    @Override // java.lang.Runnable
                    public void run() {
                        pc pcVar = pc.this;
                        pcVar.ZAy(pcVar.Dvk, true);
                    }
                });
            }
        } else if (this.iXK) {
            cjQ2.JXf();
        } else {
            cjQ2.Dvk();
        }
        this.Al = null;
        this.iXK = false;
    }

    private void ed(CjQ cjQ) {
        for (CjQ cjQ2 : this.HFI.ed()) {
            if (cjQ2 != cjQ) {
                cjQ2.ZAy(this.lU, cjQ, this.RMZ);
            }
        }
        com.bytedance.sdk.openadsdk.activity.ys ysVar = this.ms;
        if (ysVar != null && ysVar != cjQ) {
            ysVar.ZAy(this.lU, cjQ, this.RMZ);
        }
        CjQ cjQ3 = this.lU;
        this.lU = cjQ;
        if (cjQ3 != null) {
            cjQ3.TH = false;
            cjQ3.TH();
            cjQ3.pc();
        }
        cjQ.TH = true;
        cjQ.ed(this.f18345pc.ys(), new ed.ys(1, null));
        com.bytedance.sdk.openadsdk.component.reward.view.JEb jEbZAy = cjQ.ZAy();
        if (jEbZAy.getVisibility() != 0) {
            jEbZAy.setVisibility(0);
        }
        if (jEbZAy.getParent() == null) {
            this.cMH.addView(jEbZAy, new FrameLayout.LayoutParams(-1, -1));
        }
        this.f18345pc.ed(cjQ);
        if (cjQ.d_() != this.uH) {
            cjQ.ZAy("card_sync");
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.JXf
    public void pc() {
        super.pc();
        CjQ cjQ = this.lU;
        if (cjQ != null) {
            cjQ.bE();
        }
        com.bytedance.sdk.openadsdk.activity.ys ysVar = this.ms;
        if (ysVar != null) {
            ysVar.VN();
        }
        Iterator<CjQ> it = this.HFI.ed().iterator();
        while (it.hasNext()) {
            it.next().VN();
        }
        this.JEb.removeCallbacksAndMessages(null);
        HFI hfi = this.Al;
        if (hfi != null) {
            hfi.pc();
            this.Al = null;
        }
        CjQ cjQ2 = this.lU;
        if (cjQ2 == null || cjQ2.hjQ() || this.ed.PU()) {
            return;
        }
        bzE.ed().post(new ed.JXf(this.ed));
    }

    public static class ZAy extends RecyclerView.Adapter<ys> {
        private final pc JXf;
        private final ArrayList<C0104pc> ZAy = new ArrayList<>();
        private final ArrayList<CjQ> ed = new ArrayList<>();

        /* JADX INFO: renamed from: pc, reason: collision with root package name */
        private boolean f18368pc;
        private boolean ys;

        public ZAy(pc pcVar, List<hjQ> list) {
            this.JXf = pcVar;
            for (int i7 = 0; i7 < list.size(); i7++) {
                hjQ hjq = list.get(i7);
                this.ZAy.add(new C0104pc(hjq));
                if (i7 != 0) {
                    hjq.tVt();
                }
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* JADX INFO: renamed from: JXf, reason: merged with bridge method [inline-methods] */
        public void onViewRecycled(ys ysVar) {
            super.onViewRecycled(ysVar);
            if (ysVar instanceof ed) {
                ed edVar = (ed) ysVar;
                CjQ cjQ = edVar.JXf;
                if (cjQ != null) {
                    this.ed.remove(cjQ);
                    edVar.ed();
                }
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* JADX INFO: renamed from: ZAy, reason: merged with bridge method [inline-methods] */
        public ys onCreateViewHolder(ViewGroup viewGroup, int i7) {
            if (i7 == -1) {
                com.bytedance.sdk.openadsdk.core.ys.JXf jXf = new com.bytedance.sdk.openadsdk.core.ys.JXf(viewGroup.getContext());
                jXf.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
                return new JXf(jXf);
            }
            com.bytedance.sdk.openadsdk.component.reward.view.ed edVar = new com.bytedance.sdk.openadsdk.component.reward.view.ed(viewGroup.getContext(), this.JXf.GEA, this.JXf.bzE, DZJ.ed(viewGroup.getContext(), 10.0f));
            edVar.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            return new ed(this, edVar);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* JADX INFO: renamed from: ed, reason: merged with bridge method [inline-methods] */
        public void onViewDetachedFromWindow(ys ysVar) {
            CjQ cjQ;
            super.onViewDetachedFromWindow(ysVar);
            if (!(ysVar instanceof ed) || (cjQ = ((ed) ysVar).JXf) == null) {
                return;
            }
            cjQ.Vgq().hjQ.Bc();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            if (this.ys) {
                return Integer.MAX_VALUE;
            }
            return this.ZAy.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemViewType(int i7) {
            return this.ZAy.get(i7 % this.ZAy.size()).ZAy == 0 ? 1 : -1;
        }

        public int pc() {
            return this.f18368pc ? this.ZAy.size() - 1 : this.ZAy.size();
        }

        public List<hjQ> ys() {
            ArrayList arrayList = new ArrayList();
            for (C0104pc c0104pc : this.ZAy) {
                if (c0104pc.ZAy == 0) {
                    arrayList.add(c0104pc.ed);
                }
            }
            return arrayList;
        }

        public ArrayList<CjQ> ed() {
            return this.ed;
        }

        public boolean JXf() {
            return this.ys;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* JADX INFO: renamed from: ZAy, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(ys ysVar, int i7) {
            if (i7 >= this.ZAy.size()) {
                i7 %= this.ZAy.size();
            }
            ysVar.ZAy(this.JXf, this.ZAy.get(i7), i7);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* JADX INFO: renamed from: ZAy, reason: merged with bridge method [inline-methods] */
        public void onViewAttachedToWindow(ys ysVar) {
            super.onViewAttachedToWindow(ysVar);
        }

        public int ZAy() {
            int itemCount = getItemCount();
            return this.f18368pc ? itemCount - 1 : itemCount;
        }

        public void ZAy(String str) {
            int size = this.ZAy.size();
            C0104pc c0104pc = size > 0 ? this.ZAy.get(size - 1) : null;
            boolean zIsEmpty = TextUtils.isEmpty(str);
            if (c0104pc == null || c0104pc.ZAy != 1) {
                if (zIsEmpty) {
                    return;
                }
                this.ZAy.add(new C0104pc(str));
                notifyItemInserted(size);
                this.f18368pc = true;
                return;
            }
            if (!zIsEmpty) {
                c0104pc.JXf = str;
                notifyItemChanged(size - 1);
            } else {
                this.ZAy.remove(c0104pc);
                notifyItemRemoved(size - 1);
                this.f18368pc = false;
            }
        }

        public void ZAy(CjQ cjQ) {
            this.ed.add(cjQ);
        }

        public void ZAy(List<hjQ> list) {
            int size = this.ZAy.size();
            if (this.f18368pc) {
                size--;
            }
            for (int i7 = 0; i7 < list.size(); i7++) {
                hjQ hjq = list.get(i7);
                this.ZAy.add(size + i7, new C0104pc(hjq));
                hjq.tVt();
            }
            notifyItemRangeInserted(size, list.size());
        }

        public void ZAy(int i7, int i9) {
            if (this.ys) {
                return;
            }
            this.ys = true;
            if (i7 < 0) {
                i7 = 0;
            }
            int size = this.ZAy.size();
            notifyItemRangeInserted(size, (Integer.MAX_VALUE - i9) - (size - i7));
            notifyItemRangeInserted(0, i9 - i7);
        }
    }

    private static int ZAy(int i7, int i9, int i10) {
        if (i7 < 0) {
            i7 = 0;
        }
        for (int i11 = 0; i11 < i9; i11++) {
            int i12 = i10 + i11;
            if (i12 % i9 != i7) {
                i12 = i10 - i11;
                if (i12 % i9 != i7) {
                }
            }
            return i12;
        }
        return i10;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.JXf
    public void ZAy(Bundle bundle) {
        super.ZAy(bundle);
        Ztl();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ZAy(int i7, String str) {
        this.pOH = false;
        hjQ();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ZAy(com.bytedance.sdk.openadsdk.core.model.ZAy zAy, com.bytedance.sdk.openadsdk.core.model.JXf jXf) {
        this.pOH = false;
        if (zAy.pc() != null && !zAy.pc().isEmpty()) {
            ZAy(zAy);
            return;
        }
        jXf.ZAy(-3);
        jXf.JXf(1);
        com.bytedance.sdk.openadsdk.core.model.JXf.ZAy(jXf);
        hjQ();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.JXf
    public void JXf() {
        super.JXf();
        this.uk = true;
        CjQ cjQ = this.lU;
        if (cjQ != null) {
            cjQ.TH();
        }
        uBq();
        this.iXK = this.Al != null;
        this.JEb.removeMessages(3);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.JXf
    public void ed() {
        super.ed();
        this.uk = false;
        this.gon = false;
        CjQ cjQ = this.lU;
        if (cjQ != null && !this.iXK) {
            cjQ.JXf();
        }
        if (this.Zv == 0) {
            this.Zv = SystemClock.elapsedRealtime();
        }
        ms();
        uH();
        Iterator<Message> it = this.YF.iterator();
        while (it.hasNext()) {
            handleMessage(it.next());
        }
        this.YF.clear();
    }

    private void ZAy(final com.bytedance.sdk.openadsdk.core.model.ZAy zAy) {
        ycf ycfVarQgL = zAy.QgL();
        if (ycfVarQgL != null) {
            this.OB = ycfVarQgL.QgL();
            this.pOH = ycfVarQgL.TH();
        }
        if (!this.bzE) {
            for (hjQ hjq : zAy.pc()) {
                if (hjq.JA() != null && hjQ.ys(hjq)) {
                    com.bytedance.sdk.openadsdk.core.QgL.ZAy.ed edVarZAy = hjQ.ZAy(CacheDirFactory.getICacheDir(hjq.DI()).ZAy(), hjq);
                    edVarZAy.ZAy("material_meta", hjq);
                    edVarZAy.ZAy("ad_slot", hjq.qzz());
                    com.bytedance.sdk.openadsdk.core.QgL.ys.ZAy.ZAy(edVarZAy, new com.bykv.vk.openvk.ZAy.ZAy.ZAy.ys.ed() { // from class: com.bytedance.sdk.openadsdk.activity.pc.3
                        @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.ys.ZAy.InterfaceC0046ZAy
                        public void ZAy(com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.JXf jXf, int i7) {
                        }

                        @Override // com.bykv.vk.openvk.ZAy.ZAy.ZAy.ys.ZAy.InterfaceC0046ZAy
                        public void ZAy(com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.JXf jXf, int i7, String str) {
                        }
                    });
                }
            }
        }
        Dvk.ZAy(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.pc.4
            @Override // java.lang.Runnable
            public void run() {
                pc.this.QgL.set(false);
                pc.this.HFI.ZAy("");
                pc.this.HFI.ZAy(zAy.pc());
                pc.this.lw();
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.activity.JXf
    public void ed(CjQ cjQ, int i7) {
        CjQ cjQ2 = this.lU;
        if (cjQ != cjQ2) {
            return;
        }
        if (i7 == 2) {
            uBq();
            return;
        }
        if (i7 == 1) {
            if (gp()) {
                CjQ cjQ3 = this.lU;
                if (cjQ3 instanceof com.bytedance.sdk.openadsdk.activity.ZAy) {
                    ((com.bytedance.sdk.openadsdk.activity.ZAy) cjQ3).ms();
                    return;
                }
                return;
            }
            ms();
            return;
        }
        if (i7 == 3 || i7 == 4) {
            try {
                cjQ2.Vgq().hjQ.RMZ();
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.VN.JXf("CardsLayoutManager", th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ZAy(int i7, boolean z3) {
        int i9;
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = this.ys.findViewHolderForAdapterPosition(i7);
        if (viewHolderFindViewHolderForAdapterPosition == null || !(viewHolderFindViewHolderForAdapterPosition instanceof ed) || (i9 = this.Ztl) == i7) {
            return;
        }
        ZAy(i9, i7, z3);
        this.Ztl = i7;
        this.XC = SystemClock.elapsedRealtime();
        CjQ cjQZAy = ((ed) viewHolderFindViewHolderForAdapterPosition).ZAy();
        ed(cjQZAy);
        this.TH.add(cjQZAy.JEb.NK());
        if (this.pOH && this.hjQ > 0 && this.Ztl >= this.HFI.ZAy() - this.hjQ) {
            nZD();
        }
        com.bytedance.sdk.openadsdk.activity.ZAy zAyBzE = bzE();
        if (zAyBzE != null) {
            if (!this.bzE && this.qQ.findLastVisibleItemPosition() >= this.Ztl + 1) {
                zAyBzE.ys(true);
            }
            this.NJ.add(Integer.valueOf(this.Ztl + 1));
            zAyBzE.RMZ();
            this.RW = false;
            return;
        }
        this.RW = true;
    }

    private void ZAy(int i7, int i9, boolean z3) {
        String str;
        if (i7 < 0 || i9 < 0 || i7 == i9) {
            return;
        }
        if (z3) {
            str = "auto_down";
        } else {
            str = i9 > i7 ? "down" : "up";
        }
        final String str2 = str;
        final long jElapsedRealtime = (SystemClock.elapsedRealtime() - this.XC) / 1000;
        List<hjQ> listYs = this.HFI.ys();
        final int size = i7 % listYs.size();
        final int size2 = i9 % listYs.size();
        hjQ hjq = listYs.get(size);
        com.bytedance.sdk.openadsdk.pc.JXf.ZAy(System.currentTimeMillis(), hjq, hjq.pc(), "slide", new com.bytedance.sdk.openadsdk.GEA.JXf.ZAy() { // from class: com.bytedance.sdk.openadsdk.activity.pc.6
            @Override // com.bytedance.sdk.openadsdk.GEA.JXf.ZAy
            public JSONObject ZAy() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put(IPortraitService.FROM, size + 1);
                    jSONObject3.put("to", size2 + 1);
                    jSONObject3.put("direction", str2);
                    jSONObject3.put("click_user_remaining", jElapsedRealtime);
                    jSONObject2.put("pag_json_data", jSONObject3.toString());
                    jSONObject.put("ad_extra_data", jSONObject2);
                } catch (Exception unused) {
                }
                return jSONObject;
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.activity.JXf
    public void ZAy(Activity activity) {
        super.ZAy(activity);
        DZJ.ZAy(activity);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.JXf
    public void ZAy(final CjQ cjQ, CjQ cjQ2, ed.ys ysVar) {
        long jJXf;
        if (cjQ != this.lU) {
            return;
        }
        if (cjQ.uH() || Ztl.ed(cjQ.JEb)) {
            jJXf = 500;
        } else {
            zJF zjfGA = cjQ.JEb.gA();
            jJXf = zjfGA != null ? ((long) zjfGA.JXf()) * 1000 : 0L;
        }
        HFI hfi = this.Al;
        if (hfi != null) {
            hfi.pc();
        }
        HFI hfi2 = new HFI(Math.max(500L, jJXf)) { // from class: com.bytedance.sdk.openadsdk.activity.pc.7
            @Override // com.bytedance.sdk.openadsdk.activity.pc.HFI
            public void ZAy() {
                pc.this.JXf(cjQ);
            }
        };
        this.Al = hfi2;
        hfi2.ys();
    }

    private void ZAy(int i7) {
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        int iFindFirstVisibleItemPosition = this.qQ.findFirstVisibleItemPosition();
        int iFindLastVisibleItemPosition = this.qQ.findLastVisibleItemPosition();
        if (i7 < iFindFirstVisibleItemPosition) {
            this.ys.smoothScrollToPosition(i7);
            return;
        }
        if (i7 <= iFindLastVisibleItemPosition) {
            int i9 = i7 - iFindFirstVisibleItemPosition;
            int childCount = this.ys.getChildCount();
            if (i9 <= 0 || i9 >= childCount || (viewHolderFindViewHolderForAdapterPosition = this.ys.findViewHolderForAdapterPosition(i7 - 1)) == null) {
                return;
            }
            this.ys.smoothScrollBy(0, viewHolderFindViewHolderForAdapterPosition.itemView.getBottom());
            return;
        }
        this.ys.smoothScrollToPosition(this.Dvk);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.JXf
    public void ZAy(boolean z3) {
        super.ZAy(z3);
        CjQ cjQ = this.lU;
        if (cjQ != null) {
            cjQ.JXf(z3);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.JXf
    public boolean ZAy(CjQ cjQ, int i7) {
        com.bytedance.sdk.openadsdk.activity.ys ysVar = this.ms;
        return ysVar != null && ysVar == cjQ;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.JXf
    public void ZAy(View view) {
        super.ZAy(view);
        if (view.getParent() != null) {
            return;
        }
        view.setVisibility(4);
        this.cMH.addView(view, 0);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.JXf
    public void ZAy(Map<String, Object> map, CjQ cjQ, float f5, float f10) {
        Object jSONObject = map.get("pag_json_data");
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        if (jSONObject instanceof JSONObject) {
            try {
                com.bytedance.sdk.openadsdk.component.reward.view.JEb jEbZAy = cjQ.ZAy();
                ((JSONObject) jSONObject).put("width", jEbZAy.getWidth());
                ((JSONObject) jSONObject).put("height", jEbZAy.getHeight());
                int i7 = cjQ.par;
                ((JSONObject) jSONObject).put("click_feed_top", i7 == this.qQ.findFirstVisibleItemPosition() ? 1 : 0);
                ((JSONObject) jSONObject).put("click_on_final", i7 == this.HFI.pc() ? 1 : 0);
                ((JSONObject) jSONObject).put("click_countdown_remaining", this.gp);
                ((JSONObject) jSONObject).put("click_user_remaining", i7 == this.Ztl ? (SystemClock.elapsedRealtime() - this.XC) / 1000 : 0L);
                map.put("pag_json_data", jSONObject.toString());
            } catch (Exception unused) {
            }
        }
    }
}
