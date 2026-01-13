package i;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.function.Function;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
class z implements Map, w3.a {

    /* renamed from: m, reason: collision with root package name */
    private final w0 f2697m;

    /* renamed from: n, reason: collision with root package name */
    private f f2698n;

    /* renamed from: o, reason: collision with root package name */
    private q f2699o;

    /* renamed from: p, reason: collision with root package name */
    private f1 f2700p;

    public z(w0 w0Var) {
        v3.n.e(w0Var, "parent");
        this.f2697m = w0Var;
    }

    public Set b() {
        f fVar = this.f2698n;
        if (fVar != null) {
            return fVar;
        }
        f fVar2 = new f(this.f2697m);
        this.f2698n = fVar2;
        return fVar2;
    }

    public Set c() {
        q qVar = this.f2699o;
        if (qVar != null) {
            return qVar;
        }
        q qVar2 = new q(this.f2697m);
        this.f2699o = qVar2;
        return qVar2;
    }

    @Override // java.util.Map
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public Object compute(Object obj, BiFunction biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public Object computeIfAbsent(Object obj, Function function) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public Object computeIfPresent(Object obj, BiFunction biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return this.f2697m.c(obj);
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        return this.f2697m.d(obj);
    }

    public int d() {
        return this.f2697m.f2678e;
    }

    @Override // java.util.Map
    public final /* bridge */ Set entrySet() {
        return b();
    }

    @Override // java.util.Map
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return v3.n.a(this.f2697m, ((z) obj).f2697m);
    }

    @Override // java.util.Map
    public Object get(Object obj) {
        return this.f2697m.e(obj);
    }

    public Collection h() {
        f1 f1Var = this.f2700p;
        if (f1Var != null) {
            return f1Var;
        }
        f1 f1Var2 = new f1(this.f2697m);
        this.f2700p = f1Var2;
        return f1Var2;
    }

    @Override // java.util.Map
    public int hashCode() {
        return this.f2697m.hashCode();
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return this.f2697m.h();
    }

    @Override // java.util.Map
    public final /* bridge */ Set keySet() {
        return c();
    }

    @Override // java.util.Map
    public Object merge(Object obj, Object obj2, BiFunction biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public void putAll(Map map) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public Object putIfAbsent(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public Object remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public Object replace(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public void replaceAll(BiFunction biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ int size() {
        return d();
    }

    public String toString() {
        return this.f2697m.toString();
    }

    @Override // java.util.Map
    public final /* bridge */ Collection values() {
        return h();
    }

    @Override // java.util.Map
    public boolean remove(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public boolean replace(Object obj, Object obj2, Object obj3) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
