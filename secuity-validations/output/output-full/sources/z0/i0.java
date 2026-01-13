package z0;

import b1.i1;
import b1.k1;
import b1.s0;
import v.f2;
import v.m1;
import v.r1;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public abstract class i0 {

    /* renamed from: a, reason: collision with root package name */
    public static final x1.c f3872a = new x1.c(2);

    public static final void a(h0.m mVar, o3.e eVar, v.q qVar, int i4) {
        qVar.U(-1298353104);
        int i5 = i4 | 6 | (qVar.f(eVar) ? 32 : 16);
        if (qVar.M(i5 & 1, (i5 & 19) != 18)) {
            Object objJ = qVar.J();
            if (objJ == v.k.f3242a) {
                objJ = new l0();
                qVar.b0(objJ);
            }
            h0.j jVar = h0.j.f1353a;
            b((l0) objJ, jVar, eVar, qVar, (i5 << 3) & 1008);
            mVar = jVar;
        } else {
            qVar.P();
        }
        r1 r1VarQ = qVar.q();
        if (r1VarQ != null) {
            r1VarQ.f3339d = new i1(mVar, eVar, i4, 4);
        }
    }

    public static final void b(l0 l0Var, h0.m mVar, o3.e eVar, v.q qVar, int i4) {
        int i5;
        qVar.U(-511989831);
        if ((i4 & 6) == 0) {
            i5 = (qVar.f(l0Var) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= qVar.d(mVar) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i5 |= qVar.f(eVar) ? 256 : 128;
        }
        if (qVar.M(i5 & 1, (i5 & 147) != 146)) {
            int iHashCode = Long.hashCode(qVar.T);
            qVar.R(206, v.s.f3347e);
            if (qVar.S) {
                f2.y(qVar.I);
            }
            Object objB = qVar.B();
            v.n nVar = objB instanceof v.n ? (v.n) objB : null;
            if (nVar == null) {
                v.n nVar2 = new v.n(new v.o(qVar, qVar.T, qVar.f3313q, qVar.C, qVar.f3304h.f3406u));
                qVar.c0(nVar2);
                nVar = nVar2;
            }
            v.o oVar = nVar.f3270d;
            oVar.f3279f.setValue(qVar.j());
            qVar.n(false);
            qVar.T(439770924);
            h0.m mVarZ = a.a.z(qVar, mVar);
            qVar.p();
            m1 m1VarJ = qVar.j();
            qVar.Q(125, null, 2, null);
            qVar.f3314r = true;
            if (qVar.S) {
                qVar.i(b1.b0.f327e);
            } else {
                qVar.e0();
            }
            v.y.n(l0Var, l0Var.f3891b, qVar);
            v.y.n(oVar, l0Var.f3892c, qVar);
            v.y.n(eVar, l0Var.f3893d, qVar);
            b1.i.f394a.getClass();
            v.y.n(m1VarJ, b1.h.f389d, qVar);
            v.y.n(mVarZ, b1.h.f388c, qVar);
            b1.g gVar = b1.h.f391f;
            if (qVar.S || !p3.g.a(qVar.J(), Integer.valueOf(iHashCode))) {
                qVar.b0(Integer.valueOf(iHashCode));
                qVar.b(Integer.valueOf(iHashCode), gVar);
            }
            qVar.n(true);
            if (qVar.y()) {
                qVar.T(-1259216055);
                qVar.n(false);
            } else {
                qVar.T(-1259274676);
                boolean zF = qVar.f(l0Var);
                Object objJ = qVar.J();
                if (zF || objJ == v.k.f3242a) {
                    objJ = new b1.i0(10, l0Var);
                    qVar.b0(objJ);
                }
                w.l0 l0Var2 = qVar.M.f3569b.f3566a;
                l0Var2.F(w.a0.f3567c);
                o1.b.x(l0Var2, 0, (o3.a) objJ);
                qVar.n(false);
            }
        } else {
            qVar.P();
        }
        r1 r1VarQ = qVar.q();
        if (r1VarQ != null) {
            r1VarQ.f3339d = new s.j(l0Var, mVar, eVar, i4);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final float c(z0.c0 r6, boolean r7, z0.j[] r8, float r9) {
        /*
            int r0 = r8.length
            r1 = 2143289344(0x7fc00000, float:NaN)
            r2 = 0
            r3 = r2
        L5:
            if (r3 >= r0) goto L20
            r4 = r8[r3]
            float r4 = r6.b(r4)
            boolean r5 = java.lang.Float.isNaN(r1)
            if (r5 != 0) goto L1c
            int r5 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r5 <= 0) goto L19
            r5 = 1
            goto L1a
        L19:
            r5 = r2
        L1a:
            if (r7 != r5) goto L1d
        L1c:
            r1 = r4
        L1d:
            int r3 = r3 + 1
            goto L5
        L20:
            boolean r6 = java.lang.Float.isNaN(r1)
            if (r6 == 0) goto L27
            return r9
        L27:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: z0.i0.c(z0.c0, boolean, z0.j[], float):float");
    }

    public static final m0.c d(m mVar) {
        m mVarQ = mVar.q();
        return mVarQ != null ? mVarQ.B(mVar, true) : new m0.c(0.0f, 0.0f, (int) (mVar.x() >> 32), (int) (mVar.x() & 4294967295L));
    }

    public static final m0.c e(k1 k1Var) {
        m mVarG = g(k1Var);
        float fX = (int) (mVarG.x() >> 32);
        float fX2 = (int) (mVarG.x() & 4294967295L);
        m0.c cVarB = mVarG.B(k1Var, true);
        float f4 = cVarB.f2137a;
        if (f4 < 0.0f) {
            f4 = 0.0f;
        }
        if (f4 > fX) {
            f4 = fX;
        }
        float f5 = cVarB.f2138b;
        if (f5 < 0.0f) {
            f5 = 0.0f;
        }
        if (f5 > fX2) {
            f5 = fX2;
        }
        float f6 = cVarB.f2139c;
        if (f6 < 0.0f) {
            f6 = 0.0f;
        }
        if (f6 <= fX) {
            fX = f6;
        }
        float f7 = cVarB.f2140d;
        float f8 = f7 >= 0.0f ? f7 : 0.0f;
        if (f8 <= fX2) {
            fX2 = f8;
        }
        if (f4 == fX || f5 == fX2) {
            return m0.c.f2136e;
        }
        long jK = mVarG.k((Float.floatToRawIntBits(f4) << 32) | (Float.floatToRawIntBits(f5) & 4294967295L));
        long jK2 = mVarG.k((Float.floatToRawIntBits(f5) & 4294967295L) | (Float.floatToRawIntBits(fX) << 32));
        long jK3 = mVarG.k((Float.floatToRawIntBits(fX) << 32) | (Float.floatToRawIntBits(fX2) & 4294967295L));
        long jK4 = mVarG.k((Float.floatToRawIntBits(fX2) & 4294967295L) | (Float.floatToRawIntBits(f4) << 32));
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jK >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jK2 >> 32));
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (jK4 >> 32));
        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (jK3 >> 32));
        float fMin = Math.min(fIntBitsToFloat, Math.min(fIntBitsToFloat2, Math.min(fIntBitsToFloat3, fIntBitsToFloat4)));
        float fMax = Math.max(fIntBitsToFloat, Math.max(fIntBitsToFloat2, Math.max(fIntBitsToFloat3, fIntBitsToFloat4)));
        float fIntBitsToFloat5 = Float.intBitsToFloat((int) (jK & 4294967295L));
        float fIntBitsToFloat6 = Float.intBitsToFloat((int) (jK2 & 4294967295L));
        float fIntBitsToFloat7 = Float.intBitsToFloat((int) (jK4 & 4294967295L));
        float fIntBitsToFloat8 = Float.intBitsToFloat((int) (jK3 & 4294967295L));
        return new m0.c(fMin, Math.min(fIntBitsToFloat5, Math.min(fIntBitsToFloat6, Math.min(fIntBitsToFloat7, fIntBitsToFloat8))), fMax, Math.max(fIntBitsToFloat5, Math.max(fIntBitsToFloat6, Math.max(fIntBitsToFloat7, fIntBitsToFloat8))));
    }

    public static final boolean f(long j4, long j5) {
        return j4 == j5;
    }

    public static final m g(m mVar) {
        m mVar2;
        m mVarQ = mVar.q();
        while (true) {
            m mVar3 = mVarQ;
            mVar2 = mVar;
            mVar = mVar3;
            if (mVar == null) {
                break;
            }
            mVarQ = mVar.q();
        }
        k1 k1Var = mVar2 instanceof k1 ? (k1) mVar2 : null;
        if (k1Var == null) {
            return mVar2;
        }
        k1 k1Var2 = k1Var.f430s;
        while (true) {
            k1 k1Var3 = k1Var2;
            k1 k1Var4 = k1Var;
            k1Var = k1Var3;
            if (k1Var == null) {
                return k1Var4;
            }
            k1Var2 = k1Var.f430s;
        }
    }

    public static final s0 h(s0 s0Var) {
        b1.k0 k0Var = s0Var.f507q.f428q;
        while (true) {
            b1.k0 k0VarR = k0Var.r();
            b1.k0 k0Var2 = null;
            if ((k0VarR != null ? k0VarR.f411j : null) == null) {
                s0 s0VarQ0 = k0Var.F.f379d.q0();
                p3.g.b(s0VarQ0);
                return s0VarQ0;
            }
            b1.k0 k0VarR2 = k0Var.r();
            if (k0VarR2 != null) {
                k0Var2 = k0VarR2.f411j;
            }
            p3.g.b(k0Var2);
            b1.k0 k0VarR3 = k0Var.r();
            p3.g.b(k0VarR3);
            k0Var = k0VarR3.f411j;
            p3.g.b(k0Var);
        }
    }
}
