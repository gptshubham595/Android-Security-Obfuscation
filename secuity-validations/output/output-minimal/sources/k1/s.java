package k1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class s {
    /* JADX WARN: Removed duplicated region for block: B:36:0x0075 A[LOOP:0: B:5:0x0016->B:36:0x0075, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007a A[EDGE_INSN: B:44:0x007a->B:37:0x007a BREAK  A[LOOP:0: B:5:0x0016->B:36:0x0075], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final k1.r a(d1.g0 r10, boolean r11) {
        /*
            d1.y0 r0 = r10.r0()
            r1 = 8
            int r1 = d1.c1.a(r1)
            int r2 = d1.y0.c(r0)
            r2 = r2 & r1
            r3 = 0
            if (r2 == 0) goto L7a
            i0.k$c r0 = r0.k()
        L16:
            if (r0 == 0) goto L7a
            int r2 = r0.X0()
            r2 = r2 & r1
            if (r2 == 0) goto L6e
            r2 = r0
            r4 = r3
        L21:
            if (r2 == 0) goto L6e
            boolean r5 = r2 instanceof d1.u1
            if (r5 == 0) goto L29
            r3 = r2
            goto L7a
        L29:
            int r5 = r2.X0()
            r5 = r5 & r1
            if (r5 == 0) goto L69
            boolean r5 = r2 instanceof d1.l
            if (r5 == 0) goto L69
            r5 = r2
            d1.l r5 = (d1.l) r5
            i0.k$c r5 = r5.x1()
            r6 = 0
            r7 = r6
        L3d:
            r8 = 1
            if (r5 == 0) goto L66
            int r9 = r5.X0()
            r9 = r9 & r1
            if (r9 == 0) goto L61
            int r7 = r7 + 1
            if (r7 != r8) goto L4d
            r2 = r5
            goto L61
        L4d:
            if (r4 != 0) goto L58
            x.c r4 = new x.c
            r8 = 16
            i0.k$c[] r8 = new i0.k.c[r8]
            r4.<init>(r8, r6)
        L58:
            if (r2 == 0) goto L5e
            r4.b(r2)
            r2 = r3
        L5e:
            r4.b(r5)
        L61:
            i0.k$c r5 = r5.T0()
            goto L3d
        L66:
            if (r7 != r8) goto L69
            goto L21
        L69:
            i0.k$c r2 = d1.k.b(r4)
            goto L21
        L6e:
            int r2 = r0.S0()
            r2 = r2 & r1
            if (r2 == 0) goto L7a
            i0.k$c r0 = r0.T0()
            goto L16
        L7a:
            v3.n.b(r3)
            d1.u1 r3 = (d1.u1) r3
            i0.k$c r0 = r3.X()
            k1.k r1 = r10.c()
            if (r1 != 0) goto L8e
            k1.k r1 = new k1.k
            r1.<init>()
        L8e:
            k1.r r2 = new k1.r
            r2.<init>(r0, r11, r10, r1)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: k1.s.a(d1.g0, boolean):k1.r");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int e(r rVar) {
        return rVar.q() + 2000000000;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final f f(r rVar) {
        return (f) l.a(rVar.y(), w.f3158a.A());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int g(r rVar) {
        return rVar.q() + 1000000000;
    }
}
