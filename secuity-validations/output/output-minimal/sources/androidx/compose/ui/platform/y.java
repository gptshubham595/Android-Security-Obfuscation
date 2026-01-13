package androidx.compose.ui.platform;

import android.content.res.Resources;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class y {

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f922a;

        static {
            int[] iArr = new int[m1.a.values().length];
            try {
                iArr[m1.a.f3525m.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[m1.a.f3526n.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[m1.a.f3527o.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f922a = iArr;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class b extends v3.o implements u3.l {

        /* renamed from: n, reason: collision with root package name */
        public static final b f923n = new b();

        b() {
            super(1);
        }

        /* JADX WARN: Removed duplicated region for block: B:9:0x001a  */
        @Override // u3.l
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Boolean i(d1.g0 r3) {
            /*
                r2 = this;
                k1.k r3 = r3.c()
                if (r3 == 0) goto L1a
                boolean r0 = r3.p()
                r1 = 1
                if (r0 != r1) goto L1a
                k1.w r0 = k1.w.f3158a
                k1.a0 r0 = r0.g()
                boolean r3 = r3.d(r0)
                if (r3 == 0) goto L1a
                goto L1b
            L1a:
                r1 = 0
            L1b:
                java.lang.Boolean r3 = java.lang.Boolean.valueOf(r1)
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.y.b.i(d1.g0):java.lang.Boolean");
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class c extends v3.o implements u3.l {

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ i.m f924n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(i.m mVar) {
            super(1);
            this.f924n = mVar;
        }

        @Override // u3.l
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Boolean i(k1.r rVar) {
            return Boolean.valueOf(this.f924n.a(rVar.q()));
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class d extends v3.o implements u3.l {

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ Resources f925n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Resources resources) {
            super(1);
            this.f925n = resources;
        }

        @Override // u3.l
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Boolean i(k1.r rVar) {
            return Boolean.valueOf(y.u(rVar, this.f925n));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean l(k1.a aVar, Object obj) {
        if (aVar == obj) {
            return true;
        }
        if (!(obj instanceof k1.a)) {
            return false;
        }
        k1.a aVar2 = (k1.a) obj;
        if (!v3.n.a(aVar.b(), aVar2.b())) {
            return false;
        }
        if (aVar.a() != null || aVar2.a() == null) {
            return aVar.a() == null || aVar2.a() != null;
        }
        return false;
    }

    private static final String m(k1.r rVar, Resources resources) {
        k1.k kVarP = rVar.b().p();
        k1.w wVar = k1.w.f3158a;
        Collection collection = (Collection) k1.l.a(kVarP, wVar.d());
        if (collection != null && !collection.isEmpty()) {
            return null;
        }
        Collection collection2 = (Collection) k1.l.a(kVarP, wVar.G());
        if (collection2 != null && !collection2.isEmpty()) {
            return null;
        }
        CharSequence charSequence = (CharSequence) k1.l.a(kVarP, wVar.g());
        if (charSequence == null || charSequence.length() == 0) {
            return resources.getString(i0.o.f2797e);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean n(k1.r rVar) {
        return !rVar.p().d(k1.w.f3158a.f());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean o(k1.r rVar) {
        k1.k kVarY = rVar.y();
        k1.w wVar = k1.w.f3158a;
        if (kVarY.d(wVar.g()) && !v3.n.a(k1.l.a(rVar.y(), wVar.i()), Boolean.TRUE)) {
            return true;
        }
        d1.g0 g0VarP = p(rVar.s(), b.f923n);
        if (g0VarP != null) {
            k1.k kVarC = g0VarP.c();
            if (!(kVarC != null ? v3.n.a(k1.l.a(kVarC, wVar.i()), Boolean.TRUE) : false)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final d1.g0 p(d1.g0 g0Var, u3.l lVar) {
        for (d1.g0 g0VarX0 = g0Var.x0(); g0VarX0 != null; g0VarX0 = g0VarX0.x0()) {
            if (((Boolean) lVar.i(g0VarX0)).booleanValue()) {
                return g0VarX0;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean q(k1.r rVar) {
        k1.k kVarY = rVar.y();
        k1.w wVar = k1.w.f3158a;
        m1.a aVar = (m1.a) k1.l.a(kVarY, wVar.J());
        k1.f fVar = (k1.f) k1.l.a(rVar.y(), wVar.A());
        boolean z4 = aVar != null;
        if (((Boolean) k1.l.a(rVar.y(), wVar.C())) != null) {
            if (!(fVar != null ? k1.f.m(fVar.p(), k1.f.f3086b.h()) : false)) {
                return true;
            }
        }
        return z4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String r(k1.r rVar, Resources resources) throws Resources.NotFoundException {
        k1.k kVarY = rVar.y();
        k1.w wVar = k1.w.f3158a;
        Object objA = k1.l.a(kVarY, wVar.E());
        m1.a aVar = (m1.a) k1.l.a(rVar.y(), wVar.J());
        k1.f fVar = (k1.f) k1.l.a(rVar.y(), wVar.A());
        if (aVar != null) {
            int i5 = a.f922a[aVar.ordinal()];
            if (i5 == 1) {
                if ((fVar == null ? false : k1.f.m(fVar.p(), k1.f.f3086b.g())) && objA == null) {
                    objA = resources.getString(i0.o.f2799g);
                }
            } else if (i5 == 2) {
                if ((fVar == null ? false : k1.f.m(fVar.p(), k1.f.f3086b.g())) && objA == null) {
                    objA = resources.getString(i0.o.f2798f);
                }
            } else {
                if (i5 != 3) {
                    throw new i3.l();
                }
                if (objA == null) {
                    objA = resources.getString(i0.o.f2794b);
                }
            }
        }
        Boolean bool = (Boolean) k1.l.a(rVar.y(), wVar.C());
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            if (!(fVar == null ? false : k1.f.m(fVar.p(), k1.f.f3086b.h())) && objA == null) {
                objA = zBooleanValue ? resources.getString(i0.o.f2796d) : resources.getString(i0.o.f2795c);
            }
        }
        k1.e eVar = (k1.e) k1.l.a(rVar.y(), wVar.z());
        if (eVar != null) {
            if (eVar != k1.e.f3080d.a()) {
                if (objA == null) {
                    y3.b bVarC = eVar.c();
                    float fB = ((((Number) bVarC.c()).floatValue() - ((Number) bVarC.b()).floatValue()) > 0.0f ? 1 : ((((Number) bVarC.c()).floatValue() - ((Number) bVarC.b()).floatValue()) == 0.0f ? 0 : -1)) == 0 ? 0.0f : (eVar.b() - ((Number) bVarC.b()).floatValue()) / (((Number) bVarC.c()).floatValue() - ((Number) bVarC.b()).floatValue());
                    if (fB < 0.0f) {
                        fB = 0.0f;
                    }
                    if (fB > 1.0f) {
                        fB = 1.0f;
                    }
                    if (!(fB == 0.0f)) {
                        iL = (fB == 1.0f ? 1 : 0) != 0 ? 100 : y3.g.l(Math.round(fB * 100), 1, 99);
                    }
                    objA = resources.getString(i0.o.f2802j, Integer.valueOf(iL));
                }
            } else if (objA == null) {
                objA = resources.getString(i0.o.f2793a);
            }
        }
        if (rVar.y().d(wVar.g())) {
            objA = m(rVar, resources);
        }
        return (String) objA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n1.d s(k1.r rVar) {
        k1.k kVarY = rVar.y();
        k1.w wVar = k1.w.f3158a;
        n1.d dVar = (n1.d) k1.l.a(kVarY, wVar.g());
        List list = (List) k1.l.a(rVar.y(), wVar.G());
        return dVar == null ? list != null ? (n1.d) j3.q.H(list) : null : dVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean t(k1.r rVar) {
        return rVar.r().getLayoutDirection() == y1.s.f6145n;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean u(k1.r rVar, Resources resources) {
        List list = (List) k1.l.a(rVar.y(), k1.w.f3158a.d());
        return !k1.v.c(rVar) && (rVar.y().p() || (rVar.C() && ((list != null ? (String) j3.q.H(list) : null) != null || s(rVar) != null || r(rVar, resources) != null || q(rVar))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean v(k1.r rVar, k1.k kVar) {
        Iterator it = kVar.iterator();
        while (it.hasNext()) {
            if (!rVar.p().d((k1.a0) ((Map.Entry) it.next()).getKey())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w(i.m mVar, i.b0 b0Var, i.b0 b0Var2, Resources resources) {
        b0Var.i();
        b0Var2.i();
        k1.t tVar = (k1.t) mVar.b(-1);
        k1.r rVarB = tVar != null ? tVar.b() : null;
        v3.n.b(rVarB);
        List listF = k1.f0.f(rVarB, new c(mVar), new d(resources), j3.q.e(rVarB));
        int iM = j3.q.m(listF);
        int i5 = 1;
        if (1 > iM) {
            return;
        }
        while (true) {
            int iQ = ((k1.r) listF.get(i5 - 1)).q();
            int iQ2 = ((k1.r) listF.get(i5)).q();
            b0Var.r(iQ, iQ2);
            b0Var2.r(iQ2, iQ);
            if (i5 == iM) {
                return;
            } else {
                i5++;
            }
        }
    }
}
