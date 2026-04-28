package com.bytedance.sdk.component.HFI.ZAy.ZAy.ZAy.ZAy;

import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;
import com.bytedance.sdk.component.HFI.ZAy.CjQ;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import m.AbstractC3879d;
import org.json.JSONObject;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes.dex */
public class qQ extends JXf {
    private com.bytedance.sdk.component.HFI.ZAy.pc.ed.ZAy JXf;
    protected List<String> ZAy;

    public qQ(Context context, com.bytedance.sdk.component.HFI.ZAy.pc.ed.ZAy zAy) {
        super(context);
        this.ZAy = new ArrayList();
        this.JXf = zAy;
        if (zAy == null) {
            this.JXf = com.bytedance.sdk.component.HFI.ZAy.pc.ed.ZAy.JXf();
        }
    }

    @Override // com.bytedance.sdk.component.HFI.ZAy.ZAy.ZAy.ZAy.JXf
    public long HFI() {
        return com.bytedance.sdk.component.HFI.ZAy.qQ.ZAy.ed();
    }

    public byte JXf() {
        return (byte) 2;
    }

    public byte ZAy() {
        return (byte) 1;
    }

    @Override // com.bytedance.sdk.component.HFI.ZAy.ZAy.ZAy.ZAy.JXf
    public String ed() {
        return CjQ.qQ().pc().pc();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0023 A[EXC_TOP_SPLITTER, PHI: r0 r1
  0x0023: PHI (r0v2 int) = (r0v0 int), (r0v6 int) binds: [B:10:0x0028, B:6:0x0021] A[DONT_GENERATE, DONT_INLINE]
  0x0023: PHI (r1v2 android.database.Cursor) = (r1v1 android.database.Cursor), (r1v4 android.database.Cursor) binds: [B:10:0x0028, B:6:0x0021] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int pc() {
        /*
            r9 = this;
            r0 = 0
            android.content.Context r1 = r9.ys()     // Catch: java.lang.Throwable -> L27
            java.lang.String r2 = r9.ed()     // Catch: java.lang.Throwable -> L27
            java.lang.String r3 = "count(1)"
            java.lang.String[] r3 = new java.lang.String[]{r3}     // Catch: java.lang.Throwable -> L27
            r7 = 0
            r8 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            android.database.Cursor r1 = com.bytedance.sdk.component.HFI.ZAy.ZAy.ZAy.JXf.ZAy(r1, r2, r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L27
            if (r1 == 0) goto L21
            r1.moveToFirst()     // Catch: java.lang.Throwable -> L28
            int r0 = r1.getInt(r0)     // Catch: java.lang.Throwable -> L28
        L21:
            if (r1 == 0) goto L2b
        L23:
            r1.close()     // Catch: java.lang.Exception -> L2b
            goto L2b
        L27:
            r1 = 0
        L28:
            if (r1 == 0) goto L2b
            goto L23
        L2b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.HFI.ZAy.ZAy.ZAy.ZAy.qQ.pc():int");
    }

    public static String JXf(String str) {
        return AbstractC4549a.g("CREATE TABLE IF NOT EXISTS ", str, " (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,value TEXT ,gen_time TEXT , retry INTEGER default 0 , encrypt INTEGER default 0)");
    }

    public List<com.bytedance.sdk.component.HFI.ZAy.pc.ZAy> ZAy(int i7, String str) {
        long jZAy = com.bytedance.sdk.component.HFI.ZAy.ed.ZAy.ZAy(i7, ys());
        if (jZAy <= 0) {
            jZAy = 1;
        } else if (jZAy > 100) {
            jZAy = 100;
        }
        ArrayList arrayList = new ArrayList();
        this.ZAy.clear();
        Cursor cursorZAy = com.bytedance.sdk.component.HFI.ZAy.ZAy.ZAy.JXf.ZAy(ys(), ed(), new String[]{"id", AppMeasurementSdk.ConditionalUserProperty.VALUE, "encrypt"}, null, null, null, null, str + " DESC limit " + jZAy);
        if (cursorZAy != null) {
            while (cursorZAy.moveToNext()) {
                try {
                    try {
                        String string = cursorZAy.getString(cursorZAy.getColumnIndex("id"));
                        String string2 = cursorZAy.getString(cursorZAy.getColumnIndex(AppMeasurementSdk.ConditionalUserProperty.VALUE));
                        if (cursorZAy.getInt(cursorZAy.getColumnIndex("encrypt")) == 1) {
                            string2 = CjQ.qQ().NJ().ZAy(string2);
                        }
                        if (TextUtils.isEmpty(string2)) {
                            this.ZAy.add(string);
                        } else {
                            if (arrayList.size() > 100) {
                                break;
                            }
                            com.bytedance.sdk.component.HFI.ZAy.pc.ZAy.ZAy zAy = new com.bytedance.sdk.component.HFI.ZAy.pc.ZAy.ZAy(string, new JSONObject(string2));
                            zAy.ed(JXf());
                            zAy.ZAy(ZAy());
                            arrayList.add(zAy);
                        }
                    } catch (Throwable unused) {
                    }
                } finally {
                    try {
                        cursorZAy.close();
                        if (!this.ZAy.isEmpty()) {
                            ZAy(this.ZAy);
                            this.ZAy.clear();
                        }
                    } catch (Exception unused2) {
                    }
                }
            }
        }
        return arrayList;
    }

    public List<com.bytedance.sdk.component.HFI.ZAy.pc.ZAy> ed(String str) {
        com.bytedance.sdk.component.HFI.ZAy.pc.ed.ZAy zAy = this.JXf;
        return zAy == null ? new ArrayList() : ZAy(zAy.ed(), str);
    }

    public void ed(List<com.bytedance.sdk.component.HFI.ZAy.pc.ZAy> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        LinkedList linkedList = new LinkedList();
        for (com.bytedance.sdk.component.HFI.ZAy.pc.ZAy zAy : list) {
            linkedList.add(zAy.JXf());
            com.bytedance.sdk.component.HFI.ZAy.JXf.ZAy.cMH(zAy);
        }
        ed();
        linkedList.size();
        com.bytedance.sdk.component.HFI.ZAy.ZAy.ZAy.JXf.ZAy(ys(), "DELETE FROM " + ed() + " WHERE " + ZAy("id", linkedList, 1000, true));
        JXf(linkedList);
    }

    private void ed(int i7, long j) {
        com.bytedance.sdk.component.HFI.ZAy.ZAy.ZAy.JXf.ZAy(ys(), ed(), "gen_time <? AND retry >?", new String[]{String.valueOf(System.currentTimeMillis() - j), String.valueOf(i7)});
    }

    public void ZAy(List<String> list) {
        ed();
        list.size();
        com.bytedance.sdk.component.HFI.ZAy.ZAy.ZAy.JXf.ZAy(ys(), "DELETE FROM " + ed() + " WHERE " + ZAy("id", list, 1000, true));
        com.bytedance.sdk.component.HFI.ZAy.JXf.ed.ZAy(com.bytedance.sdk.component.HFI.ZAy.ed.pc.f18137pc.bkN(), list.size());
        JXf(list);
    }

    public void ZAy(int i7, long j) {
        ed(i7, j);
    }

    public boolean ZAy(int i7) {
        return this.JXf != null && pc() >= this.JXf.ZAy();
    }

    private static String ZAy(String str, List<?> list, int i7, boolean z3) {
        int i9;
        String str2 = z3 ? " IN " : " NOT IN ";
        String str3 = z3 ? " OR " : " AND ";
        int iMin = Math.min(i7, 1000);
        int size = list.size();
        if (size % iMin == 0) {
            i9 = size / iMin;
        } else {
            i9 = (size / iMin) + 1;
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < i9; i10++) {
            int i11 = i10 * iMin;
            String strZAy = ZAy(TextUtils.join("','", list.subList(i11, Math.min(i11 + iMin, size))), "");
            if (i10 != 0) {
                sb2.append(str3);
            }
            AbstractC3879d.w(sb2, str, str2, "('", strZAy);
            sb2.append("')");
        }
        return ZAy(sb2.toString(), AbstractC3879d.n(str, str2, "('')"));
    }

    private static String ZAy(String str, String str2) {
        return !TextUtils.isEmpty(str) ? str : str2;
    }
}
