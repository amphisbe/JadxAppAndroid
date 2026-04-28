package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class DynamicRootView extends FrameLayout implements com.bytedance.sdk.component.adexpress.dynamic.pc, com.bytedance.sdk.component.adexpress.theme.ZAy {
    private String bgColor;
    private Map<Integer, String> bgMaterialCenterCalcColor;
    private ys dynamicBaseWidget;
    private int logoUnionHeight;
    private Context mContext;
    private com.bytedance.sdk.component.adexpress.dynamic.HFI.ZAy mDynamicClickListener;
    boolean mIsMute;
    private ThemeStatusBroadcastReceiver mReceiver;
    private com.bytedance.sdk.component.adexpress.ed.par mRenderListener;
    private com.bytedance.sdk.component.adexpress.ed.TH mRenderRequest;
    private ViewGroup mTimeOut;
    private com.bytedance.sdk.component.adexpress.dynamic.ed muteListener;
    protected final com.bytedance.sdk.component.adexpress.ed.bzE renderResult;
    private int scoreCountWithIcon;
    private List<com.bytedance.sdk.component.adexpress.dynamic.JXf> timeOutListener;
    private int timedown;
    private com.bytedance.sdk.component.adexpress.dynamic.ys videoListener;
    public View videoView;

    public DynamicRootView(Context context, ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver, boolean z3, com.bytedance.sdk.component.adexpress.ed.TH th, com.bytedance.sdk.component.adexpress.dynamic.HFI.ZAy zAy) {
        super(context);
        this.mTimeOut = null;
        this.timedown = 0;
        this.timeOutListener = new ArrayList();
        this.logoUnionHeight = 0;
        this.scoreCountWithIcon = 0;
        this.mContext = context;
        com.bytedance.sdk.component.adexpress.ed.bzE bze = new com.bytedance.sdk.component.adexpress.ed.bzE();
        this.renderResult = bze;
        bze.ZAy(2);
        this.mDynamicClickListener = zAy;
        zAy.ZAy(this);
        this.mReceiver = themeStatusBroadcastReceiver;
        themeStatusBroadcastReceiver.ZAy(this);
        this.mIsMute = z3;
        this.mRenderRequest = th;
    }

    private void checkCanOpenLandingPage(com.bytedance.sdk.component.adexpress.dynamic.pc.CjQ cjQ) {
        com.bytedance.sdk.component.adexpress.dynamic.pc.HFI hfiYs;
        com.bytedance.sdk.component.adexpress.dynamic.pc.ys ysVarCMH = cjQ.cMH();
        if (ysVarCMH == null || (hfiYs = ysVarCMH.ys()) == null) {
            return;
        }
        this.renderResult.ed(hfiYs.Wml());
    }

    private boolean checkSizeValid() {
        ys ysVar = this.dynamicBaseWidget;
        return ysVar.ys > 0.0f && ysVar.HFI > 0.0f;
    }

    private void setClipChildren(ViewGroup viewGroup, com.bytedance.sdk.component.adexpress.dynamic.pc.CjQ cjQ) {
        ViewGroup viewGroup2;
        if (viewGroup == null || (viewGroup2 = (ViewGroup) viewGroup.getParent()) == null || !cjQ.ycf()) {
            return;
        }
        viewGroup2.setClipChildren(false);
        viewGroup2.setClipToPadding(false);
        ViewGroup viewGroup3 = (ViewGroup) viewGroup2.getParent();
        if (viewGroup3 != null) {
            viewGroup3.setClipChildren(false);
            viewGroup3.setClipToPadding(false);
        }
    }

    public void beginHideFromVisible() {
        beginShowFromInvisible(this.dynamicBaseWidget, 4);
    }

    public void beginShowFromInvisible() {
        beginShowFromInvisible(this.dynamicBaseWidget, 0);
    }

    public void callBackRenderFail(int i7, String str) {
        this.renderResult.ZAy(false);
        this.renderResult.ed(i7);
        this.renderResult.ZAy(str);
        this.mRenderListener.ZAy(this.renderResult);
    }

    public String getBgColor() {
        return this.bgColor;
    }

    public Map<Integer, String> getBgMaterialCenterCalcColor() {
        return this.bgMaterialCenterCalcColor;
    }

    public com.bytedance.sdk.component.adexpress.dynamic.HFI.ZAy getDynamicClickListener() {
        return this.mDynamicClickListener;
    }

    public int getLogoUnionHeight() {
        return this.logoUnionHeight;
    }

    public com.bytedance.sdk.component.adexpress.ed.par getRenderListener() {
        return this.mRenderListener;
    }

    public com.bytedance.sdk.component.adexpress.ed.TH getRenderRequest() {
        return this.mRenderRequest;
    }

    public int getScoreCountWithIcon() {
        return this.scoreCountWithIcon;
    }

    public ViewGroup getTimeOut() {
        return this.mTimeOut;
    }

    public List<com.bytedance.sdk.component.adexpress.dynamic.JXf> getTimeOutListener() {
        return this.timeOutListener;
    }

    public int getTimedown() {
        return this.timedown;
    }

    @Override // com.bytedance.sdk.component.adexpress.theme.ZAy
    public void onThemeChanged(int i7) {
        ys ysVar = this.dynamicBaseWidget;
        if (ysVar == null) {
            return;
        }
        ysVar.ZAy(i7);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.pc
    public void onvideoComplate() {
        try {
            this.videoListener.ZAy();
        } catch (Exception unused) {
        }
    }

    public void render(com.bytedance.sdk.component.adexpress.dynamic.pc.CjQ cjQ, int i7) {
        this.dynamicBaseWidget = renderDynamicView(cjQ, this, i7);
        this.renderResult.ZAy(true);
        this.renderResult.ZAy(this.dynamicBaseWidget.ys);
        this.renderResult.ed(this.dynamicBaseWidget.HFI);
        this.renderResult.ZAy(this.videoView);
        this.mRenderListener.ZAy(this.renderResult);
    }

    public ys renderDynamicView(com.bytedance.sdk.component.adexpress.dynamic.pc.CjQ cjQ, ViewGroup viewGroup, int i7) {
        if (cjQ == null) {
            return null;
        }
        List<com.bytedance.sdk.component.adexpress.dynamic.pc.CjQ> listPar = cjQ.par();
        ys ysVarZAy = com.bytedance.sdk.component.adexpress.dynamic.ZAy.ed.ZAy(this.mContext, this, cjQ);
        if (ysVarZAy instanceof RMZ) {
            callBackRenderFail(i7 == 3 ? 128 : 118, "unknow widget");
            return null;
        }
        checkCanOpenLandingPage(cjQ);
        ysVarZAy.JXf();
        if (viewGroup != null) {
            viewGroup.addView(ysVarZAy);
            setClipChildren(viewGroup, cjQ);
        }
        if (listPar == null || listPar.size() <= 0) {
            return null;
        }
        Iterator<com.bytedance.sdk.component.adexpress.dynamic.pc.CjQ> it = listPar.iterator();
        while (it.hasNext()) {
            renderDynamicView(it.next(), ysVarZAy, i7);
        }
        return ysVarZAy;
    }

    public void setBgColor(String str) {
        this.bgColor = str;
    }

    public void setBgMaterialCenterCalcColor(Map<Integer, String> map) {
        this.bgMaterialCenterCalcColor = map;
    }

    public void setDislikeView(View view) {
        this.mDynamicClickListener.ed(view);
    }

    public void setLogoUnionHeight(int i7) {
        this.logoUnionHeight = i7;
    }

    public void setMuteListener(com.bytedance.sdk.component.adexpress.dynamic.ed edVar) {
        this.muteListener = edVar;
    }

    public void setRenderListener(com.bytedance.sdk.component.adexpress.ed.par parVar) {
        this.mRenderListener = parVar;
        this.mDynamicClickListener.ZAy(parVar);
    }

    public void setScoreCountWithIcon(int i7) {
        this.scoreCountWithIcon = i7;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.pc
    public void setSoundMute(boolean z3) {
        com.bytedance.sdk.component.adexpress.dynamic.ed edVar = this.muteListener;
        if (edVar != null) {
            edVar.setSoundMute(z3);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.pc
    public void setTime(CharSequence charSequence, int i7, int i9, boolean z3) {
        for (int i10 = 0; i10 < this.timeOutListener.size(); i10++) {
            if (this.timeOutListener.get(i10) != null) {
                this.timeOutListener.get(i10).ZAy(charSequence, i7 == 1, i9, z3);
            }
        }
    }

    public void setTimeOut(ViewGroup viewGroup) {
        this.mTimeOut = viewGroup;
    }

    public void setTimeOutListener(com.bytedance.sdk.component.adexpress.dynamic.JXf jXf) {
        this.timeOutListener.add(jXf);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.pc
    public void setTimeUpdate(int i7) {
        this.videoListener.setTimeUpdate(i7);
    }

    public void setTimedown(int i7) {
        this.timedown = i7;
    }

    public void setVideoListener(com.bytedance.sdk.component.adexpress.dynamic.ys ysVar) {
        this.videoListener = ysVar;
    }

    public void updateRenderInfoForVideo(double d9, double d10, double d11, double d12, float f5) {
        this.renderResult.JXf(d9);
        this.renderResult.pc(d10);
        this.renderResult.ys(d11);
        this.renderResult.HFI(d12);
        this.renderResult.ZAy(f5);
        this.renderResult.ed(f5);
        this.renderResult.JXf(f5);
        this.renderResult.pc(f5);
    }

    public void beginShowFromInvisible(ys ysVar, int i7) {
        if (ysVar == null) {
            return;
        }
        if (ysVar.getBeginInvisibleAndShow()) {
            ysVar.setVisibility(i7);
            View view = ysVar.GEA;
            if (view != null) {
                view.setVisibility(i7);
            }
        }
        int childCount = ysVar.getChildCount();
        if (childCount <= 0) {
            return;
        }
        for (int i9 = 0; i9 < childCount; i9++) {
            if (ysVar.getChildAt(i9) instanceof ys) {
                beginShowFromInvisible((ys) ysVar.getChildAt(i9), i7);
            }
        }
    }
}
