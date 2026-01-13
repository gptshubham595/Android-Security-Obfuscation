package androidx.lifecycle;

import androidx.lifecycle.c;
import androidx.lifecycle.k;
import java.lang.reflect.InvocationTargetException;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
class x implements m {

    /* renamed from: m, reason: collision with root package name */
    private final Object f1173m;

    /* renamed from: n, reason: collision with root package name */
    private final c.a f1174n;

    x(Object obj) {
        this.f1173m = obj;
        this.f1174n = c.f1085c.c(obj.getClass());
    }

    @Override // androidx.lifecycle.m
    public void n(o oVar, k.a aVar) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        this.f1174n.a(oVar, aVar, this.f1173m);
    }
}
