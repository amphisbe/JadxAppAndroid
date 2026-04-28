package com.ss.ttvideoengine.log;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.bytedance.vcloud.networkpredictor.ISpeedPredictor;
import com.kuaishou.weapon.p0.t;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.ttvideoengine.strategrycenter.StrategyCenter;
import com.ss.ttvideoengine.utils.EngineThreadPool;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class VideoEventAbrEvent {
    private static final String TAG = "VideoEventAbrEvent";
    public static final String monitorName = "videoplayer_abrswitch";
    public VideoEventBase mEventBase;
    private ArrayList<EventContext> mEventContexts = new ArrayList<>();

    public static class AsyncGetLogDataRunnable implements Runnable {
        private Context rContext;
        private VideoEventAbrEvent rEvent;
        private VideoEventBase rEventBase;
        private EventContext rEventContext;
        private Handler rHandler = new Handler(Looper.getMainLooper());

        public AsyncGetLogDataRunnable(Context context, VideoEventAbrEvent videoEventAbrEvent, VideoEventBase videoEventBase, EventContext eventContext) {
            this.rEvent = videoEventAbrEvent;
            this.rEventBase = videoEventBase;
            this.rContext = context;
            this.rEventContext = eventContext;
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoEventAbrEvent videoEventAbrEvent = this.rEvent;
            if (videoEventAbrEvent == null) {
                return;
            }
            VideoEventBase videoEventBase = this.rEventBase;
            final boolean z3 = videoEventBase != null && videoEventBase.isUploadLogEnabled;
            final JSONObject jsonObject = videoEventAbrEvent.toJsonObject(this.rEventContext, videoEventBase);
            Handler handler = this.rHandler;
            if (handler == null || handler.getLooper() == null) {
                VideoEventManager.instance.addEventV2(z3, jsonObject, VideoEventAbrEvent.monitorName);
            } else {
                this.rHandler.post(new Runnable() { // from class: com.ss.ttvideoengine.log.VideoEventAbrEvent.AsyncGetLogDataRunnable.1
                    @Override // java.lang.Runnable
                    public void run() {
                        VideoEventManager.instance.addEventV2(z3, jsonObject, VideoEventAbrEvent.monitorName);
                    }
                });
            }
        }
    }

    public class EventContext {
        public String mAbrV;
        public long mAudioBufferLen;
        public long mCostTime;
        public long mDelayTime;
        public String mEndType;
        public long mEventTime;
        public long mMaxBufferLen;
        public long mNewBr;
        public long mOldBr;
        public int mReason;
        public float mSpeed;
        public int mSwitch2new;
        public long mVideoBufferLen;
        public long mWasteByte;

        private EventContext() {
            this.mEventTime = -2147483648L;
            this.mCostTime = -2147483648L;
            this.mEndType = "";
            this.mAbrV = "";
            this.mOldBr = -1L;
            this.mNewBr = -1L;
            this.mMaxBufferLen = -1L;
            this.mAudioBufferLen = -1L;
            this.mVideoBufferLen = -1L;
            this.mSpeed = -1.0f;
            this.mDelayTime = -1L;
            this.mWasteByte = -1L;
            this.mSwitch2new = 0;
            this.mReason = -1;
        }
    }

    public VideoEventAbrEvent(VideoEventBase videoEventBase) {
        this.mEventBase = videoEventBase;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject toJsonObject(EventContext eventContext, VideoEventBase videoEventBase) {
        HashMap map = new HashMap();
        if (videoEventBase != null) {
            LoggerUtils.putToMap(map, "player_sessionid", videoEventBase.mSessionID);
            LoggerUtils.putToMap(map, t.f21486c, videoEventBase.mVid);
            LoggerUtils.putToMap(map, t.f21505x, videoEventBase.f30764pc);
            LoggerUtils.putToMap(map, "sv", videoEventBase.sv);
            LoggerUtils.putToMap(map, TextureRenderKeys.KEY_IS_BMF_VQSCORE_SDK_VERSION, videoEventBase.sdk_version);
            LoggerUtils.putToMap(map, "vtype", videoEventBase.vtype);
        }
        LoggerUtils.putToMap(map, "abrv", eventContext.mAbrV);
        LoggerUtils.putToMap((Map) map, "cost_time", eventContext.mCostTime);
        LoggerUtils.putToMap((Map) map, "pr_time", eventContext.mEventTime);
        LoggerUtils.putToMap(map, "end_type", eventContext.mEndType);
        LoggerUtils.putToMap((Map) map, "old_br", eventContext.mOldBr);
        LoggerUtils.putToMap((Map) map, "new_br", eventContext.mNewBr);
        LoggerUtils.putToMap((Map) map, "max_buf", eventContext.mMaxBufferLen);
        LoggerUtils.putToMap((Map) map, "abuf", eventContext.mAudioBufferLen);
        LoggerUtils.putToMap((Map) map, "vbuf", eventContext.mVideoBufferLen);
        LoggerUtils.putToMap(map, "netspeed", eventContext.mSpeed);
        LoggerUtils.putToMap((Map) map, "delaytime", eventContext.mDelayTime);
        LoggerUtils.putToMap((Map) map, "tonew", eventContext.mSwitch2new);
        LoggerUtils.putToMap((Map) map, "reason", eventContext.mReason);
        TTVideoEngineLog.d(TAG, "AbrSwitch:" + map.toString());
        return new JSONObject(map);
    }

    public void abrSwitchEnd(long j) {
        if (this.mEventContexts == null) {
            return;
        }
        EventContext eventContextRemove = null;
        while (!this.mEventContexts.isEmpty() && ((eventContextRemove = this.mEventContexts.remove(0)) == null || eventContextRemove.mNewBr != j)) {
        }
        if (eventContextRemove == null) {
            return;
        }
        TTVideoEngineLog.d(TAG, "abrSwitchEnd");
        eventContextRemove.mSwitch2new = (int) this.mEventBase.mDataSource.getLogValueLong(106);
        eventContextRemove.mDelayTime = this.mEventBase.mDataSource.getLogValueLong(107);
        eventContextRemove.mCostTime = System.currentTimeMillis() - eventContextRemove.mEventTime;
        sendAbrSwitchEvent(eventContextRemove);
    }

    public void abrSwitchStart(long j, long j9) {
        TTVideoEngineLog.d(TAG, "abrSwitchStart");
        EventContext eventContext = new EventContext();
        eventContext.mEventTime = System.currentTimeMillis();
        eventContext.mAbrV = this.mEventBase.mDataSource.getLogValueStr(102);
        eventContext.mOldBr = j;
        eventContext.mNewBr = j9;
        eventContext.mMaxBufferLen = this.mEventBase.mDataSource.getLogValueInt(103);
        eventContext.mAudioBufferLen = this.mEventBase.mDataSource.getLogValueLong(104);
        eventContext.mVideoBufferLen = this.mEventBase.mDataSource.getLogValueLong(105);
        eventContext.mReason = this.mEventBase.mDataSource.getLogValueInt(109);
        ISpeedPredictor iSpeedPredictor = StrategyCenter.sNetAbrSpeedPredictor;
        if (iSpeedPredictor != null) {
            eventContext.mSpeed = iSpeedPredictor.getPredictSpeed(0);
        }
        this.mEventContexts.add(eventContext);
    }

    public void reset() {
        this.mEventContexts.clear();
    }

    public void sendAbrSwitchEvent(EventContext eventContext) {
        this.mEventBase.updateVideoInfo(null);
        VideoEventBase videoEventBase = this.mEventBase;
        EngineThreadPool.addExecuteTask(new AsyncGetLogDataRunnable(videoEventBase.mContext, this, videoEventBase, eventContext));
    }
}
