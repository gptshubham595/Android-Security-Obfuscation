package a0;

import a0.t;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public class d extends j3.c implements Map, w3.a {

    /* renamed from: p, reason: collision with root package name */
    public static final a f5p = new a(null);

    /* renamed from: q, reason: collision with root package name */
    public static final int f6q = 8;

    /* renamed from: r, reason: collision with root package name */
    private static final d f7r = new d(t.f30e.a(), 0);

    /* renamed from: n, reason: collision with root package name */
    private final t f8n;

    /* renamed from: o, reason: collision with root package name */
    private final int f9o;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {
        public /* synthetic */ a(v3.h hVar) {
            this();
        }

        public final d a() {
            d dVar = d.f7r;
            v3.n.c(dVar, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap.Companion.emptyOf, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap.Companion.emptyOf>");
            return dVar;
        }

        private a() {
        }
    }

    public d(t tVar, int i5) {
        this.f8n = tVar;
        this.f9o = i5;
    }

    private final y.d o() {
        return new n(this);
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return this.f8n.k(obj != null ? obj.hashCode() : 0, obj, 0);
    }

    @Override // java.util.Map
    public Object get(Object obj) {
        return this.f8n.o(obj != null ? obj.hashCode() : 0, obj, 0);
    }

    @Override // j3.c
    public final Set h() {
        return o();
    }

    @Override // j3.c
    public int j() {
        return this.f9o;
    }

    @Override // j3.c
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public y.d i() {
        return new p(this);
    }

    public final t q() {
        return this.f8n;
    }

    @Override // j3.c
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public y.b k() {
        return new r(this);
    }

    public d s(Object obj, Object obj2) {
        t.b bVarP = this.f8n.P(obj != null ? obj.hashCode() : 0, obj, obj2, 0);
        return bVarP == null ? this : new d(bVarP.a(), size() + bVarP.b());
    }

    public d t(Object obj) {
        t tVarQ = this.f8n.Q(obj != null ? obj.hashCode() : 0, obj, 0);
        return this.f8n == tVarQ ? this : tVarQ == null ? f5p.a() : new d(tVarQ, size() - 1);
    }
}
