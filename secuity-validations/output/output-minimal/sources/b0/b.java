package b0;

import a0.d;
import j3.h;
import java.util.Iterator;
import v3.n;
import y.f;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class b extends h implements f {

    /* renamed from: q, reason: collision with root package name */
    public static final a f1312q = new a(null);

    /* renamed from: r, reason: collision with root package name */
    public static final int f1313r = 8;

    /* renamed from: s, reason: collision with root package name */
    private static final b f1314s;

    /* renamed from: n, reason: collision with root package name */
    private final Object f1315n;

    /* renamed from: o, reason: collision with root package name */
    private final Object f1316o;

    /* renamed from: p, reason: collision with root package name */
    private final d f1317p;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {
        public /* synthetic */ a(v3.h hVar) {
            this();
        }

        public final f a() {
            return b.f1314s;
        }

        private a() {
        }
    }

    static {
        c0.c cVar = c0.c.f1390a;
        f1314s = new b(cVar, cVar, d.f5p.a());
    }

    public b(Object obj, Object obj2, d dVar) {
        this.f1315n = obj;
        this.f1316o = obj2;
        this.f1317p = dVar;
    }

    @Override // java.util.Collection, java.util.Set, y.f
    public f add(Object obj) {
        if (this.f1317p.containsKey(obj)) {
            return this;
        }
        if (isEmpty()) {
            return new b(obj, obj, this.f1317p.s(obj, new b0.a()));
        }
        Object obj2 = this.f1316o;
        Object obj3 = this.f1317p.get(obj2);
        n.b(obj3);
        return new b(this.f1315n, obj, this.f1317p.s(obj2, ((b0.a) obj3).e(obj)).s(obj, new b0.a(obj2)));
    }

    @Override // j3.a
    public int b() {
        return this.f1317p.size();
    }

    @Override // j3.a, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return this.f1317p.containsKey(obj);
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        return new c(this.f1315n, this.f1317p);
    }

    @Override // java.util.Collection, java.util.Set, y.f
    public f remove(Object obj) {
        b0.a aVar = (b0.a) this.f1317p.get(obj);
        if (aVar == null) {
            return this;
        }
        d dVarT = this.f1317p.t(obj);
        if (aVar.b()) {
            Object obj2 = dVarT.get(aVar.d());
            n.b(obj2);
            dVarT = dVarT.s(aVar.d(), ((b0.a) obj2).e(aVar.c()));
        }
        if (aVar.a()) {
            Object obj3 = dVarT.get(aVar.c());
            n.b(obj3);
            dVarT = dVarT.s(aVar.c(), ((b0.a) obj3).f(aVar.d()));
        }
        return new b(!aVar.b() ? aVar.c() : this.f1315n, !aVar.a() ? aVar.d() : this.f1316o, dVarT);
    }
}
