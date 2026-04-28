package com.bytedance.bdtracker;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.bytedance.applog.InitConfig;
import com.bytedance.applog.event.EventPolicy;
import com.bytedance.applog.event.IEventHandler;
import com.bytedance.applog.log.LogUtils;
import com.bytedance.bdtracker.l0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class y3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e0 f18077a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final x3 f18078b;

    public y3(e0 e0Var, x3 x3Var) {
        this.f18077a = e0Var;
        this.f18078b = x3Var;
    }

    public final EventPolicy a(IEventHandler iEventHandler, int i7, String str, t3 t3Var, JSONObject jSONObject) {
        t3Var.h();
        String strE = t3Var.e();
        JSONObject jSONObject2 = new JSONObject();
        if (!TextUtils.isEmpty(strE)) {
            try {
                jSONObject2 = new JSONObject(strE);
            } catch (Throwable unused) {
                this.f18077a.f17524d.f17455D.error(5, "Param:[{}] is not a json string", strE);
            }
        }
        if (jSONObject != null) {
            l0.b.b(jSONObject, jSONObject2);
        }
        EventPolicy eventPolicyOnReceive = iEventHandler.onReceive(i7, str, jSONObject2);
        t3Var.f17974o = jSONObject2;
        return eventPolicyOnReceive;
    }

    public void b(List<t3> list) {
        SQLiteDatabase writableDatabase;
        InitConfig initConfig;
        if (list == null || list.isEmpty()) {
            return;
        }
        q1 q1Var = this.f18077a.f17525e;
        if (q1Var == null || (initConfig = q1Var.f17881c) == null || initConfig.isTrackEventEnabled()) {
            ArrayList<b4> arrayList = new ArrayList(4);
            ArrayList<d4> arrayList2 = new ArrayList(4);
            ArrayList arrayList3 = new ArrayList(4);
            IEventHandler iEventHandler = this.f18077a.f17524d.f17454C;
            SQLiteDatabase sQLiteDatabase = null;
            try {
                writableDatabase = this.f18078b.getWritableDatabase();
            } catch (Throwable th) {
                th = th;
            }
            try {
                writableDatabase.beginTransaction();
                ContentValues contentValuesA = null;
                for (t3 t3Var : list) {
                    if (!a(iEventHandler, t3Var)) {
                        e0 e0Var = this.f18077a;
                        l2.a(e0Var.f17535q, 2L, e0Var.d(), 1005);
                        l0.b.a(writableDatabase);
                        return;
                    }
                    if (TextUtils.isEmpty(t3Var.f17972m)) {
                        t3Var.f17972m = this.f18077a.f17524d.f17470m;
                    }
                    t3.a(t3Var, this.f18077a.f17529i.n());
                    this.f18077a.f17519E.a(t3Var);
                    String strF = t3Var.f();
                    contentValuesA = t3Var.a(contentValuesA);
                    t3Var.f17963b = writableDatabase.insert(strF, null, contentValuesA);
                    if ("eventv3".equals(t3Var.f())) {
                        arrayList3.add(t3Var);
                    } else if (t3Var instanceof b4) {
                        arrayList.add((b4) t3Var);
                    } else if (t3Var instanceof d4) {
                        arrayList2.add((d4) t3Var);
                    }
                    LogUtils.sendObject("event_save_db", t3Var);
                }
                writableDatabase.setTransactionSuccessful();
                e0 e0Var2 = this.f18077a;
                i2 i2Var = e0Var2.f17535q;
                String strD = e0Var2.d();
                int size = list.size();
                if (i2Var != null) {
                    ((n2) i2Var).a(new s2(size));
                }
                if (i2Var != null) {
                    if (strD == null) {
                        strD = "";
                    }
                    ((n2) i2Var).a(new u2(1L, strD, 1L));
                }
            } catch (Throwable th2) {
                th = th2;
                sQLiteDatabase = writableDatabase;
                try {
                    this.f18077a.f17524d.f17455D.debug(5, "Insert to table failed", th);
                    if (list.size() > 0 && !(list.get(0) instanceof h4)) {
                        l2.a(this.f18077a.f17535q, th);
                    }
                    writableDatabase = sQLiteDatabase;
                } catch (Throwable th3) {
                    l0.b.a(sQLiteDatabase);
                    throw th3;
                }
            }
            l0.b.a(writableDatabase);
            a(arrayList3);
            try {
                for (d4 d4Var : arrayList2) {
                    if (d4Var.f17500s == -1) {
                        this.f18077a.f17524d.f17462c.onPageEnter(d4Var.f17974o);
                    } else {
                        this.f18077a.f17524d.f17462c.onPageLeave(d4Var.f17974o);
                    }
                }
            } catch (Throwable th4) {
                this.f18077a.f17524d.f17455D.debug(5, "Notify event observer failed", th4);
            }
            try {
                for (b4 b4Var : arrayList) {
                    this.f18077a.f17524d.f17461b.onSessionStart(b4Var.f17963b, b4Var.f17966e);
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    this.f18077a.f17524d.f17462c.onLaunch(((b4) it.next()).f17974o);
                }
            } catch (Throwable th5) {
                this.f18077a.f17524d.f17455D.debug(5, "Notify session observer failed ", th5);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0069 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean a(com.bytedance.applog.event.IEventHandler r9, com.bytedance.bdtracker.t3 r10) {
        /*
            r8 = this;
            r0 = 1
            if (r9 == 0) goto L6b
            if (r10 == 0) goto L6b
            int r1 = r9.acceptType()
            boolean r2 = r10 instanceof com.bytedance.bdtracker.v3
            if (r2 == 0) goto L23
            r2 = 8
            boolean r1 = com.bytedance.applog.event.EventType.a(r1, r2)
            if (r1 == 0) goto L64
            org.json.JSONObject r7 = r10.f17974o
            r4 = 8
            java.lang.String r5 = "bav2b_click"
            r2 = r8
            r3 = r9
            r6 = r10
            com.bytedance.applog.event.EventPolicy r9 = r2.a(r3, r4, r5, r6, r7)
            goto L65
        L23:
            boolean r2 = r10 instanceof com.bytedance.bdtracker.a4
            if (r2 == 0) goto L34
            boolean r1 = com.bytedance.applog.event.EventType.a(r1, r0)
            if (r1 == 0) goto L64
            r1 = r10
            com.bytedance.bdtracker.a4 r1 = (com.bytedance.bdtracker.a4) r1
            java.lang.String r1 = r1.f17400u
            r4 = r0
            goto L5d
        L34:
            boolean r2 = r10 instanceof com.bytedance.bdtracker.d4
            if (r2 == 0) goto L4c
            r2 = 4
            boolean r1 = com.bytedance.applog.event.EventType.a(r1, r2)
            if (r1 == 0) goto L64
            org.json.JSONObject r7 = r10.f17974o
            r4 = 4
            java.lang.String r5 = "bav2b_page"
        L44:
            r2 = r8
            r3 = r9
            r6 = r10
            com.bytedance.applog.event.EventPolicy r9 = r2.a(r3, r4, r5, r6, r7)
            goto L65
        L4c:
            boolean r2 = r10 instanceof com.bytedance.bdtracker.e4
            if (r2 == 0) goto L64
            r2 = 2
            boolean r1 = com.bytedance.applog.event.EventType.a(r1, r2)
            if (r1 == 0) goto L64
            r1 = r10
            com.bytedance.bdtracker.e4 r1 = (com.bytedance.bdtracker.e4) r1
            java.lang.String r1 = r1.f17554t
            r4 = r2
        L5d:
            java.lang.String r5 = com.bytedance.bdtracker.l0.b.a(r1)
            org.json.JSONObject r7 = r10.f17974o
            goto L44
        L64:
            r9 = 0
        L65:
            com.bytedance.applog.event.EventPolicy r10 = com.bytedance.applog.event.EventPolicy.DENY
            if (r9 != r10) goto L6b
            r9 = 0
            return r9
        L6b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdtracker.y3.a(com.bytedance.applog.event.IEventHandler, com.bytedance.bdtracker.t3):boolean");
    }

    public void a(List<t3> list) {
        try {
            for (t3 t3Var : list) {
                if ("eventv3".equals(t3Var.f())) {
                    a4 a4Var = (a4) t3Var;
                    f1 f1Var = this.f18077a.f17524d.f17462c;
                    String str = a4Var.f17400u;
                    String str2 = a4Var.f17398s;
                    f1Var.onEventV3(str, str2 != null ? new JSONObject(str2) : null);
                }
            }
        } catch (Throwable th) {
            this.f18077a.f17524d.f17455D.debug(5, "Notify event observer failed", th);
        }
    }
}
