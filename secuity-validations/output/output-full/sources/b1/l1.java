package b1;

import androidx.compose.ui.semantics.AppendedSemanticsElement;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public abstract class l1 {

    /* renamed from: a, reason: collision with root package name */
    public static final i.a0 f448a;

    static {
        i.a0 a0Var = i.j0.f1541a;
        f448a = new i.a0();
    }

    public static final void a(h0.l lVar, int i4, int i5) {
        if (!(lVar instanceof k)) {
            b(lVar, i4 & lVar.f1356f, i5);
            return;
        }
        b(lVar, 0 & i4, i5);
        int i6 = (~0) & i4;
        for (h0.l lVar2 = null; lVar2 != null; lVar2 = lVar2.f1359i) {
            a(lVar2, i6, i5);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void b(h0.l lVar, int i4, int i5) {
        if (i5 != 0 || lVar.O()) {
            if ((i4 & 2) != 0 && (lVar instanceof x)) {
                l.j((x) lVar);
                if (i5 == 2) {
                    l.o(lVar, 2).G0();
                }
            }
            if ((i4 & 128) != 0 && (lVar instanceof w) && i5 != 2) {
                l.p(lVar).B();
            }
            if ((i4 & 256) != 0 && (lVar instanceof e)) {
                if (i5 == 1) {
                    k0 k0VarP = l.p(lVar);
                    k0VarP.X(k0VarP.N + 1);
                } else if (i5 == 2) {
                    l.p(lVar).X(r0.N - 1);
                }
                if (i5 != 2) {
                    k0 k0VarP2 = l.p(lVar);
                    if (k0VarP2.N != 0 && !k0VarP2.n() && !k0VarP2.o() && !k0VarP2.M) {
                        c1.w wVar = (c1.w) l.r(k0VarP2);
                        d1 d1Var = wVar.Q.f567e;
                        d1Var.getClass();
                        if (k0VarP2.N > 0) {
                            ((x.e) d1Var.f334e).b(k0VarP2);
                            k0VarP2.M = true;
                        }
                        wVar.C(null);
                    }
                }
            }
            if ((i4 & 4) != 0 && (lVar instanceof n)) {
                l.i((n) lVar);
            }
            if ((i4 & 8) != 0 && (lVar instanceof z1)) {
                l.p(lVar).f420s = true;
            }
            if ((i4 & 64) != 0 && (lVar instanceof e)) {
                l.p((e) lVar).G.f469p.getClass();
            }
            if ((i4 & 2048) != 0 && (lVar instanceof e)) {
                h0.k kVar = ((e) lVar).f340r;
                y0.a.b("applyFocusProperties called on wrong node");
                c.i(kVar);
                throw null;
            }
            if ((i4 & 4096) == 0 || !(lVar instanceof e)) {
                return;
            }
            e eVar = (e) lVar;
            l0.e eVar2 = ((l0.h) ((c1.w) l.q(eVar)).getFocusOwner()).f1893d;
            if (eVar2.f1887d.a(eVar)) {
                eVar2.a();
            }
        }
    }

    public static final void c(h0.l lVar) {
        if (!lVar.f1367q) {
            y0.a.b("autoInvalidateUpdatedNode called on unattached node");
        }
        a(lVar, -1, 0);
    }

    public static final int d(h0.k kVar) {
        int i4 = kVar instanceof AppendedSemanticsElement ? 9 : 1;
        if (kVar instanceof m.g) {
            i4 |= 32;
        }
        return kVar instanceof c1.e1 ? 524288 | i4 : i4;
    }

    public static final int e(h0.l lVar) {
        if (lVar instanceof k) {
            int iE = 0;
            for (h0.l lVar2 = null; lVar2 != null; lVar2 = lVar2.f1359i) {
                iE |= e(lVar2);
            }
            return iE;
        }
        int i4 = lVar.f1356f;
        if (i4 != 0) {
            return i4;
        }
        Class<?> cls = lVar.getClass();
        i.a0 a0Var = f448a;
        int iD = a0Var.d(cls);
        if (iD >= 0) {
            return a0Var.f1461c[iD];
        }
        int i5 = lVar instanceof x ? 3 : 1;
        if (lVar instanceof n) {
            i5 |= 4;
        }
        if (lVar instanceof z1) {
            i5 |= 8;
        }
        if (lVar instanceof v1) {
            i5 |= 16;
        }
        if (lVar instanceof a1.c) {
            i5 |= 32;
        }
        if (lVar instanceof e) {
            i5 |= 64;
        }
        if (lVar instanceof w) {
            i5 |= 128;
        }
        if (lVar instanceof e) {
            i5 |= 256;
        }
        if (lVar instanceof l0.m) {
            i5 |= 1024;
        }
        if (lVar instanceof e) {
            i5 |= 2048;
        }
        if (lVar instanceof e) {
            i5 |= 4096;
        }
        if (lVar instanceof u0.c) {
            i5 |= 8192;
        }
        if (lVar instanceof x0.a) {
            i5 |= 16384;
        }
        if (lVar instanceof l0.m) {
            i5 |= 32768;
        }
        if (lVar instanceof e2) {
            i5 |= 262144;
        }
        int i6 = lVar instanceof c1.e1 ? 524288 | i5 : i5;
        a0Var.h(i6, cls);
        return i6;
    }

    public static final boolean f(int i4) {
        return (i4 & 128) != 0;
    }
}
