package i;

import java.util.Map;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class y implements Map.Entry, w3.a {

    /* renamed from: m, reason: collision with root package name */
    private final Object f2690m;

    /* renamed from: n, reason: collision with root package name */
    private final Object f2691n;

    public y(Object obj, Object obj2) {
        this.f2690m = obj;
        this.f2691n = obj2;
    }

    @Override // java.util.Map.Entry
    public Object getKey() {
        return this.f2690m;
    }

    @Override // java.util.Map.Entry
    public Object getValue() {
        return this.f2691n;
    }

    @Override // java.util.Map.Entry
    public Object setValue(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
