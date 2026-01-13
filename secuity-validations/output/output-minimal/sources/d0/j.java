package d0;

import a0.t;
import v.d0;
import v.j0;
import v.n2;
import v.y4;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class j extends a0.d implements n2 {

    /* renamed from: s, reason: collision with root package name */
    public static final b f1536s = new b(null);

    /* renamed from: t, reason: collision with root package name */
    public static final int f1537t = 8;

    /* renamed from: u, reason: collision with root package name */
    private static final j f1538u;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a extends a0.f implements n2.a {

        /* renamed from: s, reason: collision with root package name */
        private j f1539s;

        public a(j jVar) {
            super(jVar);
            this.f1539s = jVar;
        }

        @Override // a0.f, java.util.AbstractMap, java.util.Map
        public final /* bridge */ boolean containsKey(Object obj) {
            if (obj instanceof d0) {
                return r((d0) obj);
            }
            return false;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final /* bridge */ boolean containsValue(Object obj) {
            if (obj instanceof y4) {
                return s((y4) obj);
            }
            return false;
        }

        @Override // a0.f, java.util.AbstractMap, java.util.Map
        public final /* bridge */ /* synthetic */ Object get(Object obj) {
            if (obj instanceof d0) {
                return t((d0) obj);
            }
            return null;
        }

        @Override // java.util.Map
        public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
            return !(obj instanceof d0) ? obj2 : u((d0) obj, (y4) obj2);
        }

        @Override // a0.f
        /* renamed from: q, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public j i() {
            j jVar;
            if (k() == this.f1539s.q()) {
                jVar = this.f1539s;
            } else {
                o(new c0.e());
                jVar = new j(k(), size());
            }
            this.f1539s = jVar;
            return jVar;
        }

        public /* bridge */ boolean r(d0 d0Var) {
            return super.containsKey(d0Var);
        }

        @Override // a0.f, java.util.AbstractMap, java.util.Map
        public final /* bridge */ /* synthetic */ Object remove(Object obj) {
            if (obj instanceof d0) {
                return v((d0) obj);
            }
            return null;
        }

        public /* bridge */ boolean s(y4 y4Var) {
            return super.containsValue(y4Var);
        }

        public /* bridge */ y4 t(d0 d0Var) {
            return (y4) super.get(d0Var);
        }

        public /* bridge */ y4 u(d0 d0Var, y4 y4Var) {
            return (y4) super.getOrDefault(d0Var, y4Var);
        }

        public /* bridge */ y4 v(d0 d0Var) {
            return (y4) super.remove(d0Var);
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class b {
        public /* synthetic */ b(v3.h hVar) {
            this();
        }

        public final j a() {
            return j.f1538u;
        }

        private b() {
        }
    }

    static {
        a0.t tVarA = a0.t.f30e.a();
        v3.n.c(tVarA, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<androidx.compose.runtime.CompositionLocal<kotlin.Any?>, androidx.compose.runtime.ValueHolder<kotlin.Any?>>");
        f1538u = new j(tVarA, 0);
    }

    public j(a0.t tVar, int i5) {
        super(tVar, i5);
    }

    @Override // v.i0
    public Object b(d0 d0Var) {
        return j0.b(this, d0Var);
    }

    @Override // a0.d, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof d0) {
            return w((d0) obj);
        }
        return false;
    }

    @Override // j3.c, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof y4) {
            return x((y4) obj);
        }
        return false;
    }

    @Override // v.n2
    public n2 g(d0 d0Var, y4 y4Var) {
        t.b bVarP = q().P(d0Var.hashCode(), d0Var, y4Var, 0);
        return bVarP == null ? this : new j(bVarP.a(), size() + bVarP.b());
    }

    @Override // a0.d, java.util.Map
    public final /* bridge */ /* synthetic */ Object get(Object obj) {
        if (obj instanceof d0) {
            return y((d0) obj);
        }
        return null;
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
        return !(obj instanceof d0) ? obj2 : z((d0) obj, (y4) obj2);
    }

    @Override // v.n2
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public a builder() {
        return new a(this);
    }

    public /* bridge */ boolean w(d0 d0Var) {
        return super.containsKey(d0Var);
    }

    public /* bridge */ boolean x(y4 y4Var) {
        return super.containsValue(y4Var);
    }

    public /* bridge */ y4 y(d0 d0Var) {
        return (y4) super.get(d0Var);
    }

    public /* bridge */ y4 z(d0 d0Var, y4 y4Var) {
        return (y4) super.getOrDefault(d0Var, y4Var);
    }
}
