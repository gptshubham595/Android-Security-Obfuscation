package x;

import i.j0;
import i.m0;
import i.s0;
import j3.k;
import u3.l;
import v3.d0;
import v3.h;
import v3.n;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    private final m0 f5854a;

    private /* synthetic */ b(m0 m0Var) {
        this.f5854a = m0Var;
    }

    public static final void a(m0 m0Var, Object obj, Object obj2) {
        int iN = m0Var.n(obj);
        boolean z4 = iN < 0;
        Object obj3 = z4 ? null : m0Var.f2676c[iN];
        d0.h(obj3);
        if (obj3 != null) {
            if (obj3 instanceof j0) {
                n.c(obj3, "null cannot be cast to non-null type androidx.collection.MutableObjectList<kotlin.Any>");
                j0 j0Var = (j0) obj3;
                j0Var.k(obj2);
                obj2 = j0Var;
            } else {
                obj2 = s0.c(obj3, obj2);
            }
        }
        if (!z4) {
            m0Var.f2676c[iN] = obj2;
            return;
        }
        int i5 = ~iN;
        m0Var.f2675b[i5] = obj;
        m0Var.f2676c[i5] = obj2;
    }

    public static final /* synthetic */ b b(m0 m0Var) {
        return new b(m0Var);
    }

    public static final void c(m0 m0Var) {
        m0Var.k();
    }

    public static /* synthetic */ m0 e(m0 m0Var, int i5, h hVar) {
        if ((i5 & 1) != 0) {
            m0Var = new m0(0, 1, null);
        }
        return d(m0Var);
    }

    public static final boolean f(m0 m0Var, Object obj) {
        return m0Var.b(obj);
    }

    public static boolean g(m0 m0Var, Object obj) {
        return (obj instanceof b) && n.a(m0Var, ((b) obj).o());
    }

    public static int h(m0 m0Var) {
        return m0Var.hashCode();
    }

    public static final boolean i(m0 m0Var) {
        return m0Var.h();
    }

    public static final boolean j(m0 m0Var) {
        return m0Var.i();
    }

    public static final Object k(m0 m0Var, Object obj) {
        Object objE = m0Var.e(obj);
        if (objE == null) {
            return null;
        }
        if (!(objE instanceof j0)) {
            m0Var.t(obj);
            return objE;
        }
        j0 j0Var = (j0) objE;
        Object objR = j0Var.r(0);
        if (j0Var.f()) {
            m0Var.t(obj);
        }
        if (j0Var.d() == 1) {
            m0Var.w(obj, j0Var.b());
        }
        return objR;
    }

    public static final Object l(m0 m0Var, Object obj) {
        Object objE = m0Var.e(obj);
        if (objE == null) {
            return null;
        }
        if (!(objE instanceof j0)) {
            m0Var.t(obj);
            return objE;
        }
        j0 j0Var = (j0) objE;
        Object objA = a.a(j0Var);
        n.c(objA, "null cannot be cast to non-null type V of androidx.compose.runtime.collection.MultiValueMap");
        if (j0Var.f()) {
            m0Var.t(obj);
        }
        if (j0Var.d() == 1) {
            m0Var.w(obj, j0Var.b());
        }
        return objA;
    }

    public static final void m(m0 m0Var, Object obj, l lVar) {
        Object objE = m0Var.e(obj);
        if (objE != null) {
            if (!(objE instanceof j0)) {
                if (((Boolean) lVar.i(objE)).booleanValue()) {
                    m0Var.t(obj);
                    return;
                }
                return;
            }
            j0 j0Var = (j0) objE;
            int i5 = j0Var.f2644b;
            Object[] objArr = j0Var.f2643a;
            int i6 = 0;
            y3.f fVarO = y3.g.o(0, i5);
            int iD = fVarO.d();
            int iH = fVarO.h();
            if (iD <= iH) {
                while (true) {
                    objArr[iD - i6] = objArr[iD];
                    if (((Boolean) lVar.i(objArr[iD])).booleanValue()) {
                        i6++;
                    }
                    if (iD == iH) {
                        break;
                    } else {
                        iD++;
                    }
                }
            }
            k.o(objArr, null, i5 - i6, i5);
            j0Var.f2644b -= i6;
            if (j0Var.f()) {
                m0Var.t(obj);
            }
            if (j0Var.d() == 0) {
                m0Var.w(obj, j0Var.b());
            }
        }
    }

    public static String n(m0 m0Var) {
        return "MultiValueMap(map=" + m0Var + ')';
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final i.r0 p(i.m0 r14) {
        /*
            boolean r0 = r14.h()
            if (r0 == 0) goto Lb
            i.r0 r14 = i.s0.b()
            return r14
        Lb:
            i.j0 r0 = new i.j0
            r1 = 0
            r2 = 0
            r3 = 1
            r0.<init>(r2, r3, r1)
            java.lang.Object[] r1 = r14.f2676c
            long[] r14 = r14.f2674a
            int r3 = r14.length
            int r3 = r3 + (-2)
            if (r3 < 0) goto L69
            r4 = r2
        L1d:
            r5 = r14[r4]
            long r7 = ~r5
            r9 = 7
            long r7 = r7 << r9
            long r7 = r7 & r5
            r9 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r7 = r7 & r9
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 == 0) goto L64
            int r7 = r4 - r3
            int r7 = ~r7
            int r7 = r7 >>> 31
            r8 = 8
            int r7 = 8 - r7
            r9 = r2
        L37:
            if (r9 >= r7) goto L62
            r10 = 255(0xff, double:1.26E-321)
            long r10 = r10 & r5
            r12 = 128(0x80, double:6.3E-322)
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 >= 0) goto L5e
            int r10 = r4 << 3
            int r10 = r10 + r9
            r10 = r1[r10]
            boolean r11 = r10 instanceof i.j0
            if (r11 == 0) goto L56
            java.lang.String r11 = "null cannot be cast to non-null type androidx.collection.MutableObjectList<V of androidx.compose.runtime.collection.MultiValueMap>"
            v3.n.c(r10, r11)
            i.j0 r10 = (i.j0) r10
            r0.l(r10)
            goto L5e
        L56:
            java.lang.String r11 = "null cannot be cast to non-null type V of androidx.compose.runtime.collection.MultiValueMap"
            v3.n.c(r10, r11)
            r0.k(r10)
        L5e:
            long r5 = r5 >> r8
            int r9 = r9 + 1
            goto L37
        L62:
            if (r7 != r8) goto L69
        L64:
            if (r4 == r3) goto L69
            int r4 = r4 + 1
            goto L1d
        L69:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: x.b.p(i.m0):i.r0");
    }

    public boolean equals(Object obj) {
        return g(this.f5854a, obj);
    }

    public int hashCode() {
        return h(this.f5854a);
    }

    public final /* synthetic */ m0 o() {
        return this.f5854a;
    }

    public String toString() {
        return n(this.f5854a);
    }

    public static m0 d(m0 m0Var) {
        return m0Var;
    }
}
