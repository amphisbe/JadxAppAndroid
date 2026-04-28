package com.kwai.network.a;

import android.content.Context;
import android.hardware.SensorManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class oo extends mo<y0> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final y0 f22956e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public zm f22957f;

    public oo(@NonNull ul ulVar, @NonNull Map<Integer, ln> map, @NonNull y0 y0Var) {
        zm cnVar;
        super(ulVar, map, y0Var);
        this.f22956e = y0Var;
        int i7 = y0Var.f23720b;
        if (i7 == 1) {
            cnVar = new cn();
        } else {
            if (i7 != 2) {
                u8.d("不支持的设备类型 mDeviceMotionTrigger.motionType：" + y0Var.f23720b);
                return;
            }
            cnVar = new bn();
        }
        this.f22957f = cnVar;
    }

    @Override // com.kwai.network.a.so
    public boolean a() {
        zm zmVar = this.f22957f;
        if (zmVar == null) {
            gc.f("ADBrowserLogger", "execute mSensorMonitor为空");
            return false;
        }
        if (this.f22956e.f23721c == null) {
            gc.f("ADBrowserLogger", "execute condition为空");
            return false;
        }
        SensorManager sensorManager = zmVar.f23931a;
        if (sensorManager != null) {
            sensorManager.unregisterListener(zmVar.f23933c);
        }
        zmVar.f23932b = null;
        zm zmVar2 = this.f22957f;
        Context context = this.f22757d.f23417a;
        F0.r rVar = new F0.r(this, 25);
        zmVar2.getClass();
        gc.d("startMonitor", "thread" + Thread.currentThread().getName());
        SensorManager sensorManager2 = zmVar2.f23931a;
        if (sensorManager2 != null) {
            sensorManager2.unregisterListener(zmVar2.f23933c);
        }
        SensorManager sensorManager3 = (SensorManager) context.getSystemService("sensor");
        zmVar2.f23931a = sensorManager3;
        zmVar2.f23932b = rVar;
        if (sensorManager3 == null) {
            return true;
        }
        sensorManager3.registerListener(zmVar2.f23933c, sensorManager3.getDefaultSensor(zmVar2.a()), 3);
        return true;
    }

    @Override // com.kwai.network.a.so
    public void b() {
        zm zmVar = this.f22957f;
        if (zmVar != null) {
            SensorManager sensorManager = zmVar.f23931a;
            if (sensorManager != null) {
                sensorManager.unregisterListener(zmVar.f23933c);
            }
            zmVar.f23932b = null;
            gc.a("ADBrowserLogger", "mSensorMonitor 设备监听已取消, 触发器的key: " + e());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(int i7, float[] fArr) {
        if (fArr.length < 3) {
            gc.f("ADBrowserLogger", "startMonitor 返回的值长度小于3");
        } else if (u8.a(fArr, this.f22956e.f23721c)) {
            d();
        }
    }
}
