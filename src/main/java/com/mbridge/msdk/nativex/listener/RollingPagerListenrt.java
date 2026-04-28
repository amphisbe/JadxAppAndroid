package com.mbridge.msdk.nativex.listener;

import android.content.Context;
import androidx.viewpager.widget.h;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.j;
import com.mbridge.msdk.foundation.same.report.metrics.d;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.out.Frame;
import com.mbridge.msdk.out.NativeListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class RollingPagerListenrt implements h {
    private NativeListener.FilpListener FilpListening;
    private List<Frame> frames;
    private List<Integer> list = new ArrayList();
    private com.mbridge.msdk.foundation.same.report.h reportController;
    private String unit_id;

    @Override // androidx.viewpager.widget.h
    public void onPageScrollStateChanged(int i7) {
    }

    @Override // androidx.viewpager.widget.h
    public void onPageScrolled(int i7, float f5, int i9) {
    }

    @Override // androidx.viewpager.widget.h
    public void onPageSelected(int i7) {
        reportRollBC(i7);
    }

    public void reportRollBC(int i7) {
        try {
            NativeListener.FilpListener filpListener = this.FilpListening;
            if (filpListener != null) {
                filpListener.filpEvent(i7);
            }
            if (this.list.contains(Integer.valueOf(i7))) {
                return;
            }
            this.list.add(Integer.valueOf(i7));
            Frame frame = this.frames.get(i7);
            List<CampaignEx> campaigns = frame.getCampaigns();
            if (campaigns == null || campaigns.isEmpty()) {
                return;
            }
            CampaignEx campaignEx = campaigns.get(0);
            StringBuilder sb2 = new StringBuilder();
            for (int i9 = 0; i9 < campaigns.size(); i9++) {
                campaignEx = campaigns.get(i9);
                if (i9 == campaigns.size() - 1) {
                    sb2.append(campaignEx.getId());
                } else {
                    sb2.append(campaignEx.getId() + ",");
                }
            }
            HashMap map = new HashMap();
            map.put("rid", campaignEx.getRequestId());
            map.put("rid_n", campaignEx.getRequestIdNotice());
            map.put("frame_id", (i7 + 1) + "");
            map.put("template", Integer.valueOf(frame.getTemplate()));
            map.put("cids", sb2.toString());
            map.put(MBridgeConstans.PROPERTIES_UNIT_ID, this.unit_id);
            d.b().a(j.a("2000005", map));
        } catch (Throwable th) {
            p0.b("RollingPagerListener", th.getMessage());
        }
    }

    public void setCampList(List<Frame> list, Context context, String str) {
        this.frames = list;
        this.reportController = new com.mbridge.msdk.foundation.same.report.h(context, 2);
        this.unit_id = str;
        this.list.clear();
        reportRollBC(0);
    }

    public void setFilpListening(NativeListener.FilpListener filpListener) {
        this.FilpListening = filpListener;
    }
}
