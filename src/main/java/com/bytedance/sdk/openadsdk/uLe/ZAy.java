package com.bytedance.sdk.openadsdk.uLe;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import com.bytedance.sdk.openadsdk.BusMonitorDependWrapper;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.ttvideoengine.ITTVideoEngineEventSource;
import com.ss.ttvideoengine.selector.strategy.GearStrategyConsts;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class ZAy {

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private static Context f18675pc;
    private static final long ys = System.currentTimeMillis();
    private Boolean JXf;
    private ed ZAy;
    private com.bytedance.sdk.openadsdk.uLe.JXf.ZAy ed;
    private int HFI = 0;
    private final ArrayList<pc> qQ = new ArrayList<>();
    private Runnable CjQ = new Runnable() { // from class: com.bytedance.sdk.openadsdk.uLe.ZAy.2
        @Override // java.lang.Runnable
        public void run() {
            ZAy zAy = ZAy.this;
            zAy.JXf = Boolean.valueOf(zAy.ZAy.isMonitorOpen());
            if (ZAy.this.JXf.booleanValue()) {
                ZAy zAy2 = ZAy.this;
                zAy2.ZAy(zAy2.qQ);
                ZAy.this.qQ.clear();
            }
        }
    };
    private Runnable JEb = new Runnable() { // from class: com.bytedance.sdk.openadsdk.uLe.ZAy.4
        @Override // java.lang.Runnable
        public void run() {
            String str;
            String str2;
            String str3;
            ArrayList arrayList;
            String str4 = "BusMonitorCenter";
            String str5 = "is_init";
            String str6 = "mediation";
            try {
                SQLiteDatabase sQLiteDatabaseEd = com.bytedance.sdk.openadsdk.uLe.ZAy.ZAy.ed();
                if (sQLiteDatabaseEd == null) {
                    return;
                }
                String[] strArr = {"_id", TextureRenderKeys.KEY_IS_BMF_VQSCORE_SDK_VERSION, "scene", "start_count", "success_count", "fail_count", "rit", ITTVideoEngineEventSource.KEY_TAG, "label", CampaignEx.JSON_KEY_TIMESTAMP, "mediation", "is_init", GearStrategyConsts.EV_EXTRA_INFO};
                String[] strArr2 = {String.valueOf(ZAy.ys)};
                try {
                    int iMax = Math.max(10, ZAy.this.ZAy.getOnceLogCount());
                    int i7 = iMax > 100 ? 10 : iMax;
                    Cursor cursorQuery = sQLiteDatabaseEd.query("monitor_table", strArr, "timestamp <= ?", strArr2, null, null, null, String.valueOf(i7));
                    if (cursorQuery != null) {
                        ArrayList arrayList2 = new ArrayList();
                        int i9 = i7;
                        ArrayList arrayList3 = new ArrayList();
                        while (cursorQuery.moveToNext()) {
                            str = str4;
                            try {
                                com.bytedance.sdk.openadsdk.uLe.ed.ZAy zAy = new com.bytedance.sdk.openadsdk.uLe.ed.ZAy();
                                if (cursorQuery.getColumnIndex("_id") >= 0) {
                                    arrayList = arrayList2;
                                    str2 = str5;
                                    str3 = str6;
                                    long j = cursorQuery.getLong(cursorQuery.getColumnIndex("_id"));
                                    zAy.ZAy(j);
                                    arrayList3.add(String.valueOf(j));
                                } else {
                                    str2 = str5;
                                    str3 = str6;
                                    arrayList = arrayList2;
                                }
                                if (cursorQuery.getColumnIndex(TextureRenderKeys.KEY_IS_BMF_VQSCORE_SDK_VERSION) >= 0) {
                                    zAy.ZAy(cursorQuery.getString(cursorQuery.getColumnIndex(TextureRenderKeys.KEY_IS_BMF_VQSCORE_SDK_VERSION)));
                                }
                                if (cursorQuery.getColumnIndex("scene") >= 0) {
                                    zAy.ed(cursorQuery.getString(cursorQuery.getColumnIndex("scene")));
                                }
                                if (cursorQuery.getColumnIndex("start_count") >= 0) {
                                    zAy.ZAy(cursorQuery.getInt(cursorQuery.getColumnIndex("start_count")));
                                }
                                if (cursorQuery.getColumnIndex("success_count") >= 0) {
                                    zAy.ed(cursorQuery.getInt(cursorQuery.getColumnIndex("success_count")));
                                }
                                if (cursorQuery.getColumnIndex("fail_count") >= 0) {
                                    zAy.JXf(cursorQuery.getInt(cursorQuery.getColumnIndex("fail_count")));
                                }
                                if (cursorQuery.getColumnIndex("rit") >= 0) {
                                    zAy.JXf(cursorQuery.getString(cursorQuery.getColumnIndex("rit")));
                                }
                                if (cursorQuery.getColumnIndex(ITTVideoEngineEventSource.KEY_TAG) >= 0) {
                                    zAy.pc(cursorQuery.getString(cursorQuery.getColumnIndex(ITTVideoEngineEventSource.KEY_TAG)));
                                }
                                if (cursorQuery.getColumnIndex("label") >= 0) {
                                    zAy.ys(cursorQuery.getString(cursorQuery.getColumnIndex("label")));
                                }
                                String str7 = str3;
                                if (cursorQuery.getColumnIndex(str7) >= 0) {
                                    zAy.HFI(cursorQuery.getString(cursorQuery.getColumnIndex(str7)));
                                }
                                String str8 = str2;
                                if (cursorQuery.getColumnIndex(str8) >= 0) {
                                    zAy.pc(cursorQuery.getInt(cursorQuery.getColumnIndex(str8)));
                                }
                                if (cursorQuery.getColumnIndex(GearStrategyConsts.EV_EXTRA_INFO) >= 0) {
                                    zAy.qQ(cursorQuery.getString(cursorQuery.getColumnIndex(GearStrategyConsts.EV_EXTRA_INFO)));
                                }
                                arrayList2 = arrayList;
                                arrayList2.add(zAy);
                                str4 = str;
                                str6 = str7;
                                str5 = str8;
                            } catch (Throwable th) {
                                th = th;
                                str4 = str;
                            }
                        }
                        str = str4;
                        cursorQuery.close();
                        str4 = str;
                        Log.i(str4, "exec upload ...");
                        if (!arrayList2.isEmpty()) {
                            try {
                                ZAy.this.ZAy.onMonitorUpload(arrayList2);
                                SQLiteDatabase sQLiteDatabaseZAy = com.bytedance.sdk.openadsdk.uLe.ZAy.ZAy.ZAy();
                                if (sQLiteDatabaseZAy != null && sQLiteDatabaseZAy.isOpen()) {
                                    StringBuilder sb2 = new StringBuilder();
                                    sb2.append("_id IN (");
                                    for (int i10 = 0; i10 < arrayList3.size(); i10++) {
                                        sb2.append("?");
                                        if (i10 < arrayList3.size() - 1) {
                                            sb2.append(",");
                                        }
                                    }
                                    sb2.append(")");
                                    sQLiteDatabaseZAy.delete("monitor_table", sb2.toString(), (String[]) arrayList3.toArray(new String[0]));
                                    if (ZAy.this.ed != null) {
                                        ZAy.this.ed.ZAy(ZAy.ys);
                                    }
                                }
                                if (arrayList2.size() < i9 || ZAy.this.HFI > 1000) {
                                    return;
                                }
                                ZAy.this.ZAy(false);
                                return;
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        }
                    }
                    return;
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Throwable th4) {
                th = th4;
            }
            Log.e(str4, th.getMessage());
        }
    };

    private ZAy(ed edVar) {
        try {
            this.ZAy = new BusMonitorDependWrapper(edVar);
            this.ed = new com.bytedance.sdk.openadsdk.uLe.JXf.ZAy(edVar.getContext());
            f18675pc = edVar.getContext();
        } catch (Throwable th) {
            Log.e("BusMonitorCenter", th.getMessage());
        }
    }

    public static /* synthetic */ int pc(ZAy zAy) {
        int i7 = zAy.HFI;
        zAy.HFI = i7 + 1;
        return i7;
    }

    private boolean JXf() {
        if (this.JXf == null) {
            ed edVar = this.ZAy;
            if (edVar == null || edVar.getContext() == null || this.ZAy.getHandler() == null) {
                return false;
            }
        } else {
            ed edVar2 = this.ZAy;
            if (edVar2 == null || edVar2.getContext() == null || !this.ZAy.isMonitorOpen() || this.ZAy.getHandler() == null) {
                return false;
            }
        }
        return true;
    }

    public static ZAy ZAy(ed edVar) {
        return new ZAy(edVar);
    }

    public static Context ZAy() {
        Context context = f18675pc;
        return context != null ? context : BusMonitorDependWrapper.getReflectContext();
    }

    public void ZAy(final pc pcVar) {
        if (pcVar == null || !JXf()) {
            return;
        }
        this.ZAy.getHandler().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.uLe.ZAy.1
            @Override // java.lang.Runnable
            public void run() {
                ZAy zAy = ZAy.this;
                zAy.JXf = Boolean.valueOf(zAy.ZAy.isMonitorOpen());
                if (ZAy.this.JXf.booleanValue()) {
                    ZAy.this.qQ.add(pcVar);
                    if (ZAy.this.qQ.size() >= 10) {
                        ZAy zAy2 = ZAy.this;
                        zAy2.ZAy(zAy2.qQ);
                        ZAy.this.qQ.clear();
                    }
                }
            }
        });
        this.ZAy.getHandler().removeCallbacks(this.CjQ);
        this.ZAy.getHandler().postDelayed(this.CjQ, 5000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ZAy(List<pc> list) {
        com.bytedance.sdk.openadsdk.uLe.ed.ZAy zAyGeneratorModel;
        SQLiteDatabase sQLiteDatabase = null;
        try {
            if (list != null) {
                try {
                    if (!list.isEmpty()) {
                        SQLiteDatabase sQLiteDatabaseZAy = com.bytedance.sdk.openadsdk.uLe.ZAy.ZAy.ZAy();
                        if (sQLiteDatabaseZAy != null) {
                            try {
                                sQLiteDatabaseZAy.beginTransaction();
                                for (int i7 = 0; i7 < list.size(); i7++) {
                                    pc pcVar = list.get(i7);
                                    if (pcVar != null && (zAyGeneratorModel = pcVar.generatorModel()) != null) {
                                        Cursor cursorQuery = sQLiteDatabaseZAy.query("monitor_table", new String[]{"_id", TextureRenderKeys.KEY_IS_BMF_VQSCORE_SDK_VERSION, "scene", "start_count", "success_count", "fail_count", "rit", ITTVideoEngineEventSource.KEY_TAG, "label", CampaignEx.JSON_KEY_TIMESTAMP, "mediation", "is_init", GearStrategyConsts.EV_EXTRA_INFO}, new StringBuilder("sdk_version = ? AND scene = ? AND rit = ? AND tag = ? AND label = ? AND mediation = ? AND is_init = ? AND extra = ?").toString(), new String[]{zAyGeneratorModel.ed(), zAyGeneratorModel.JXf(), zAyGeneratorModel.qQ(), zAyGeneratorModel.CjQ(), zAyGeneratorModel.JEb(), zAyGeneratorModel.par(), String.valueOf(zAyGeneratorModel.QgL()), zAyGeneratorModel.TH()}, null, null, null);
                                        if (cursorQuery != null) {
                                            if (cursorQuery.moveToNext()) {
                                                int columnIndex = cursorQuery.getColumnIndex("_id");
                                                if (columnIndex >= 0) {
                                                    zAyGeneratorModel.ZAy(cursorQuery.getLong(columnIndex));
                                                }
                                                int columnIndex2 = cursorQuery.getColumnIndex("start_count");
                                                if (columnIndex2 >= 0) {
                                                    zAyGeneratorModel.ZAy(cursorQuery.getInt(columnIndex2) + zAyGeneratorModel.pc());
                                                }
                                                int columnIndex3 = cursorQuery.getColumnIndex("success_count");
                                                if (columnIndex3 >= 0) {
                                                    zAyGeneratorModel.ed(cursorQuery.getInt(columnIndex3) + zAyGeneratorModel.ys());
                                                }
                                                int columnIndex4 = cursorQuery.getColumnIndex("fail_count");
                                                if (columnIndex4 >= 0) {
                                                    zAyGeneratorModel.JXf(cursorQuery.getInt(columnIndex4) + zAyGeneratorModel.HFI());
                                                }
                                                int columnIndex5 = cursorQuery.getColumnIndex(CampaignEx.JSON_KEY_TIMESTAMP);
                                                if (columnIndex5 >= 0) {
                                                    zAyGeneratorModel.ed(Math.min(cursorQuery.getLong(columnIndex5), zAyGeneratorModel.cMH()));
                                                }
                                            }
                                            cursorQuery.close();
                                        }
                                        ContentValues contentValues = new ContentValues();
                                        if (zAyGeneratorModel.ZAy() > 0) {
                                            contentValues.put("_id", Long.valueOf(zAyGeneratorModel.ZAy()));
                                        }
                                        contentValues.put(TextureRenderKeys.KEY_IS_BMF_VQSCORE_SDK_VERSION, zAyGeneratorModel.ed());
                                        contentValues.put("scene", zAyGeneratorModel.JXf());
                                        contentValues.put("start_count", Integer.valueOf(zAyGeneratorModel.pc()));
                                        contentValues.put("success_count", Integer.valueOf(zAyGeneratorModel.ys()));
                                        contentValues.put("fail_count", Integer.valueOf(zAyGeneratorModel.HFI()));
                                        contentValues.put("rit", zAyGeneratorModel.qQ());
                                        contentValues.put(ITTVideoEngineEventSource.KEY_TAG, zAyGeneratorModel.CjQ());
                                        contentValues.put("label", zAyGeneratorModel.JEb());
                                        contentValues.put(CampaignEx.JSON_KEY_TIMESTAMP, Long.valueOf(zAyGeneratorModel.cMH()));
                                        contentValues.put("mediation", zAyGeneratorModel.par());
                                        contentValues.put("is_init", Integer.valueOf(zAyGeneratorModel.QgL()));
                                        contentValues.put(GearStrategyConsts.EV_EXTRA_INFO, zAyGeneratorModel.TH());
                                        sQLiteDatabaseZAy.insertWithOnConflict("monitor_table", null, contentValues, 5);
                                    }
                                }
                                Log.i("BusMonitorCenter", "exec save size = " + list.size());
                                sQLiteDatabaseZAy.setTransactionSuccessful();
                            } catch (Throwable th) {
                                th = th;
                                sQLiteDatabase = sQLiteDatabaseZAy;
                                try {
                                    Log.e("BusMonitorCenter", th.getMessage());
                                    if (sQLiteDatabase != null) {
                                        sQLiteDatabase.endTransaction();
                                        return;
                                    }
                                    return;
                                } finally {
                                }
                            }
                        }
                        sQLiteDatabase = sQLiteDatabaseZAy;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
            if (sQLiteDatabase != null) {
                sQLiteDatabase.endTransaction();
            }
        } catch (Throwable th3) {
            Log.e("BusMonitorCenter", th3.getMessage());
        }
    }

    public void ZAy(final boolean z3) {
        ed edVar = this.ZAy;
        if (edVar == null || edVar.getHandler() == null || this.ZAy.getContext() == null || this.ed == null || !this.ZAy.isMonitorOpen()) {
            return;
        }
        this.ZAy.getHandler().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.uLe.ZAy.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    ZAy.pc(ZAy.this);
                    if (z3) {
                        long jZAy = ZAy.this.ed.ZAy();
                        if (jZAy == 0) {
                            ZAy.this.ed.ZAy(System.currentTimeMillis());
                            return;
                        } else if (ZAy.ys - jZAy < ZAy.this.ZAy.getUploadIntervalTime()) {
                            return;
                        }
                    }
                    if (ZAy.this.ZAy.getHandler() != null) {
                        ZAy.this.ZAy.getHandler().post(ZAy.this.JEb);
                    }
                } catch (Throwable th) {
                    Log.e("BusMonitorCenter", th.getMessage());
                }
            }
        }, Math.max(this.ZAy.getOnceLogInterval(), 10000));
    }
}
