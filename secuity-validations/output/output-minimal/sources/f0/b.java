package f0;

import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class b extends d {

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class a implements u3.l {

        /* renamed from: m, reason: collision with root package name */
        final /* synthetic */ u3.l f1999m;

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ u3.l f2000n;

        a(u3.l lVar, u3.l lVar2) {
            this.f1999m = lVar;
            this.f2000n = lVar2;
        }

        @Override // u3.l
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final d i(p pVar) {
            long j5;
            synchronized (v.O()) {
                j5 = v.f2121f;
                v.f2121f++;
            }
            return new d(j5, pVar, this.f1999m, this.f2000n);
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    /* renamed from: f0.b$b, reason: collision with other inner class name */
    static final class C0033b implements u3.l {

        /* renamed from: m, reason: collision with root package name */
        final /* synthetic */ u3.l f2001m;

        C0033b(u3.l lVar) {
            this.f2001m = lVar;
        }

        @Override // u3.l
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final i i(p pVar) {
            long j5;
            synchronized (v.O()) {
                j5 = v.f2121f;
                v.f2121f++;
            }
            return new i(j5, pVar, this.f2001m);
        }
    }

    public b(long j5, p pVar) {
        super(j5, pVar, null, new u3.l() { // from class: f0.a
            @Override // u3.l
            public final Object i(Object obj) {
                return b.V(obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i3.x V(Object obj) {
        synchronized (v.O()) {
            List list = v.f2125j;
            int size = list.size();
            for (int i5 = 0; i5 < size; i5++) {
                ((u3.l) list.get(i5)).i(obj);
            }
        }
        return i3.x.f2830a;
    }

    @Override // f0.d
    public m C() {
        throw new IllegalStateException("Cannot apply the global snapshot directly. Call Snapshot.advanceGlobalSnapshot");
    }

    @Override // f0.d
    public d R(u3.l lVar, u3.l lVar2) {
        u3.l lVar3;
        Map map;
        y.e eVar = g0.b.f2283a;
        if (eVar != null) {
            i3.n nVarE = g0.b.e(eVar, null, false, lVar, lVar2);
            g0.a aVar = (g0.a) nVarE.c();
            u3.l lVarA = aVar.a();
            u3.l lVarB = aVar.b();
            map = (Map) nVarE.d();
            lVar = lVarA;
            lVar3 = lVarB;
        } else {
            lVar3 = lVar2;
            map = null;
        }
        d dVar = (d) v.i0(new a(lVar, lVar3));
        if (eVar != null) {
            g0.b.b(eVar, null, dVar, map);
        }
        return dVar;
    }

    @Override // f0.d, f0.l
    /* renamed from: W, reason: merged with bridge method [inline-methods] */
    public Void m(l lVar) {
        c0.a();
        throw new i3.f();
    }

    @Override // f0.d, f0.l
    /* renamed from: X, reason: merged with bridge method [inline-methods] */
    public Void n(l lVar) {
        c0.a();
        throw new i3.f();
    }

    @Override // f0.d, f0.l
    public void d() {
        synchronized (v.O()) {
            q();
            i3.x xVar = i3.x.f2830a;
        }
    }

    @Override // f0.d, f0.l
    public void o() {
        v.G();
    }

    @Override // f0.d, f0.l
    public l x(u3.l lVar) {
        Map map;
        y.e eVar = g0.b.f2283a;
        if (eVar != null) {
            i3.n nVarE = g0.b.e(eVar, null, true, lVar, null);
            g0.a aVar = (g0.a) nVarE.c();
            u3.l lVarA = aVar.a();
            aVar.b();
            map = (Map) nVarE.d();
            lVar = lVarA;
        } else {
            map = null;
        }
        i iVar = (i) v.i0(new C0033b(lVar));
        if (eVar != null) {
            g0.b.b(eVar, null, iVar, map);
        }
        return iVar;
    }
}
