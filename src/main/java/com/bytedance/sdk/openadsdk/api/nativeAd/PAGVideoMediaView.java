package com.bytedance.sdk.openadsdk.api.nativeAd;

import android.content.Context;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.QgL.ed.HFI;
import com.bytedance.sdk.openadsdk.core.ed.ZAy;
import com.bytedance.sdk.openadsdk.core.model.hjQ;
import com.bytedance.sdk.openadsdk.utils.pc;

/* JADX INFO: loaded from: classes.dex */
public class PAGVideoMediaView extends PAGMediaView implements ZAy.InterfaceC0128ZAy {
    private final com.bytedance.sdk.openadsdk.ZAy.ed.ZAy JXf;
    private HFI ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private hjQ f18379pc;

    public PAGVideoMediaView(Context context, View view, com.bytedance.sdk.openadsdk.ZAy.ed.ZAy zAy) {
        super(context);
        ZAy(view);
        this.JXf = zAy;
    }

    private void ZAy(View view) {
        if (view instanceof HFI) {
            HFI hfi = (HFI) view;
            this.ed = hfi;
            addView(hfi, -1, -1);
        }
    }

    private boolean ed() {
        HFI hfi = this.ed;
        if (hfi != null) {
            return hfi.TH();
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView
    public void close() {
        HFI hfi = this.ed;
        if (hfi != null) {
            hfi.NJ();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.ed.ZAy.InterfaceC0128ZAy
    public long getVideoProgress() {
        HFI hfi = this.ed;
        if (hfi == null || hfi.getNativeVideoController() == null) {
            return 0L;
        }
        return this.ed.getNativeVideoController().HFI();
    }

    public void handleInterruptVideo() {
        if (ed()) {
            return;
        }
        ZAy();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        pc.ZAy(this, this.f18379pc);
    }

    public void setMaterialMeta(hjQ hjq) {
        this.f18379pc = hjq;
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        super.setOnClickListener(onClickListener);
        if (onClickListener instanceof ZAy) {
            ((ZAy) onClickListener).ZAy((ZAy.InterfaceC0128ZAy) this);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView
    public void setVideoAdListener(final PAGVideoAdListener pAGVideoAdListener) {
        com.bytedance.sdk.openadsdk.ZAy.ed.ZAy zAy = this.JXf;
        if (zAy == null) {
            return;
        }
        zAy.ZAy(new PAGVideoAdListener() { // from class: com.bytedance.sdk.openadsdk.api.nativeAd.PAGVideoMediaView.1
            @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGVideoAdListener
            public void onVideoAdComplete() {
                PAGVideoAdListener pAGVideoAdListener2 = pAGVideoAdListener;
                if (pAGVideoAdListener2 != null) {
                    pAGVideoAdListener2.onVideoAdComplete();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGVideoAdListener
            public void onVideoAdPaused() {
                PAGVideoAdListener pAGVideoAdListener2 = pAGVideoAdListener;
                if (pAGVideoAdListener2 != null) {
                    pAGVideoAdListener2.onVideoAdPaused();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGVideoAdListener
            public void onVideoAdPlay() {
                PAGVideoAdListener pAGVideoAdListener2 = pAGVideoAdListener;
                if (pAGVideoAdListener2 != null) {
                    pAGVideoAdListener2.onVideoAdPlay();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGVideoAdListener
            public void onVideoError() {
                PAGVideoAdListener pAGVideoAdListener2 = pAGVideoAdListener;
                if (pAGVideoAdListener2 != null) {
                    pAGVideoAdListener2.onVideoError();
                }
            }
        });
    }

    private void ZAy() {
        HFI hfi = this.ed;
        if (hfi != null) {
            hfi.GEA();
        }
    }
}
