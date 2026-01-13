package c4;

import m3.g;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class b0 {
    private static final m3.g d(m3.g gVar, m3.g gVar2, final boolean z4) {
        boolean zH = h(gVar);
        boolean zH2 = h(gVar2);
        if (!zH && !zH2) {
            return gVar.t(gVar2);
        }
        final v3.z zVar = new v3.z();
        zVar.f5627m = gVar2;
        m3.h hVar = m3.h.f3540m;
        m3.g gVar3 = (m3.g) gVar.z(hVar, new u3.p() { // from class: c4.y
            @Override // u3.p
            public final Object f(Object obj, Object obj2) {
                return b0.e(zVar, z4, (m3.g) obj, (g.b) obj2);
            }
        });
        if (zH2) {
            zVar.f5627m = ((m3.g) zVar.f5627m).z(hVar, new u3.p() { // from class: c4.z
                @Override // u3.p
                public final Object f(Object obj, Object obj2) {
                    return b0.f((m3.g) obj, (g.b) obj2);
                }
            });
        }
        return gVar3.t((m3.g) zVar.f5627m);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m3.g e(v3.z zVar, boolean z4, m3.g gVar, g.b bVar) {
        return gVar.t(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m3.g f(m3.g gVar, g.b bVar) {
        return gVar.t(bVar);
    }

    public static final String g(m3.g gVar) {
        return null;
    }

    private static final boolean h(m3.g gVar) {
        return ((Boolean) gVar.z(Boolean.FALSE, new u3.p() { // from class: c4.a0
            @Override // u3.p
            public final Object f(Object obj, Object obj2) {
                return Boolean.valueOf(b0.i(((Boolean) obj).booleanValue(), (g.b) obj2));
            }
        })).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean i(boolean z4, g.b bVar) {
        return z4;
    }

    public static final m3.g j(g0 g0Var, m3.g gVar) {
        m3.g gVarD = d(g0Var.getCoroutineContext(), gVar, true);
        return (gVarD == s0.a() || gVarD.a(m3.e.f3537i) != null) ? gVarD : gVarD.t(s0.a());
    }

    public static final m3.g k(m3.g gVar, m3.g gVar2) {
        return !h(gVar2) ? gVar.t(gVar2) : d(gVar, gVar2, false);
    }

    public static final h2 l(o3.e eVar) {
        while (!(eVar instanceof p0) && (eVar = eVar.g()) != null) {
            if (eVar instanceof h2) {
                return (h2) eVar;
            }
        }
        return null;
    }

    public static final h2 m(m3.d dVar, m3.g gVar, Object obj) {
        if (!(dVar instanceof o3.e) || gVar.a(i2.f1442m) == null) {
            return null;
        }
        h2 h2VarL = l((o3.e) dVar);
        if (h2VarL != null) {
            h2VarL.Q0(gVar, obj);
        }
        return h2VarL;
    }
}
