package com.bykv.vk.openvk.preload.b;

import com.bykv.vk.openvk.preload.b.i;
import com.bykv.vk.openvk.preload.b.l;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class j<IN, OUT> extends l<IN, OUT> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f16915d;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bykv.vk.openvk.preload.b.d
    public final Object a(b<OUT> bVar, IN in) throws Throwable {
        new m(bVar);
        this.f16915d = a(in);
        l.a aVar = a().get(this.f16915d);
        while (aVar != null) {
            List<h> list = aVar.f16918a;
            try {
                Object objA = c.a(list, bVar.f16911a, this).a(in);
                return !l.a(list) ? objA : bVar.a(objA);
            } catch (i.a e2) {
                Throwable cause = e2.getCause();
                new m(bVar);
                this.f16915d = a(in, cause, this.f16915d);
                aVar = a().get(this.f16915d);
            } catch (Throwable th) {
                new m(bVar);
                this.f16915d = a(in, th, this.f16915d);
                aVar = a().get(this.f16915d);
            }
        }
        throw new IllegalArgumentException("can not found branch，branch name is：" + this.f16915d);
    }

    public abstract String a(IN in);

    public abstract String a(IN in, Throwable th, String str);
}
