package a0;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class f extends j3.f implements Map, w3.d {

    /* renamed from: m, reason: collision with root package name */
    private d f13m;

    /* renamed from: n, reason: collision with root package name */
    private c0.e f14n = new c0.e();

    /* renamed from: o, reason: collision with root package name */
    private t f15o;

    /* renamed from: p, reason: collision with root package name */
    private Object f16p;

    /* renamed from: q, reason: collision with root package name */
    private int f17q;

    /* renamed from: r, reason: collision with root package name */
    private int f18r;

    public f(d dVar) {
        this.f13m = dVar;
        this.f15o = this.f13m.q();
        this.f18r = this.f13m.size();
    }

    @Override // j3.f
    public Set b() {
        return new h(this);
    }

    @Override // j3.f
    public Set c() {
        return new j(this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        t tVarA = t.f30e.a();
        v3.n.c(tVarA, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder>");
        this.f15o = tVarA;
        p(0);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return this.f15o.k(obj != null ? obj.hashCode() : 0, obj, 0);
    }

    @Override // j3.f
    public int d() {
        return this.f18r;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        return this.f15o.o(obj != null ? obj.hashCode() : 0, obj, 0);
    }

    @Override // j3.f
    public Collection h() {
        return new l(this);
    }

    public abstract d i();

    public final int j() {
        return this.f17q;
    }

    public final t k() {
        return this.f15o;
    }

    public final c0.e l() {
        return this.f14n;
    }

    public final void m(int i5) {
        this.f17q = i5;
    }

    public final void n(Object obj) {
        this.f16p = obj;
    }

    protected final void o(c0.e eVar) {
        this.f14n = eVar;
    }

    public void p(int i5) {
        this.f18r = i5;
        this.f17q++;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object put(Object obj, Object obj2) {
        this.f16p = null;
        this.f15o = this.f15o.D(obj != null ? obj.hashCode() : 0, obj, obj2, 0, this);
        return this.f16p;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void putAll(Map map) {
        d dVarI = map instanceof d ? (d) map : null;
        if (dVarI == null) {
            f fVar = map instanceof f ? (f) map : null;
            dVarI = fVar != null ? fVar.i() : null;
        }
        if (dVarI == null) {
            super.putAll(map);
            return;
        }
        c0.b bVar = new c0.b(0, 1, null);
        int size = size();
        t tVar = this.f15o;
        t tVarQ = dVarI.q();
        v3.n.c(tVarQ, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder>");
        this.f15o = tVar.E(tVarQ, 0, bVar, this);
        int size2 = (dVarI.size() + size) - bVar.a();
        if (size != size2) {
            p(size2);
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        this.f16p = null;
        t tVarG = this.f15o.G(obj != null ? obj.hashCode() : 0, obj, 0, this);
        if (tVarG == null) {
            tVarG = t.f30e.a();
            v3.n.c(tVarG, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder>");
        }
        this.f15o = tVarG;
        return this.f16p;
    }

    @Override // java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        int size = size();
        t tVarH = this.f15o.H(obj != null ? obj.hashCode() : 0, obj, obj2, 0, this);
        if (tVarH == null) {
            tVarH = t.f30e.a();
            v3.n.c(tVarH, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder>");
        }
        this.f15o = tVarH;
        return size != size();
    }
}
