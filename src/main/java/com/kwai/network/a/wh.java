package com.kwai.network.a;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwai.network.a.qj;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class wh {
    public final void a(@NonNull qj<?> qjVar) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        dl dlVar = (dl) ((yk) qjVar.f23119c.f23132h).a(dl.class);
        qjVar.h();
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        u8.a(qjVar, jCurrentTimeMillis2);
        u8.a("RENDER_LAYOUT_DURATION", dlVar, jCurrentTimeMillis2);
    }

    public final void b(@NonNull qj<?> qjVar) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        dl dlVar = (dl) ((yk) qjVar.f23119c.f23132h).a(dl.class);
        qjVar.i();
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        u8.a(qjVar, jCurrentTimeMillis2);
        u8.a("RENDER_LAYOUT_PARAMS_DURATION", dlVar, jCurrentTimeMillis2);
    }

    public final void c(@NonNull qj<?> qjVar) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        qj.b<T> bVar = qjVar.f23119c;
        nj njVar = bVar.f23131g.f22312c;
        dl dlVar = (dl) ((yk) bVar.f23132h).a(dl.class);
        int i7 = qjVar.f23119c.f23130f.f22092f;
        int iMin = njVar.f22859a;
        if (i7 > 0) {
            iMin = Math.min(i7, iMin);
        }
        int i9 = qjVar.f23119c.f23130f.f22091e;
        int iMin2 = njVar.f22860b;
        if (i9 > 0) {
            iMin2 = Math.min(i9, iMin2);
        }
        qjVar.a(iMin, iMin2);
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        u8.a(qjVar, jCurrentTimeMillis2);
        u8.a("RENDER_MEASURE_DURATION", dlVar, jCurrentTimeMillis2);
    }

    @Nullable
    public qj<?> a(@NonNull Context context, @NonNull wi wiVar, @NonNull nj njVar, @Nullable y2 y2Var, @NonNull Map<Integer, qj<?>> map) {
        return new ik().a(context, wiVar, njVar, y2Var, map);
    }

    @Nullable
    public View a(@NonNull Context context, @Nullable qj<?> qjVar) {
        u8.a(u8.a(qjVar), "解析数据，创建Render的View");
        if (qjVar == null) {
            u8.b((bl) null, "PB的数据转换Render的tree，解析失败");
            return null;
        }
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        dl dlVar = (dl) ((yk) qjVar.f23119c.f23132h).a(dl.class);
        long jCurrentTimeMillis = System.currentTimeMillis();
        qjVar.f();
        qjVar.g();
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        u8.a("RENDER_LOAD_ATTRIBUTES_LAYOUT_DURATION", dlVar, jCurrentTimeMillis2);
        u8.a(qjVar, jCurrentTimeMillis2);
        c(qjVar);
        a(qjVar);
        b(qjVar);
        long jCurrentTimeMillis3 = System.currentTimeMillis();
        dl dlVar2 = (dl) ((yk) qjVar.f23119c.f23132h).a(dl.class);
        qjVar.b(frameLayout);
        qjVar.a(frameLayout);
        qjVar.c(frameLayout);
        long jCurrentTimeMillis4 = System.currentTimeMillis() - jCurrentTimeMillis3;
        u8.a(qjVar, jCurrentTimeMillis4);
        u8.a("RENDER_DRAW_DURATION", dlVar2, jCurrentTimeMillis4);
        dl dlVar3 = (dl) ((yk) qjVar.f23119c.f23132h).a(dl.class);
        gl glVar = (gl) ((yk) qjVar.f23119c.f23132h).a(gl.class);
        u8.a("RENDER_TOTAL_DURATION", dlVar3, glVar != null ? glVar.a() : 0L);
        return frameLayout;
    }
}
