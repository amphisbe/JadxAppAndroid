package com.mbridge.msdk.out;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class NativeListener {

    public interface FilpListener {
        void filpEvent(int i7);
    }

    public interface NativeAdListener {
        void onAdClick(Campaign campaign);

        void onAdFramesLoaded(List<Frame> list);

        void onAdLoadError(String str);

        void onAdLoaded(List<Campaign> list, int i7);

        void onLoggingImpression(int i7);
    }

    public interface NativeTrackingListener extends BaseTrackingListener {
        void onDismissLoading(Campaign campaign);

        void onDownloadFinish(Campaign campaign);

        void onDownloadProgress(int i7);

        void onDownloadStart(Campaign campaign);

        boolean onInterceptDefaultLoadingDialog();

        void onShowLoading(Campaign campaign);
    }

    public static class Template {
        private int adNum;
        private int id;

        public Template(int i7, int i9) {
            this.id = i7;
            this.adNum = i9;
        }

        public int getAdNum() {
            return this.adNum;
        }

        public int getId() {
            return this.id;
        }

        public void setAdNum(int i7) {
            this.adNum = i7;
        }

        public void setId(int i7) {
            this.id = i7;
        }
    }

    public interface TrackingExListener extends NativeTrackingListener {
        void onLeaveApp();
    }
}
