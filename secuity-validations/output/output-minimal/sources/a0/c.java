package a0;

import java.util.Map;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class c extends b implements Map.Entry, w3.a {

    /* renamed from: o, reason: collision with root package name */
    private final i f3o;

    /* renamed from: p, reason: collision with root package name */
    private Object f4p;

    public c(i iVar, Object obj, Object obj2) {
        super(obj, obj2);
        this.f3o = iVar;
        this.f4p = obj2;
    }

    public void b(Object obj) {
        this.f4p = obj;
    }

    @Override // a0.b, java.util.Map.Entry
    public Object getValue() {
        return this.f4p;
    }

    @Override // a0.b, java.util.Map.Entry
    public Object setValue(Object obj) {
        Object value = getValue();
        b(obj);
        this.f3o.c(getKey(), obj);
        return value;
    }
}
