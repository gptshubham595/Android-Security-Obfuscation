package b1;

import android.graphics.Paint;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class s extends k1 {
    public static final f0.a0 R;
    public final b2 P;
    public r Q;

    static {
        f0.a0 a0VarE = n0.v.e();
        long j4 = n0.l.f2267c;
        Paint paint = (Paint) a0VarE.f1141b;
        paint.setColor(n0.v.n(j4));
        paint.setStrokeWidth(1.0f);
        a0VarE.d(1);
        R = a0VarE;
    }

    public s(k0 k0Var) {
        super(k0Var);
        b2 b2Var = new b2();
        b2Var.f1357g = 0;
        this.P = b2Var;
        b2Var.f1361k = this;
        this.Q = k0Var.f411j != null ? new r(this) : null;
    }

    @Override // b1.k1
    public final void I0(n0.j jVar, q0.b bVar) {
        k0 k0Var = this.f428q;
        r1 r1VarR = l.r(k0Var);
        x.e eVarU = k0Var.u();
        Object[] objArr = eVarU.f3741d;
        int i4 = eVarU.f3743f;
        for (int i5 = 0; i5 < i4; i5++) {
            k0 k0Var2 = (k0) objArr[i5];
            if (k0Var2.G()) {
                k0Var2.i(jVar, bVar);
            }
        }
        if (((c1.w) r1VarR).getShowLayoutBounds()) {
            long j4 = this.f3855f;
            jVar.j(0.5f, 0.5f, ((int) (j4 >> 32)) - 0.5f, ((int) (j4 & 4294967295L)) - 0.5f, R);
        }
    }

    @Override // z0.d0
    public final void O(long j4, float f4, o3.c cVar) {
        J0(j4, f4, cVar);
        if (this.f502l) {
            return;
        }
        this.f428q.G.f469p.V();
    }

    @Override // b1.r0
    public final int S(z0.h hVar) {
        r rVar = this.Q;
        if (rVar != null) {
            return rVar.S(hVar);
        }
        a1 a1Var = this.f428q.G.f469p;
        l0 l0Var = a1Var.f323w;
        if (a1Var.f309i.f457d == e0.f342d) {
            l0Var.f443d = true;
            if (l0Var.f441b) {
                a1Var.f321u = true;
                a1Var.f322v = true;
            }
        } else {
            l0Var.f444e = true;
        }
        a1Var.E().f503m = true;
        a1Var.h();
        a1Var.E().f503m = false;
        Integer num = (Integer) l0Var.f446g.get(hVar);
        if (num != null) {
            return num.intValue();
        }
        return Integer.MIN_VALUE;
    }

    @Override // z0.y
    public final z0.d0 c(long j4) {
        Q(j4);
        k0 k0Var = this.f428q;
        x.e eVarV = k0Var.v();
        Object[] objArr = eVarV.f3741d;
        int i4 = eVarV.f3743f;
        for (int i5 = 0; i5 < i4; i5++) {
            ((k0) objArr[i5]).G.f469p.f315o = g0.f374f;
        }
        M0(k0Var.f425x.a(this, k0Var.G.f469p.R(), j4));
        E0();
        return this;
    }

    @Override // b1.k1
    public final void n0() {
        if (this.Q == null) {
            this.Q = new r(this);
        }
    }

    @Override // b1.k1
    public final s0 q0() {
        return this.Q;
    }

    @Override // b1.k1
    public final h0.l s0() {
        return this.P;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0051  */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13, types: [h0.l] */
    /* JADX WARN: Type inference failed for: r5v14, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9, types: [h0.l] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11, types: [x.e] */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r6v24 */
    /* JADX WARN: Type inference failed for: r6v25 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8, types: [x.e] */
    /* JADX WARN: Type inference failed for: r6v9 */
    @Override // b1.k1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void y0(b1.h1 r19, long r20, b1.q r22, int r23, boolean r24) {
        /*
            Method dump skipped, instructions count: 326
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: b1.s.y0(b1.h1, long, b1.q, int, boolean):void");
    }
}
