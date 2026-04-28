package com.kwai.network.a;

import android.content.Context;
import androidx.annotation.Nullable;
import com.kwai.network.framework.adCommon.constants.CleanablePaths;
import g8.EnumC3521a;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes3.dex */
@qs({EnumC3521a.f32384b})
public class lt extends ys {
    @Override // com.kwai.network.a.ys
    public int a() {
        return 1002005;
    }

    @Override // com.kwai.network.a.ys
    public String b() {
        return "RecoverTask";
    }

    @Override // com.kwai.network.a.ys
    public String a(@Nullable Throwable th) {
        StringBuilder sb2 = new StringBuilder("try to recover failed. t = ");
        sb2.append(th != null ? th.toString() : "");
        return sb2.toString();
    }

    public final void a(String str) {
        gc.d("init-RecoverTask", "clean path:" + str + " result:" + h7.a(str));
    }

    @Override // com.kwai.network.a.ys
    public void a(Context context) {
        gc.d("init-RecoverTask", "RecoverTask start");
        try {
            for (Field field : CleanablePaths.class.getDeclaredFields()) {
                field.setAccessible(true);
                Object obj = field.get(CleanablePaths.INSTANCE);
                if (obj instanceof String) {
                    a((String) obj);
                }
            }
        } catch (Exception e2) {
            gc.a(e2);
        }
        try {
            for (Field field2 : CleanablePaths.SharedPreferencePath.class.getDeclaredFields()) {
                field2.setAccessible(true);
                Object obj2 = field2.get(CleanablePaths.INSTANCE);
                if (obj2 instanceof String) {
                    a(context.getFilesDir().getParent() + "/shared_prefs/" + obj2 + ".xml");
                }
            }
        } catch (Exception e10) {
            gc.a(e10);
        }
    }
}
