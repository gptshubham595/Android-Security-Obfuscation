package d0;

import java.util.AbstractMap;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import v.o1;
import v.q2;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class i extends AbstractMap implements Map, q3.c {

    /* renamed from: d, reason: collision with root package name */
    public c0.b f1025d = new c0.b();

    /* renamed from: e, reason: collision with root package name */
    public a0.n f1026e;

    /* renamed from: f, reason: collision with root package name */
    public Object f1027f;

    /* renamed from: g, reason: collision with root package name */
    public int f1028g;

    /* renamed from: h, reason: collision with root package name */
    public int f1029h;

    /* renamed from: i, reason: collision with root package name */
    public j f1030i;

    public i(j jVar) {
        this.f1026e = jVar.f6d;
        this.f1029h = jVar.f7e;
        this.f1030i = jVar;
    }

    public final j a() {
        a0.n nVar = this.f1026e;
        j jVar = this.f1030i;
        if (nVar != jVar.f6d) {
            this.f1025d = new c0.b();
            jVar = new j(this.f1026e, this.f1029h);
        }
        this.f1030i = jVar;
        return jVar;
    }

    public final boolean b(Object obj) {
        return this.f1026e.d(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    public final Object c(Object obj) {
        return this.f1026e.g(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        this.f1026e = a0.n.f25e;
        e(0);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof o1) {
            return b((o1) obj);
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof q2) {
            return super.containsValue((q2) obj);
        }
        return false;
    }

    public final Object d(Object obj) {
        this.f1027f = null;
        a0.n nVarN = this.f1026e.n(obj != null ? obj.hashCode() : 0, obj, 0, this);
        if (nVarN == null) {
            nVarN = a0.n.f25e;
        }
        this.f1026e = nVarN;
        return this.f1027f;
    }

    public final void e(int i4) {
        this.f1029h = i4;
        this.f1028g++;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        return new a0.f(0, this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object get(Object obj) {
        if (obj instanceof o1) {
            return (q2) c((o1) obj);
        }
        return null;
    }

    @Override // java.util.Map
    public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        return !(obj instanceof o1) ? obj2 : (q2) super.getOrDefault((o1) obj, (q2) obj2);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        return new a0.f(1, this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        this.f1027f = null;
        this.f1026e = this.f1026e.l(obj != null ? obj.hashCode() : 0, obj, obj2, 0, this);
        return this.f1027f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [a0.c] */
    @Override // java.util.AbstractMap, java.util.Map
    public final void putAll(Map map) {
        j jVarA = null;
        j jVar = map instanceof a0.c ? (a0.c) map : null;
        if (jVar == null) {
            i iVar = map instanceof i ? (i) map : null;
            if (iVar != null) {
                jVarA = iVar.a();
            }
        } else {
            jVarA = jVar;
        }
        if (jVarA == null) {
            super.putAll(map);
            return;
        }
        c0.a aVar = new c0.a();
        aVar.f642a = 0;
        int i4 = this.f1029h;
        a0.n nVar = this.f1026e;
        a0.n nVar2 = jVarA.f6d;
        p3.g.c(nVar2, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder>");
        this.f1026e = nVar.m(nVar2, 0, aVar, this);
        int i5 = (jVarA.f7e + i4) - aVar.f642a;
        if (i4 != i5) {
            e(i5);
        }
    }

    @Override // java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        int i4 = this.f1029h;
        a0.n nVarO = this.f1026e.o(obj != null ? obj.hashCode() : 0, obj, obj2, 0, this);
        if (nVarO == null) {
            nVarO = a0.n.f25e;
        }
        this.f1026e = nVarO;
        return i4 != this.f1029h;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f1029h;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        return new a0.i(0, this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object remove(Object obj) {
        if (obj instanceof o1) {
            return (q2) d((o1) obj);
        }
        return null;
    }
}
