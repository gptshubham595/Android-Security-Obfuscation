package i;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.function.Function;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class s implements Map, q3.a {

    /* renamed from: d, reason: collision with root package name */
    public final f0 f1577d;

    /* renamed from: e, reason: collision with root package name */
    public i f1578e;

    /* renamed from: f, reason: collision with root package name */
    public i f1579f;

    /* renamed from: g, reason: collision with root package name */
    public q0 f1580g;

    public s(f0 f0Var) {
        p3.g.e(f0Var, "parent");
        this.f1577d = f0Var;
    }

    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Object compute(Object obj, BiFunction biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Object computeIfAbsent(Object obj, Function function) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Object computeIfPresent(Object obj, BiFunction biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return this.f1577d.c(obj);
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return this.f1577d.d(obj);
    }

    @Override // java.util.Map
    public final Set entrySet() {
        i iVar = this.f1578e;
        if (iVar != null) {
            return iVar;
        }
        i iVar2 = new i(this.f1577d, 0);
        this.f1578e = iVar2;
        return iVar2;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || s.class != obj.getClass()) {
            return false;
        }
        return p3.g.a(this.f1577d, ((s) obj).f1577d);
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        return this.f1577d.g(obj);
    }

    @Override // java.util.Map
    public final int hashCode() {
        return this.f1577d.hashCode();
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.f1577d.i();
    }

    @Override // java.util.Map
    public final Set keySet() {
        i iVar = this.f1579f;
        if (iVar != null) {
            return iVar;
        }
        i iVar2 = new i(this.f1577d, 1);
        this.f1579f = iVar2;
        return iVar2;
    }

    @Override // java.util.Map
    public final Object merge(Object obj, Object obj2, BiFunction biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Object putIfAbsent(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Object replace(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final void replaceAll(BiFunction biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final int size() {
        return this.f1577d.f1503e;
    }

    public final String toString() {
        return this.f1577d.toString();
    }

    @Override // java.util.Map
    public final Collection values() {
        q0 q0Var = this.f1580g;
        if (q0Var != null) {
            return q0Var;
        }
        q0 q0Var2 = new q0(this.f1577d);
        this.f1580g = q0Var2;
        return q0Var2;
    }

    @Override // java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final boolean replace(Object obj, Object obj2, Object obj3) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
