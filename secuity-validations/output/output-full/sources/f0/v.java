package f0;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public abstract class v {

    /* renamed from: a, reason: collision with root package name */
    public static final Object f1223a = new Object();

    public static final void a(int i4, int i5) {
        if (i4 < 0 || i4 >= i5) {
            throw new IndexOutOfBoundsException("index (" + i4 + ") is out of bound of [0, " + i5 + ')');
        }
    }

    public static final boolean b(b0 b0Var, int i4, z.b bVar, boolean z4) {
        boolean z5;
        synchronized (f1223a) {
            try {
                int i5 = b0Var.f1145d;
                if (i5 == i4) {
                    b0Var.f1144c = bVar;
                    z5 = true;
                    if (z4) {
                        b0Var.f1146e++;
                    }
                    b0Var.f1145d = i5 + 1;
                } else {
                    z5 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z5;
    }

    public static final int c(long[] jArr, long j4) {
        int length = jArr.length - 1;
        int i4 = 0;
        while (i4 <= length) {
            int i5 = (i4 + length) >>> 1;
            long j5 = jArr[i5];
            if (j4 > j5) {
                i4 = i5 + 1;
            } else {
                if (j4 >= j5) {
                    return i5;
                }
                length = i5 - 1;
            }
        }
        return -(i4 + 1);
    }

    public static final b0 d(u uVar) {
        b0 b0Var = uVar.f1222d;
        p3.g.c(b0Var, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.<get-readable>>");
        return (b0) p.t(b0Var, uVar);
    }

    public static final int e(u uVar) {
        b0 b0Var = uVar.f1222d;
        p3.g.c(b0Var, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
        return ((b0) p.i(b0Var)).f1146e;
    }

    public static h f(h hVar) {
        if (hVar instanceof g0) {
            g0 g0Var = (g0) hVar;
            if (g0Var.f1175t == d0.k.b()) {
                g0Var.f1173r = null;
                return hVar;
            }
        }
        if (hVar instanceof h0) {
            h0 h0Var = (h0) hVar;
            if (h0Var.f1184i == d0.k.b()) {
                h0Var.f1183h = null;
                return hVar;
            }
        }
        h hVarH = p.h(hVar, null, false);
        hVarH.j();
        return hVarH;
    }

    public static final boolean g(u uVar, o3.c cVar) {
        int i4;
        z.b bVar;
        Object objH;
        h hVarK;
        boolean zB;
        do {
            synchronized (f1223a) {
                b0 b0Var = uVar.f1222d;
                p3.g.c(b0Var, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
                b0 b0Var2 = (b0) p.i(b0Var);
                i4 = b0Var2.f1145d;
                bVar = b0Var2.f1144c;
            }
            p3.g.b(bVar);
            z.e eVarE = bVar.e();
            objH = cVar.h(eVarE);
            z.b bVarC = eVarE.c();
            if (p3.g.a(bVarC, bVar)) {
                break;
            }
            b0 b0Var3 = uVar.f1222d;
            p3.g.c(b0Var3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            synchronized (p.f1209c) {
                hVarK = p.k();
                zB = b((b0) p.w(b0Var3, uVar, hVarK), i4, bVarC, true);
            }
            p.n(hVarK, uVar);
        } while (!zB);
        return ((Boolean) objH).booleanValue();
    }

    public static Object h(o3.c cVar, o3.a aVar) {
        h g0Var;
        if (cVar == null) {
            return aVar.a();
        }
        h hVar = (h) p.f1208b.o();
        if (hVar instanceof g0) {
            g0 g0Var2 = (g0) hVar;
            if (g0Var2.f1175t == d0.k.b()) {
                o3.c cVar2 = g0Var2.f1173r;
                o3.c cVar3 = g0Var2.f1174s;
                try {
                    ((g0) hVar).f1173r = p.l(cVar, cVar2, true);
                    ((g0) hVar).f1174s = cVar3;
                    return aVar.a();
                } finally {
                    g0Var2.f1173r = cVar2;
                    g0Var2.f1174s = cVar3;
                }
            }
        }
        if (hVar == null || (hVar instanceof d)) {
            g0Var = new g0(hVar instanceof d ? (d) hVar : null, cVar, null, true, false);
        } else {
            if (cVar == null) {
                return aVar.a();
            }
            g0Var = hVar.u(cVar);
        }
        try {
            h hVarJ = g0Var.j();
            try {
                Object objA = aVar.a();
                h.q(hVarJ);
                g0Var.c();
                return objA;
            } catch (Throwable th) {
                h.q(hVarJ);
                throw th;
            }
        } catch (Throwable th2) {
            g0Var.c();
            throw th2;
        }
    }

    public static void i(h hVar, h hVar2, o3.c cVar) {
        if (hVar != hVar2) {
            hVar2.getClass();
            h.q(hVar);
            hVar2.c();
        } else if (hVar instanceof g0) {
            ((g0) hVar).f1173r = cVar;
        } else if (hVar instanceof h0) {
            ((h0) hVar).f1183h = cVar;
        } else {
            throw new IllegalStateException(("Non-transparent snapshot was reused: " + hVar).toString());
        }
    }

    public static final void j() {
        throw new UnsupportedOperationException();
    }
}
