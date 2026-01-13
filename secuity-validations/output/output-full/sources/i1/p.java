package i1;

import android.graphics.Rect;
import android.graphics.Region;
import android.os.Trace;
import b1.k0;
import b1.k1;
import java.util.List;
import z0.i0;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public abstract class p {

    /* renamed from: a, reason: collision with root package name */
    public static final m0.c f1684a = new m0.c(0.0f, 0.0f, 10.0f, 10.0f);

    /* JADX WARN: Removed duplicated region for block: B:35:0x0060 A[LOOP:0: B:4:0x000b->B:35:0x0060, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0063 A[EDGE_INSN: B:43:0x0063->B:36:0x0063 BREAK  A[LOOP:0: B:4:0x000b->B:35:0x0060], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final i1.m a(b1.k0 r8, boolean r9) {
        /*
            b1.g1 r0 = r8.F
            h0.l r0 = r0.f381f
            int r1 = r0.f1357g
            r1 = r1 & 8
            r2 = 0
            if (r1 == 0) goto L63
        Lb:
            if (r0 == 0) goto L63
            int r1 = r0.f1356f
            r1 = r1 & 8
            if (r1 == 0) goto L5a
            r1 = r0
            r3 = r2
        L15:
            if (r1 == 0) goto L5a
            boolean r4 = r1 instanceof b1.z1
            if (r4 == 0) goto L1d
            r2 = r1
            goto L63
        L1d:
            int r4 = r1.f1356f
            r4 = r4 & 8
            if (r4 == 0) goto L55
            boolean r4 = r1 instanceof b1.k
            if (r4 == 0) goto L55
            r4 = r1
            b1.k r4 = (b1.k) r4
            r4 = 0
            r5 = 0
        L2c:
            r6 = 1
            if (r5 == 0) goto L52
            int r7 = r5.f1356f
            r7 = r7 & 8
            if (r7 == 0) goto L4f
            int r4 = r4 + 1
            if (r4 != r6) goto L3b
            r1 = r5
            goto L4f
        L3b:
            if (r3 != 0) goto L46
            x.e r3 = new x.e
            r6 = 16
            h0.l[] r6 = new h0.l[r6]
            r3.<init>(r6)
        L46:
            if (r1 == 0) goto L4c
            r3.b(r1)
            r1 = r2
        L4c:
            r3.b(r5)
        L4f:
            h0.l r5 = r5.f1359i
            goto L2c
        L52:
            if (r4 != r6) goto L55
            goto L15
        L55:
            h0.l r1 = b1.l.e(r3)
            goto L15
        L5a:
            int r1 = r0.f1357g
            r1 = r1 & 8
            if (r1 == 0) goto L63
            h0.l r0 = r0.f1359i
            goto Lb
        L63:
            p3.g.b(r2)
            b1.z1 r2 = (b1.z1) r2
            h0.l r2 = (h0.l) r2
            h0.l r0 = r2.f1354d
            i1.i r1 = r8.t()
            if (r1 != 0) goto L77
            i1.i r1 = new i1.i
            r1.<init>()
        L77:
            i1.m r2 = new i1.m
            r2.<init>(r0, r9, r8, r1)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: i1.p.a(b1.k0, boolean):i1.m");
    }

    public static final i.v b(o oVar) {
        Trace.beginSection("getAllUncoveredSemanticsNodesToIntObjectMap");
        try {
            m mVarA = oVar.a();
            k0 k0Var = mVarA.f1673c;
            if (k0Var.G() && k0Var.F()) {
                i.v vVar = new i.v(48);
                a1.d dVar = new a1.d(8);
                w1.h hVarU = o1.b.u(mVarA.g());
                ((Region) dVar.f37e).set(hVarU.f3635a, hVarU.f3636b, hVarU.f3637c, hVarU.f3638d);
                c(dVar, mVarA, vVar, mVarA, new a1.d(8));
                return vVar;
            }
            i.v vVar2 = i.m.f1551a;
            p3.g.c(vVar2, "null cannot be cast to non-null type androidx.collection.IntObjectMap<V of androidx.collection.IntObjectMapKt.emptyIntObjectMap>");
            return vVar2;
        } finally {
            Trace.endSection();
        }
    }

    public static final void c(a1.d dVar, m mVar, i.v vVar, m mVar2, a1.d dVar2) {
        m0.c cVarO0;
        k0 k0Var;
        int i4 = mVar.f1677g;
        Region region = (Region) dVar2.f37e;
        k0 k0Var2 = mVar2.f1673c;
        int i5 = mVar2.f1677g;
        boolean z4 = (k0Var2.G() && k0Var2.F()) ? false : true;
        Region region2 = (Region) dVar.f37e;
        if (!region2.isEmpty() || i5 == i4) {
            if (!z4 || mVar2.f1675e) {
                b1.j jVarF = mVar2.f();
                if (jVarF == null) {
                    cVarO0 = k0Var2.F.f378c.O0();
                } else {
                    h0.l lVar = ((h0.l) jVarF).f1354d;
                    Object objG = mVar2.f1674d.f1665d.g(h.f1640b);
                    if (objG == null) {
                        objG = null;
                    }
                    boolean z5 = objG != null;
                    if (!lVar.f1354d.f1367q) {
                        cVarO0 = m0.c.f2136e;
                    } else if (z5) {
                        cVarO0 = b1.l.o(lVar, 8).O0();
                    } else {
                        k1 k1VarO = b1.l.o(lVar, 8);
                        cVarO0 = i0.g(k1VarO).B(k1VarO, true);
                    }
                }
                w1.h hVarU = o1.b.u(cVarO0);
                region.set(hVarU.f3635a, hVarU.f3636b, hVarU.f3637c, hVarU.f3638d);
                if (i5 == i4) {
                    i5 = -1;
                }
                if (!region.op(region2, Region.Op.INTERSECT)) {
                    if (mVar2.f1675e) {
                        m mVarL = mVar2.l();
                        vVar.g(i5, new n(mVar2, o1.b.u((mVarL == null || (k0Var = mVarL.f1673c) == null || !k0Var.G()) ? f1684a : mVarL.g())));
                        return;
                    } else {
                        if (i5 == -1) {
                            Rect bounds = region.getBounds();
                            vVar.g(i5, new n(mVar2, new w1.h(bounds.left, bounds.top, bounds.right, bounds.bottom)));
                            return;
                        }
                        return;
                    }
                }
                Rect bounds2 = region.getBounds();
                vVar.g(i5, new n(mVar2, new w1.h(bounds2.left, bounds2.top, bounds2.right, bounds2.bottom)));
                List listI = mVar2.i((4 & 1) != 0 ? !mVar2.f1672b : false, (4 & 2) == 0);
                for (int size = listI.size() - 1; -1 < size; size--) {
                    if (!((m) listI.get(size)).k().f1665d.c(r.f1726x)) {
                        c(dVar, mVar, vVar, (m) listI.get(size), dVar2);
                    }
                }
                if (f(mVar2)) {
                    region2.op(hVarU.f3635a, hVarU.f3636b, hVarU.f3637c, hVarU.f3638d, Region.Op.DIFFERENCE);
                }
            }
        }
    }

    public static final Object d(i iVar, u uVar) {
        Object objG = iVar.f1665d.g(uVar);
        if (objG == null) {
            return null;
        }
        return objG;
    }

    public static final boolean e(m mVar) {
        k1 k1VarD = mVar.d();
        i iVar = mVar.f1674d;
        if (k1VarD != null ? k1VarD.A0() : false) {
            return true;
        }
        u uVar = r.f1703a;
        if (iVar.f1665d.c(r.f1718p)) {
            return true;
        }
        return iVar.f1665d.c(r.f1717o);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean f(i1.m r14) {
        /*
            boolean r0 = e(r14)
            r1 = 0
            if (r0 != 0) goto L5b
            i1.i r14 = r14.f1674d
            boolean r0 = r14.f1667f
            if (r0 != 0) goto L59
            i.f0 r14 = r14.f1665d
            java.lang.Object[] r0 = r14.f1500b
            java.lang.Object[] r2 = r14.f1501c
            long[] r14 = r14.f1499a
            int r3 = r14.length
            int r3 = r3 + (-2)
            if (r3 < 0) goto L5b
            r4 = r1
        L1b:
            r5 = r14[r4]
            long r7 = ~r5
            r9 = 7
            long r7 = r7 << r9
            long r7 = r7 & r5
            r9 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r7 = r7 & r9
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 == 0) goto L54
            int r7 = r4 - r3
            int r7 = ~r7
            int r7 = r7 >>> 31
            r8 = 8
            int r7 = 8 - r7
            r9 = r1
        L35:
            if (r9 >= r7) goto L52
            r10 = 255(0xff, double:1.26E-321)
            long r10 = r10 & r5
            r12 = 128(0x80, double:6.3E-322)
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 >= 0) goto L4e
            int r10 = r4 << 3
            int r10 = r10 + r9
            r11 = r0[r10]
            r10 = r2[r10]
            i1.u r11 = (i1.u) r11
            boolean r10 = r11.f1734c
            if (r10 == 0) goto L4e
            goto L59
        L4e:
            long r5 = r5 >> r8
            int r9 = r9 + 1
            goto L35
        L52:
            if (r7 != r8) goto L5b
        L54:
            if (r4 == r3) goto L5b
            int r4 = r4 + 1
            goto L1b
        L59:
            r14 = 1
            return r14
        L5b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: i1.p.f(i1.m):boolean");
    }
}
