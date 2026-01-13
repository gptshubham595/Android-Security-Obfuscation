package x;

import i.m0;
import i.n0;
import i.x0;
import v3.h;
import v3.n;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class g {
    public static final void a(m0 m0Var, Object obj, Object obj2) {
        int iN = m0Var.n(obj);
        int i5 = 0;
        int i6 = 1;
        boolean z4 = iN < 0;
        h hVar = null;
        Object obj3 = z4 ? null : m0Var.f2676c[iN];
        if (obj3 != null) {
            if (obj3 instanceof n0) {
                n.c(obj3, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap>");
                ((n0) obj3).h(obj2);
            } else if (obj3 != obj2) {
                n0 n0Var = new n0(i5, i6, hVar);
                n.c(obj3, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap");
                n0Var.h(obj3);
                n0Var.h(obj2);
                obj2 = n0Var;
            }
            obj2 = obj3;
        }
        if (!z4) {
            m0Var.f2676c[iN] = obj2;
            return;
        }
        int i7 = ~iN;
        m0Var.f2675b[i7] = obj;
        m0Var.f2676c[i7] = obj2;
    }

    public static final void b(m0 m0Var) {
        m0Var.k();
    }

    public static /* synthetic */ m0 d(m0 m0Var, int i5, h hVar) {
        if ((i5 & 1) != 0) {
            m0Var = x0.b();
        }
        return c(m0Var);
    }

    public static final boolean e(m0 m0Var, Object obj) {
        return m0Var.c(obj);
    }

    public static final int f(m0 m0Var) {
        return m0Var.g();
    }

    public static final boolean g(m0 m0Var, Object obj, Object obj2) {
        Object objE = m0Var.e(obj);
        if (objE == null) {
            return false;
        }
        if (!(objE instanceof n0)) {
            if (!n.a(objE, obj2)) {
                return false;
            }
            m0Var.t(obj);
            return true;
        }
        n0 n0Var = (n0) objE;
        boolean zY = n0Var.y(obj2);
        if (zY && n0Var.d()) {
            m0Var.t(obj);
        }
        return zY;
    }

    public static final void h(m0 m0Var, Object obj) {
        boolean zD;
        long[] jArr = m0Var.f2674a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i5 = 0;
        while (true) {
            long j5 = jArr[i5];
            if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i6 = 8 - ((~(i5 - length)) >>> 31);
                for (int i7 = 0; i7 < i6; i7++) {
                    if ((255 & j5) < 128) {
                        int i8 = (i5 << 3) + i7;
                        Object obj2 = m0Var.f2675b[i8];
                        Object obj3 = m0Var.f2676c[i8];
                        if (obj3 instanceof n0) {
                            n.c(obj3, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap>");
                            n0 n0Var = (n0) obj3;
                            n0Var.y(obj);
                            zD = n0Var.d();
                        } else {
                            zD = obj3 == obj;
                        }
                        if (zD) {
                            m0Var.u(i8);
                        }
                    }
                    j5 >>= 8;
                }
                if (i6 != 8) {
                    return;
                }
            }
            if (i5 == length) {
                return;
            } else {
                i5++;
            }
        }
    }

    public static final void i(m0 m0Var, Object obj, Object obj2) {
        m0Var.w(obj, obj2);
    }

    public static m0 c(m0 m0Var) {
        return m0Var;
    }
}
