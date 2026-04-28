package com.bytedance.sdk.openadsdk.ZAy.ed;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGImageItem;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGVideoAdListener;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGVideoMediaView;
import com.bytedance.sdk.openadsdk.core.CjQ.JEb;
import com.bytedance.sdk.openadsdk.core.CjQ.VN;
import com.bytedance.sdk.openadsdk.core.CjQ.blP;
import com.bytedance.sdk.openadsdk.core.ed.JXf;
import com.bytedance.sdk.openadsdk.core.model.YF;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.core.settings.TH;
import com.bytedance.sdk.openadsdk.core.uLe;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.utils.DZJ;
import java.lang.ref.WeakReference;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ZAy {
    private PAGMediaView CjQ;
    private ed HFI;
    private VN JEb;
    private final String JXf;
    private com.bytedance.sdk.openadsdk.core.ed.ed QgL;
    private boolean TH = false;
    protected final hjQ ZAy;
    private WeakReference<com.bytedance.sdk.openadsdk.core.par.HFI> bzE;
    private PAGMediaView cMH;
    private final Context ed;
    private com.bytedance.sdk.openadsdk.core.ed.ZAy par;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private boolean f18343pc;
    private com.bytedance.sdk.openadsdk.ZAy.ed.ZAy.JXf qQ;
    private WeakReference<com.bytedance.sdk.openadsdk.core.QgL.ed.HFI> ys;

    public ZAy(Context context, hjQ hjq, String str) {
        this.ed = context;
        this.ZAy = hjq;
        this.JXf = str;
    }

    private PAGMediaView bzE() {
        if (!hjQ.ys(this.ZAy)) {
            com.bytedance.sdk.openadsdk.ZAy.ed.ZAy.JXf jXf = this.qQ;
            if (jXf == null) {
                return null;
            }
            VN vnPc = jXf.pc();
            vnPc.setTag(520093762, Boolean.TRUE);
            if (!this.TH) {
                this.qQ.ys();
            }
            this.TH = true;
            return ZAy(vnPc);
        }
        com.bytedance.sdk.openadsdk.ZAy.ed.ZAy.JXf jXf2 = this.qQ;
        if (jXf2 == null || !(jXf2 instanceof com.bytedance.sdk.openadsdk.ZAy.ed.ZAy.ed)) {
            return null;
        }
        blP blp = (blP) jXf2.pc();
        blp.setTag(520093762, Boolean.TRUE);
        if (!this.TH) {
            this.qQ.ys();
        }
        this.TH = true;
        return ZAy(blp);
    }

    public PAGMediaView CjQ() {
        return this.cMH;
    }

    public String HFI() {
        hjQ hjq = this.ZAy;
        if (hjq != null) {
            return hjq.sl();
        }
        return null;
    }

    public PAGMediaView JEb() {
        if (!hjQ.ys(this.ZAy)) {
            List<YF> listSSc = this.ZAy.sSc();
            if (listSSc == null || listSSc.isEmpty()) {
                ApmHelper.reportCustomError("images empty", "getMediaView return null", new RuntimeException());
                return null;
            }
            ImageView imageView = new ImageView(this.ed);
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            YF yf = listSSc.get(0);
            if (yf != null) {
                com.bytedance.sdk.openadsdk.JEb.pc.ZAy(yf).JXf(1).ZAy(com.bytedance.sdk.openadsdk.JEb.JXf.ZAy(this.ZAy, yf.ZAy(), imageView));
            }
            PAGMediaView pAGMediaViewZAy = ZAy(imageView);
            if (this.par == null || !TH.JA().JXf(String.valueOf(this.ZAy.mwh()))) {
                pAGMediaViewZAy.setOnClickListener(null);
                pAGMediaViewZAy.setOnTouchListener(null);
            } else {
                pAGMediaViewZAy.setOnClickListener(this.par);
                pAGMediaViewZAy.setOnTouchListener(this.par);
            }
            pAGMediaViewZAy.setTag(520093762, Boolean.TRUE);
            PAGMediaView pAGMediaView = this.CjQ;
            if (pAGMediaView != null) {
                pAGMediaView.setOnClickListener(null);
                this.CjQ.setOnTouchListener(null);
            }
            this.CjQ = pAGMediaViewZAy;
            return pAGMediaViewZAy;
        }
        ed edVar = this.HFI;
        if (edVar == null) {
            ApmHelper.reportCustomError("mPAGFeedVideoAdImpl null", "getMediaView return null", new RuntimeException());
            return null;
        }
        View viewYs = edVar.ys();
        if (viewYs == null) {
            ApmHelper.reportCustomError("adVideoView null", "getMediaView return null", new RuntimeException());
            return null;
        }
        if (viewYs.getParent() instanceof ViewGroup) {
            ((ViewGroup) viewYs.getParent()).removeView(viewYs);
        }
        PAGMediaView pAGMediaView2 = this.CjQ;
        if (pAGMediaView2 != null) {
            pAGMediaView2.setOnClickListener(null);
            this.CjQ.setOnTouchListener(null);
        }
        PAGVideoMediaView pAGVideoMediaView = new PAGVideoMediaView(this.ed, viewYs, this);
        pAGVideoMediaView.setTag(520093762, Boolean.TRUE);
        if (this.par == null || !TH.JA().JXf(String.valueOf(this.ZAy.mwh()))) {
            com.bytedance.sdk.openadsdk.core.ed.JXf jXf = new com.bytedance.sdk.openadsdk.core.ed.JXf() { // from class: com.bytedance.sdk.openadsdk.ZAy.ed.ZAy.2
                @Override // com.bytedance.sdk.openadsdk.core.ed.JXf
                public void ZAy(View view, float f5, float f10, float f11, float f12, SparseArray<JXf.ZAy> sparseArray, boolean z3) {
                    try {
                        ((PAGVideoMediaView) view).handleInterruptVideo();
                    } catch (Exception unused) {
                    }
                }
            };
            pAGVideoMediaView.setOnClickListener(jXf);
            pAGVideoMediaView.setOnTouchListener(jXf);
        } else {
            pAGVideoMediaView.setOnClickListener(this.par);
            pAGVideoMediaView.setOnTouchListener(this.par);
        }
        this.CjQ = pAGVideoMediaView;
        pAGVideoMediaView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        return pAGVideoMediaView;
    }

    public PAGImageItem JXf() {
        hjQ hjq = this.ZAy;
        if (hjq == null || hjq.DX() == null) {
            return null;
        }
        return new PAGImageItem(this.ZAy.DX().JXf(), this.ZAy.DX().ed(), this.ZAy.DX().ZAy(), (float) this.ZAy.DX().pc());
    }

    public void QgL() {
        Context context = this.ed;
        if (context != null) {
            TTWebsiteActivity.ZAy(context, this.ZAy, this.JXf);
        }
    }

    public void TH() {
        com.bytedance.sdk.openadsdk.core.par.HFI hfi;
        WeakReference<com.bytedance.sdk.openadsdk.core.par.HFI> weakReference = this.bzE;
        if (weakReference == null || (hfi = weakReference.get()) == null) {
            return;
        }
        hfi.ZAy(13);
    }

    public void ZAy(ed edVar) {
        this.HFI = edVar;
    }

    public View cMH() {
        if (uLe.ZAy() == null) {
            return null;
        }
        PAGLogoView pAGLogoView = new PAGLogoView(uLe.ZAy()) { // from class: com.bytedance.sdk.openadsdk.ZAy.ed.ZAy.4
            int ZAy = 0;
            int ed = 0;

            @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
            public void onLayout(boolean z3, int i7, int i9, int i10, int i11) {
                super.onLayout(z3, i7, i9, i10, i11);
                try {
                    Object parent = getParent();
                    if (parent == null || this.ZAy == 0 || this.ed == 0) {
                        return;
                    }
                    int width = ((View) parent).getWidth();
                    int height = ((View) parent).getHeight();
                    int i12 = this.ZAy;
                    if (width < i12 || height < this.ed) {
                        float fMin = Math.min(height / this.ed, width / i12);
                        int i13 = (width - this.ZAy) / 2;
                        if (fMin != 1.0f) {
                            setScaleX(fMin);
                            setScaleY(fMin);
                            setTranslationX(i13);
                        }
                    }
                } catch (Throwable th) {
                    th.getMessage();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.PAGLogoView, android.widget.LinearLayout, android.view.View
            public void onMeasure(int i7, int i9) {
                if (this.ZAy == 0) {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(1073741823, Integer.MIN_VALUE), i9);
                    this.ZAy = getMeasuredWidth();
                    this.ed = this.containerHeight;
                }
                setMeasuredDimension(this.ZAy, this.ed);
            }
        };
        pAGLogoView.initData(this.ZAy);
        pAGLogoView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.ZAy.ed.ZAy.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ZAy.this.QgL();
            }
        });
        return pAGLogoView;
    }

    public VN ed() {
        return this.JEb;
    }

    public View par() {
        hjQ hjq;
        if (uLe.ZAy() == null || (hjq = this.ZAy) == null || !hjq.EuA() || !this.ZAy.YF()) {
            return null;
        }
        ImageView imageView = new ImageView(uLe.ZAy());
        com.bytedance.sdk.openadsdk.YF.ed.ed().ZAy((int) DZJ.ZAy(uLe.ZAy(), 14.0f, true), imageView, this.ZAy);
        return imageView;
    }

    public String pc() {
        hjQ hjq = this.ZAy;
        if (hjq != null) {
            return ZAy(hjq);
        }
        return null;
    }

    public PAGMediaView qQ() {
        PAGMediaView pAGMediaViewJEb;
        com.bytedance.sdk.openadsdk.utils.ed.ZAy(this.ZAy);
        if (this.ZAy.zEM() == 2) {
            pAGMediaViewJEb = bzE();
            ZAy(pAGMediaViewJEb);
        } else {
            pAGMediaViewJEb = JEb();
        }
        if (pAGMediaViewJEb != null) {
            pAGMediaViewJEb.setMrcTrackerKey(com.bytedance.sdk.openadsdk.ycf.ed.ys.ed(this.ZAy));
        } else {
            pAGMediaViewJEb = new PAGMediaView(this.ed) { // from class: com.bytedance.sdk.openadsdk.ZAy.ed.ZAy.1
                @Override // android.view.ViewGroup, android.view.View
                public void onAttachedToWindow() {
                    super.onAttachedToWindow();
                    com.bytedance.sdk.openadsdk.utils.pc.ZAy(this, ZAy.this.ZAy);
                }
            };
        }
        if (pAGMediaViewJEb instanceof PAGVideoMediaView) {
            ((PAGVideoMediaView) pAGMediaViewJEb).setMaterialMeta(this.ZAy);
        }
        this.cMH = pAGMediaViewJEb;
        return pAGMediaViewJEb;
    }

    public String ys() {
        hjQ hjq = this.ZAy;
        if (hjq != null) {
            return ed(hjq);
        }
        return null;
    }

    private String ed(hjQ hjq) {
        return !TextUtils.isEmpty(hjq.BVN()) ? hjq.BVN() : !TextUtils.isEmpty(hjq.Uw()) ? hjq.Uw() : "";
    }

    public void ZAy(com.bytedance.sdk.openadsdk.ZAy.ed.ZAy.JXf jXf) {
        this.qQ = jXf;
    }

    public void ZAy(com.bytedance.sdk.openadsdk.core.QgL.ed.HFI hfi) {
        this.ys = new WeakReference<>(hfi);
    }

    public void ZAy(boolean z3) {
        this.f18343pc = z3;
    }

    public PAGMediaView ZAy() {
        return this.CjQ;
    }

    public void ZAy(com.bytedance.sdk.openadsdk.core.ed.ZAy zAy) {
        this.par = zAy;
    }

    private String ZAy(hjQ hjq) {
        if (hjq.VR() != null && !TextUtils.isEmpty(hjq.VR().ed())) {
            return hjq.VR().ed();
        }
        if (!TextUtils.isEmpty(hjq.gK())) {
            return hjq.gK();
        }
        if (!TextUtils.isEmpty(hjq.BVN())) {
            return hjq.BVN();
        }
        return "";
    }

    private JXf ed(final PAGVideoAdListener pAGVideoAdListener) {
        return new JXf() { // from class: com.bytedance.sdk.openadsdk.ZAy.ed.ZAy.6
            @Override // com.bytedance.sdk.openadsdk.ZAy.ed.JXf
            public void JXf(PAGNativeAd pAGNativeAd) {
                PAGVideoAdListener pAGVideoAdListener2 = pAGVideoAdListener;
                if (pAGVideoAdListener2 != null) {
                    pAGVideoAdListener2.onVideoAdComplete();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.ZAy.ed.JXf
            public void ZAy(int i7, int i9) {
                PAGVideoAdListener pAGVideoAdListener2 = pAGVideoAdListener;
                if (pAGVideoAdListener2 != null) {
                    pAGVideoAdListener2.onVideoError();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.ZAy.ed.JXf
            public void ed(PAGNativeAd pAGNativeAd) {
                PAGVideoAdListener pAGVideoAdListener2 = pAGVideoAdListener;
                if (pAGVideoAdListener2 != null) {
                    pAGVideoAdListener2.onVideoAdPaused();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.ZAy.ed.JXf
            public void ZAy(PAGNativeAd pAGNativeAd) {
                PAGVideoAdListener pAGVideoAdListener2 = pAGVideoAdListener;
                if (pAGVideoAdListener2 != null) {
                    pAGVideoAdListener2.onVideoAdPlay();
                }
            }
        };
    }

    public void ZAy(com.bytedance.sdk.openadsdk.core.ed.ed edVar) {
        this.QgL = edVar;
    }

    private void ZAy(PAGMediaView pAGMediaView) {
        if (pAGMediaView == null) {
            return;
        }
        try {
            pAGMediaView.setBackgroundColor(-16777216);
        } catch (Exception unused) {
        }
    }

    private PAGMediaView ZAy(final View view) {
        int i7;
        if (view == null) {
            return null;
        }
        if (view.getParent() instanceof ViewGroup) {
            ((ViewGroup) view.getParent()).removeView(view);
        }
        VN vn = this.JEb;
        if (vn != null) {
            vn.setClickListener(null);
            this.JEb.setClickCreativeListener(null);
        }
        com.bytedance.sdk.openadsdk.core.ed.ed edVar = this.QgL;
        if (edVar != null && (edVar instanceof JEb) && (view instanceof VN)) {
            ((VN) view).setClickListener((JEb) edVar);
        }
        com.bytedance.sdk.openadsdk.core.ed.ZAy zAy = this.par;
        if (zAy != null && (zAy instanceof com.bytedance.sdk.openadsdk.core.CjQ.CjQ) && (view instanceof VN)) {
            ((VN) view).setClickCreativeListener((com.bytedance.sdk.openadsdk.core.CjQ.CjQ) zAy);
        }
        PAGMediaView pAGMediaView = new PAGMediaView(this.ed) { // from class: com.bytedance.sdk.openadsdk.ZAy.ed.ZAy.3
            private void ZAy(boolean z3) {
                Integer num = this.ZAy;
                if (num != null) {
                    com.bytedance.sdk.openadsdk.ycf.ed.ys.ZAy(com.bytedance.sdk.openadsdk.ycf.ed.ys.ZAy(num), z3 ? 4 : 8);
                }
                hjQ hjq = ZAy.this.ZAy;
                if (hjq != null) {
                    com.bytedance.sdk.openadsdk.ycf.ZAy.JXf.ZAy(hjq, z3);
                }
            }

            @Override // android.view.ViewGroup, android.view.View
            public void onAttachedToWindow() {
                super.onAttachedToWindow();
                com.bytedance.sdk.openadsdk.utils.pc.ZAy(this, ZAy.this.ZAy);
            }

            @Override // android.view.View
            public void onWindowFocusChanged(boolean z3) {
                super.onWindowFocusChanged(z3);
                if (view instanceof VN) {
                    return;
                }
                ZAy(z3);
            }

            @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView
            public void setVideoAdListener(PAGVideoAdListener pAGVideoAdListener) {
                super.setVideoAdListener(pAGVideoAdListener);
                ZAy.this.ZAy(pAGVideoAdListener);
            }
        };
        int i9 = -1;
        pAGMediaView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            i9 = layoutParams.width;
            i7 = layoutParams.height;
        } else {
            i7 = -1;
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(i9, i7);
        layoutParams2.gravity = 17;
        pAGMediaView.addView(view, layoutParams2);
        if (view instanceof VN) {
            this.JEb = (VN) view;
        }
        return pAGMediaView;
    }

    public void ZAy(PAGVideoAdListener pAGVideoAdListener) {
        com.bytedance.sdk.openadsdk.ZAy.ed.ZAy.JXf jXf;
        if (this.ZAy.zEM() == 2 && hjQ.ys(this.ZAy) && (jXf = this.qQ) != null && (jXf instanceof com.bytedance.sdk.openadsdk.ZAy.ed.ZAy.ed)) {
            blP blp = (blP) jXf.pc();
            if (blp != null) {
                blp.setVideoAdListener(ed(pAGVideoAdListener));
                return;
            }
            return;
        }
        ed edVar = this.HFI;
        if (edVar != null) {
            edVar.ZAy(ed(pAGVideoAdListener));
        }
    }

    public void ZAy(com.bytedance.sdk.openadsdk.core.par.HFI hfi) {
        this.bzE = new WeakReference<>(hfi);
    }
}
