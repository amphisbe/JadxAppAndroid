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
public class ZAy extends JXf {
    private final Context JXf;
    protected List<String> ZAy;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private com.bytedance.sdk.component.HFI.ZAy.pc.ed.ZAy f18130pc;

    public ZAy(Context context, com.bytedance.sdk.component.HFI.ZAy.pc.ed.ZAy zAy) {
        super(context);
        this.ZAy = new ArrayList();
        this.JXf = context;
        this.f18130pc = zAy;
        if (zAy == null) {
            this.f18130pc = com.bytedance.sdk.component.HFI.ZAy.pc.ed.ZAy.JXf();
        }
    }

    public byte JXf() {
        return (byte) 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0027 A[EXC_TOP_SPLITTER, PHI: r0 r1
  0x0027: PHI (r0v3 android.database.Cursor) = (r0v2 android.database.Cursor), (r0v4 android.database.Cursor) binds: [B:15:0x0031, B:9:0x0025] A[DONT_GENERATE, DONT_INLINE]
  0x0027: PHI (r1v3 int) = (r1v0 int), (r1v5 int) binds: [B:15:0x0031, B:9:0x0025] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int ZAy() {
        /*
            r10 = this;
            r0 = 0
            r1 = 0
            android.content.Context r2 = r10.ys()     // Catch: java.lang.Throwable -> L23 java.lang.Exception -> L31
            java.lang.String r3 = r10.ed()     // Catch: java.lang.Throwable -> L23 java.lang.Exception -> L31
            java.lang.String r4 = "count(1)"
            java.lang.String[] r4 = new java.lang.String[]{r4}     // Catch: java.lang.Throwable -> L23 java.lang.Exception -> L31
            r8 = 0
            r9 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            android.database.Cursor r0 = com.bytedance.sdk.component.HFI.ZAy.ZAy.ZAy.JXf.ZAy(r2, r3, r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L23 java.lang.Exception -> L31
            if (r0 == 0) goto L25
            r0.moveToFirst()     // Catch: java.lang.Throwable -> L23 java.lang.Exception -> L31
            int r1 = r0.getInt(r1)     // Catch: java.lang.Throwable -> L23 java.lang.Exception -> L31
            goto L25
        L23:
            r1 = move-exception
            goto L2b
        L25:
            if (r0 == 0) goto L34
        L27:
            r0.close()     // Catch: java.lang.Exception -> L34
            goto L34
        L2b:
            if (r0 == 0) goto L30
            r0.close()     // Catch: java.lang.Exception -> L30
        L30:
            throw r1
        L31:
            if (r0 == 0) goto L34
            goto L27
        L34:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.HFI.ZAy.ZAy.ZAy.ZAy.ZAy.ZAy():int");
    }

    @Override // com.bytedance.sdk.component.HFI.ZAy.ZAy.ZAy.ZAy.JXf
    public String ed() {
        com.bytedance.sdk.component.HFI.ZAy.ZAy.ys ysVarPc = CjQ.qQ().pc();
        if (ysVarPc != null) {
            return ysVarPc.ed();
        }
        return null;
    }

    public byte pc() {
        return (byte) 0;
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

    public List<com.bytedance.sdk.component.HFI.ZAy.pc.ZAy> ZAy(int i7, String str) {
        String str2;
        String[] strArr;
        byte b8;
        String str3;
        Cursor cursorZAy;
        long jZAy = com.bytedance.sdk.component.HFI.ZAy.ed.ZAy.ZAy(i7, ys());
        ed();
        if (jZAy <= 0) {
            jZAy = 1;
        } else if (jZAy > 100) {
            jZAy = 100;
        }
        String str4 = str + " DESC limit " + jZAy;
        ArrayList arrayList = new ArrayList();
        this.ZAy.clear();
        long jULe = CjQ.qQ().uLe();
        if (jULe > 0) {
            strArr = new String[]{String.valueOf(System.currentTimeMillis() - jULe)};
            str2 = "gen_time>?";
        } else {
            str2 = null;
            strArr = null;
        }
        if (com.bytedance.sdk.component.HFI.ZAy.JXf.ZAy.pc() && pc() == 3) {
            b8 = 3;
            str3 = "id";
            cursorZAy = com.bytedance.sdk.component.HFI.ZAy.ZAy.ZAy.JXf.ZAy(ys(), ed(), new String[]{"id", AppMeasurementSdk.ConditionalUserProperty.VALUE, "encrypt", "channel"}, str2, strArr, null, null, str4);
        } else {
            b8 = 3;
            str3 = "id";
            cursorZAy = com.bytedance.sdk.component.HFI.ZAy.ZAy.ZAy.JXf.ZAy(ys(), ed(), new String[]{str3, AppMeasurementSdk.ConditionalUserProperty.VALUE, "encrypt"}, str2, strArr, null, null, str4);
        }
        Cursor cursor = cursorZAy;
        if (cursor != null) {
            try {
                com.bytedance.sdk.component.HFI.ZAy.ys ysVarNJ = CjQ.qQ().NJ();
                while (cursor.moveToNext()) {
                    try {
                        String string = cursor.getString(cursor.getColumnIndex(str3));
                        String string2 = cursor.getString(cursor.getColumnIndex(AppMeasurementSdk.ConditionalUserProperty.VALUE));
                        int i9 = cursor.getInt(cursor.getColumnIndex("encrypt"));
                        int i10 = (com.bytedance.sdk.component.HFI.ZAy.JXf.ZAy.pc() && pc() == b8) ? cursor.getInt(cursor.getColumnIndex("channel")) : 0;
                        if (i9 == 1) {
                            try {
                                string2 = ysVarNJ.ZAy(string2);
                            } catch (Throwable th) {
                                th = th;
                                th.getMessage();
                            }
                        }
                        if (TextUtils.isEmpty(string2)) {
                            this.ZAy.add(string);
                        } else {
                            if (arrayList.size() > 100) {
                                break;
                            }
                            JSONObject jSONObject = new JSONObject(string2);
                            com.bytedance.sdk.component.HFI.ZAy.pc.ZAy.ZAy zAy = new com.bytedance.sdk.component.HFI.ZAy.pc.ZAy.ZAy(string, jSONObject);
                            zAy.ZAy(pc());
                            zAy.ed(JXf());
                            if (com.bytedance.sdk.component.HFI.ZAy.JXf.ZAy.pc() && pc() == b8) {
                                zAy.ZAy(i10);
                            }
                            com.bytedance.sdk.component.HFI.ZAy.JXf.ZAy.ZAy(jSONObject, zAy);
                            arrayList.add(zAy);
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
            } finally {
                try {
                    cursor.close();
                    if (!this.ZAy.isEmpty()) {
                        ZAy(this.ZAy);
                        this.ZAy.clear();
                    }
                } catch (Exception unused) {
                }
            }
        }
        ed();
        arrayList.size();
        return arrayList;
    }

    private void ed(int i7, long j) {
        if (j > 0 || i7 > 0) {
            com.bytedance.sdk.component.HFI.ZAy.ZAy.ZAy.JXf.ZAy(ys(), ed(), "gen_time <? OR retry >?", new String[]{String.valueOf(System.currentTimeMillis() - j), String.valueOf(i7)});
            ed();
        }
    }

    public static String ed(String str) {
        return AbstractC4549a.g("CREATE TABLE IF NOT EXISTS ", str, " (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,value TEXT ,gen_time TEXT , retry INTEGER default 0 , encrypt INTEGER default 0)");
    }

    public List<com.bytedance.sdk.component.HFI.ZAy.pc.ZAy> ZAy(String str) {
        com.bytedance.sdk.component.HFI.ZAy.pc.ed.ZAy zAy = this.f18130pc;
        if (zAy == null) {
            return new ArrayList();
        }
        return ZAy(zAy.ed(), str);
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
        if (this.f18130pc == null) {
            return false;
        }
        int iZAy = ZAy();
        int iZAy2 = this.f18130pc.ZAy();
        ed();
        return (com.bytedance.sdk.component.HFI.ZAy.JXf.ZAy.JXf() && (i7 == 1 || i7 == 2)) ? iZAy > 0 : iZAy >= iZAy2;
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
