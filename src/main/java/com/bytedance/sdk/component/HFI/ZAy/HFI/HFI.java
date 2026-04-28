package com.bytedance.sdk.component.HFI.ZAy.HFI;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import com.ss.ttvideoengine.selector.strategy.GearStrategy;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class HFI implements ys {
    private Context ZAy;

    public HFI(Context context) {
        this.ZAy = context;
    }

    @Override // com.bytedance.sdk.component.HFI.ZAy.HFI.ys
    public void JXf(pc pcVar) {
        com.bytedance.sdk.component.HFI.ZAy.ZAy.ZAy.JXf.ZAy(this.ZAy, "trackurl", "id=?", new String[]{pcVar.ZAy()});
    }

    @Override // com.bytedance.sdk.component.HFI.ZAy.HFI.ys
    public List<pc> ZAy() {
        LinkedList linkedList = new LinkedList();
        Cursor cursorZAy = com.bytedance.sdk.component.HFI.ZAy.ZAy.ZAy.JXf.ZAy(this.ZAy, "trackurl", null, null, null, null, null, null);
        if (cursorZAy != null) {
            while (cursorZAy.moveToNext()) {
                try {
                    try {
                        String string = cursorZAy.getString(cursorZAy.getColumnIndex("id"));
                        String string2 = cursorZAy.getString(cursorZAy.getColumnIndex("url"));
                        boolean z3 = cursorZAy.getInt(cursorZAy.getColumnIndex("replaceholder")) > 0;
                        int i7 = cursorZAy.getInt(cursorZAy.getColumnIndex("retry"));
                        int i9 = cursorZAy.getInt(cursorZAy.getColumnIndex(TTVideoEngineInterface.PLAY_API_KEY_URLTYPE));
                        String string3 = cursorZAy.getString(cursorZAy.getColumnIndex("ad_id"));
                        String string4 = cursorZAy.getString(cursorZAy.getColumnIndex(GearStrategy.GEAR_STRATEGY_KEY_ERROR_CODE));
                        String string5 = cursorZAy.getString(cursorZAy.getColumnIndex("error_msg"));
                        pc pcVar = new pc(string, string2, z3, i9, string3);
                        pcVar.ZAy(i7);
                        if (!TextUtils.isEmpty(string4)) {
                            pcVar.ZAy(string4);
                        }
                        if (!TextUtils.isEmpty(string5)) {
                            pcVar.ed(string5);
                        }
                        linkedList.add(pcVar);
                    } finally {
                        cursorZAy.close();
                    }
                } catch (Throwable unused) {
                }
            }
        }
        return linkedList;
    }

    @Override // com.bytedance.sdk.component.HFI.ZAy.HFI.ys
    public void ed(pc pcVar) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", pcVar.ZAy());
        contentValues.put("url", pcVar.ed());
        contentValues.put("replaceholder", Integer.valueOf(pcVar.JXf() ? 1 : 0));
        contentValues.put("retry", Integer.valueOf(pcVar.pc()));
        contentValues.put(GearStrategy.GEAR_STRATEGY_KEY_ERROR_CODE, pcVar.qQ());
        contentValues.put("error_msg", pcVar.JEb());
        contentValues.put(TTVideoEngineInterface.PLAY_API_KEY_URLTYPE, Integer.valueOf(pcVar.ys()));
        contentValues.put("ad_id", pcVar.HFI());
        com.bytedance.sdk.component.HFI.ZAy.ZAy.ZAy.JXf.ZAy(this.ZAy, "trackurl", contentValues, "id=?", new String[]{pcVar.ZAy()});
    }

    public static String ed() {
        return "CREATE TABLE IF NOT EXISTS trackurl (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,url TEXT ,replaceholder INTEGER default 0, retry INTEGER default 0)";
    }

    @Override // com.bytedance.sdk.component.HFI.ZAy.HFI.ys
    public pc ZAy(String str) {
        Cursor cursorZAy = com.bytedance.sdk.component.HFI.ZAy.ZAy.ZAy.JXf.ZAy(this.ZAy, "trackurl", null, "id=?", new String[]{str}, null, null, null);
        if (cursorZAy != null && cursorZAy.moveToFirst()) {
            try {
                String string = cursorZAy.getString(cursorZAy.getColumnIndex("id"));
                String string2 = cursorZAy.getString(cursorZAy.getColumnIndex("url"));
                boolean z3 = cursorZAy.getInt(cursorZAy.getColumnIndex("replaceholder")) > 0;
                int i7 = cursorZAy.getInt(cursorZAy.getColumnIndex("retry"));
                int i9 = cursorZAy.getInt(cursorZAy.getColumnIndex(TTVideoEngineInterface.PLAY_API_KEY_URLTYPE));
                String string3 = cursorZAy.getString(cursorZAy.getColumnIndex("ad_id"));
                String string4 = cursorZAy.getString(cursorZAy.getColumnIndex(GearStrategy.GEAR_STRATEGY_KEY_ERROR_CODE));
                String string5 = cursorZAy.getString(cursorZAy.getColumnIndex("error_msg"));
                pc pcVar = new pc(string, string2, z3, i9, string3);
                pcVar.ZAy(i7);
                if (!TextUtils.isEmpty(string4)) {
                    pcVar.ZAy(string4);
                }
                if (!TextUtils.isEmpty(string5)) {
                    pcVar.ed(string5);
                }
                return pcVar;
            } catch (Throwable th) {
                try {
                    th.getMessage();
                    cursorZAy.close();
                    cursorZAy = null;
                } finally {
                    cursorZAy.close();
                }
            }
        }
        if (cursorZAy != null) {
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.HFI.ZAy.HFI.ys
    public void ZAy(pc pcVar) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", pcVar.ZAy());
        contentValues.put("url", pcVar.ed());
        contentValues.put("replaceholder", Integer.valueOf(pcVar.JXf() ? 1 : 0));
        contentValues.put("retry", Integer.valueOf(pcVar.pc()));
        contentValues.put(TTVideoEngineInterface.PLAY_API_KEY_URLTYPE, Integer.valueOf(pcVar.ys()));
        contentValues.put("ad_id", pcVar.HFI());
        contentValues.put(GearStrategy.GEAR_STRATEGY_KEY_ERROR_CODE, pcVar.qQ());
        contentValues.put("error_msg", pcVar.JEb());
        com.bytedance.sdk.component.HFI.ZAy.ZAy.ZAy.JXf.ZAy(this.ZAy, "trackurl", contentValues);
    }
}
