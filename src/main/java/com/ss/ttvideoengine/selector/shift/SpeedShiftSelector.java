package com.ss.ttvideoengine.selector.shift;

import Z1.a;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.Nullable;
import com.mbridge.msdk.video.bt.component.e;
import com.ss.ttvideoengine.model.IVideoInfo;
import com.ss.ttvideoengine.selector.SelectedInfo;
import com.ss.ttvideoengine.selector.Selector;
import com.ss.ttvideoengine.utils.Error;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class SpeedShiftSelector implements Selector {
    public static final int PARAMS_NETWORK_SPEED = 1;
    protected IAutoBitrateSet autoBitrateSet;
    protected List<? extends IBandwidthSet> bandwidthSets;
    protected final IGearConfig gearConfig;
    protected List<? extends IGearSet> gearSets;
    private Shift[] mShifts;

    public static class Params {
        private double mSpeed;

        public Map<Integer, Object> build() {
            HashMap map = new HashMap();
            map.put(1, Double.valueOf(this.mSpeed));
            return map;
        }

        public Params speed(double d9) {
            this.mSpeed = d9;
            return this;
        }
    }

    public SpeedShiftSelector(SpeedShiftConfig speedShiftConfig) {
        if (speedShiftConfig != null) {
            this.gearConfig = speedShiftConfig.getIGearConfig();
            this.gearSets = speedShiftConfig.getIGearSets();
            this.bandwidthSets = speedShiftConfig.getIBandwidthSets();
            this.autoBitrateSet = speedShiftConfig.getIAutoBitrateSet();
        } else {
            this.gearConfig = null;
        }
        initShifts(this.gearSets);
    }

    private BitrateInfo calculateBitrateInfoByAutoBitrateSet(double d9) {
        IAutoBitrateSet iAutoBitrateSet;
        if (d9 <= 0.0d || (iAutoBitrateSet = this.autoBitrateSet) == null) {
            return null;
        }
        return new BitrateInfo(Math.max(this.autoBitrateSet.getFourthParam() + (this.autoBitrateSet.getThirdParam() * d9) + (this.autoBitrateSet.getSecondParam() * d9 * d9) + (iAutoBitrateSet.getFirstParam() * d9 * d9 * d9), this.autoBitrateSet.getMinBitrate()), true);
    }

    private BitrateInfo calculateBitrateInfoByBandwidthSet(double d9) {
        List<? extends IBandwidthSet> list;
        IBandwidthSet next;
        if (d9 <= 0.0d || (list = this.bandwidthSets) == null || list.size() == 0) {
            return null;
        }
        Iterator<? extends IBandwidthSet> it = this.bandwidthSets.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (next != null && d9 <= next.getSpeed()) {
                break;
            }
        }
        if (next == null) {
            next = (IBandwidthSet) a.d(1, this.bandwidthSets);
        }
        if (next == null) {
            return null;
        }
        return new BitrateInfo(next.getBitrate(), true);
    }

    private BitrateInfo calculateBitrateInfoByGearSet(double d9) {
        Shift[] shiftArr;
        if (d9 > 0.0d && (shiftArr = this.mShifts) != null) {
            double d10 = Double.MAX_VALUE;
            Shift shift = null;
            for (Shift shift2 : shiftArr) {
                double dAbs = Math.abs(shift2.getMedianThreshold() - d9);
                if (dAbs < d10) {
                    shift = shift2;
                    d10 = dAbs;
                }
            }
            if (shift != null) {
                return new BitrateInfo(shift.mRate, false);
            }
        }
        return null;
    }

    @Nullable
    private <T extends IVideoInfo> T findBitRate(BitrateInfo bitrateInfo, List<T> list) throws BitrateNotMatchException {
        if (bitrateInfo == null) {
            if (this.gearConfig != null) {
                return (T) getDefaultBitrate(list);
            }
            throw new BitrateNotMatchException(6, "gear config is null");
        }
        List<T> listFilter = filter(list);
        if (listFilter == null || listFilter.isEmpty()) {
            throw new BitrateNotMatchException(5, "Intersection bitrate list is empty.");
        }
        return bitrateInfo.maxBitrate ? (T) findMaxBitrate(bitrateInfo.bitrate, listFilter) : (T) findNearestBitrate(bitrateInfo.bitrate, listFilter);
    }

    @Nullable
    private <T extends IVideoInfo> T findMaxBitrate(double d9, List<T> list) {
        T t10 = null;
        if (list != null) {
            for (T t11 : list) {
                if (t10 != null) {
                    if (t10.getValueInt(3) > d9) {
                        if (t11.getValueInt(3) < t10.getValueInt(3)) {
                        }
                    } else if (d9 < t11.getValueInt(3) || t11.getValueInt(3) < t10.getValueInt(3)) {
                    }
                }
                t10 = t11;
            }
        }
        return t10;
    }

    @Nullable
    private <T extends IVideoInfo> T findNearestBitrate(double d9, List<T> list) {
        T t10 = null;
        if (list != null) {
            for (T t11 : list) {
                if (t10 == null || Math.abs(((double) t11.getValueInt(3)) - d9) < Math.abs(((double) t10.getValueInt(3)) - d9)) {
                    t10 = t11;
                }
            }
        }
        return t10;
    }

    private void initShifts(List<? extends IGearSet> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        this.mShifts = new Shift[list.size()];
        for (int i7 = 0; i7 < list.size(); i7++) {
            IGearSet iGearSet = list.get(i7);
            this.mShifts[i7] = new Shift(iGearSet.getBitRate(), ((double) iGearSet.getNetworkLower()) * 8000.0d, 8000.0d * ((double) iGearSet.getNetworkUpper()));
        }
    }

    private SelectedInfo select(List<? extends IVideoInfo> list, Map<Integer, Object> map) throws BitrateNotMatchException {
        double dDoubleValue;
        Error error;
        Object obj;
        if (list == null || list.isEmpty()) {
            return new SelectedInfo(new Error(Error.Selector, Error.VideoInfoEmpty, "bitrate list is empty..."));
        }
        if (map == null || (obj = map.get(1)) == null) {
            dDoubleValue = -1.0d;
        } else {
            try {
                dDoubleValue = ((Double) obj).doubleValue();
            } catch (ClassCastException e2) {
                TTVideoEngineLog.e(Selector.TAG, e2.getMessage());
                dDoubleValue = -1.0d;
            }
        }
        BitrateInfo bitrateInfoCalculateBitrateInfoByAutoBitrateSet = this.autoBitrateSet != null ? calculateBitrateInfoByAutoBitrateSet(dDoubleValue) : this.bandwidthSets != null ? calculateBitrateInfoByBandwidthSet(dDoubleValue) : calculateBitrateInfoByGearSet(dDoubleValue);
        IVideoInfo iVideoInfoFindBitRate = null;
        try {
            error = null;
            iVideoInfoFindBitRate = findBitRate(bitrateInfoCalculateBitrateInfoByAutoBitrateSet, list);
        } catch (BitrateNotMatchException e10) {
            error = new Error(Error.Selector, Error.MissingSelectorConfig, e10.getMessage());
        }
        if (iVideoInfoFindBitRate == null) {
            iVideoInfoFindBitRate = list.get(0);
        }
        SelectedInfo selectedInfo = new SelectedInfo(iVideoInfoFindBitRate, error);
        if (bitrateInfoCalculateBitrateInfoByAutoBitrateSet != null) {
            selectedInfo.setDoubleValue(0, bitrateInfoCalculateBitrateInfoByAutoBitrateSet.bitrate);
        }
        return selectedInfo;
    }

    public <T extends IVideoInfo> List<T> filter(List<T> list) {
        ArrayList arrayList = new ArrayList();
        if (this.gearConfig != null && !list.isEmpty()) {
            Pair<Double, Double> bitrateInterval = this.gearConfig.getBitrateInterval();
            Set<String> gearGroup = this.gearConfig.getGearGroup();
            boolean z3 = bitrateInterval != null && this.gearConfig.getDefaultBitrate() > 0.0d;
            for (T t10 : list) {
                if (z3) {
                    double valueInt = t10.getValueInt(3);
                    if (valueInt >= ((Double) bitrateInterval.first).doubleValue() && valueInt <= ((Double) bitrateInterval.second).doubleValue()) {
                        arrayList.add(t10);
                    }
                } else if (gearGroup != null && gearGroup.contains(t10.getValueStr(7))) {
                    arrayList.add(t10);
                }
            }
            if (arrayList.isEmpty()) {
                if (z3) {
                    T t11 = null;
                    for (T t12 : list) {
                        if (t11 == null || Math.abs(((double) t12.getValueInt(3)) - this.gearConfig.getDefaultBitrate()) < Math.abs(((double) t11.getValueInt(3)) - this.gearConfig.getDefaultBitrate())) {
                            t11 = t12;
                        }
                    }
                    arrayList.add(t11);
                } else {
                    arrayList.add(list.get(0));
                }
            }
        }
        return arrayList;
    }

    public <T extends IVideoInfo> T getDefaultBitrate(List<T> list) throws BitrateNotMatchException {
        String defaultGearName = this.gearConfig.getDefaultGearName();
        double defaultBitrate = this.gearConfig.getDefaultBitrate();
        if (defaultBitrate <= 0.0d) {
            for (T t10 : list) {
                if (TextUtils.equals(t10.getValueStr(7), defaultGearName)) {
                    return t10;
                }
            }
            StringBuilder sbK = e.k("defaultGearName = ", defaultGearName, " bitrates = ");
            sbK.append(list.toString());
            throw new BitrateNotMatchException(4, sbK.toString());
        }
        T t11 = null;
        double d9 = Double.MAX_VALUE;
        for (T t12 : list) {
            double dAbs = Math.abs(((double) t12.getValueInt(3)) - defaultBitrate);
            if (d9 > dAbs) {
                t11 = t12;
                d9 = dAbs;
            }
        }
        return t11;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d8  */
    @Override // com.ss.ttvideoengine.selector.Selector
    @androidx.annotation.NonNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.ss.ttvideoengine.selector.SelectedInfo select(@androidx.annotation.Nullable com.ss.ttvideoengine.model.IVideoModel r16, @androidx.annotation.Nullable java.util.Map<java.lang.Integer, java.lang.Object> r17) {
        /*
            Method dump skipped, instruction units count: 261
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttvideoengine.selector.shift.SpeedShiftSelector.select(com.ss.ttvideoengine.model.IVideoModel, java.util.Map):com.ss.ttvideoengine.selector.SelectedInfo");
    }
}
