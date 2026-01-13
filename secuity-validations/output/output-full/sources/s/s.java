package s;

import android.view.View;
import c1.p0;
import c1.s0;
import java.util.WeakHashMap;
import v.i0;
import v.o1;
import v.p1;
import v.r1;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public abstract class s {

    /* renamed from: a, reason: collision with root package name */
    public static final float f2812a = 16;

    public static final void a(h0.m mVar, o3.e eVar, o3.e eVar2, o3.e eVar3, o3.e eVar4, int i4, long j4, long j5, m.s sVar, v.q qVar, int i5) {
        o3.e eVar5;
        o3.e eVar6;
        o3.e eVar7;
        o3.e eVar8;
        long j6;
        long j7;
        m.t tVar;
        m.s sVar2;
        int i6;
        h0.m mVar2;
        o3.e eVar9;
        o3.e eVar10;
        o3.e eVar11;
        m.s sVar3;
        long j8;
        long j9;
        int i7;
        o3.e eVar12;
        d0.f fVar = b3.c.f584a;
        qVar.U(-1219521777);
        if (((i5 | 38497712) & 306783379) == 306783378 && qVar.y()) {
            qVar.P();
            mVar2 = mVar;
            eVar9 = eVar;
            eVar10 = eVar2;
            eVar12 = eVar3;
            eVar11 = eVar4;
            i7 = i4;
            j8 = j4;
            j9 = j5;
            sVar3 = sVar;
        } else {
            qVar.Q(-127, null, 0, null);
            if ((i5 & 1) == 0 || qVar.w()) {
                eVar5 = g.f2758a;
                eVar6 = g.f2759b;
                eVar7 = g.f2760c;
                eVar8 = g.f2761d;
                o1 o1Var = d.f2734a;
                j6 = ((b) qVar.h(o1Var)).f2683n;
                qVar.T(-1680936624);
                b bVar = (b) qVar.h(o1Var);
                long j10 = bVar.f2670a;
                long j11 = bVar.f2686q;
                if (n0.l.c(j6, j10)) {
                    j11 = bVar.f2671b;
                } else if (n0.l.c(j6, bVar.f2675f)) {
                    j11 = bVar.f2676g;
                } else if (n0.l.c(j6, bVar.f2679j)) {
                    j11 = bVar.f2680k;
                } else if (n0.l.c(j6, bVar.f2683n)) {
                    j11 = bVar.f2684o;
                } else if (n0.l.c(j6, bVar.f2692w)) {
                    j11 = bVar.f2693x;
                } else if (n0.l.c(j6, bVar.f2672c)) {
                    j11 = bVar.f2673d;
                } else if (n0.l.c(j6, bVar.f2677h)) {
                    j11 = bVar.f2678i;
                } else if (n0.l.c(j6, bVar.f2681l)) {
                    j11 = bVar.f2682m;
                } else if (n0.l.c(j6, bVar.f2694y)) {
                    j11 = bVar.f2695z;
                } else if (n0.l.c(j6, bVar.f2690u)) {
                    j11 = bVar.f2691v;
                } else if (!n0.l.c(j6, bVar.f2685p)) {
                    if (n0.l.c(j6, bVar.f2687r)) {
                        j11 = bVar.f2688s;
                    } else if (!n0.l.c(j6, bVar.D) && !n0.l.c(j6, bVar.F) && !n0.l.c(j6, bVar.G) && !n0.l.c(j6, bVar.H) && !n0.l.c(j6, bVar.I) && !n0.l.c(j6, bVar.J)) {
                        j11 = n0.l.f2270f;
                    }
                }
                j7 = j11 != 16 ? j11 : ((n0.l) qVar.h(h.f2762a)).f2272a;
                qVar.n(false);
                WeakHashMap weakHashMap = m.t.f2107u;
                View view = (View) qVar.h(s0.f823e);
                WeakHashMap weakHashMap2 = m.t.f2107u;
                synchronized (weakHashMap2) {
                    try {
                        Object tVar2 = weakHashMap2.get(view);
                        if (tVar2 == null) {
                            tVar2 = new m.t(view);
                            weakHashMap2.put(view, tVar2);
                        }
                        tVar = (m.t) tVar2;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                boolean zF = qVar.f(tVar) | qVar.f(view);
                Object objJ = qVar.J();
                if (zF || objJ == v.k.f3242a) {
                    objJ = new p0(6, tVar, view);
                    qVar.b0(objJ);
                }
                v.y.c(tVar, (o3.c) objJ, qVar);
                sVar2 = tVar.f2114g;
                i6 = 2;
            } else {
                qVar.P();
                eVar5 = eVar;
                eVar6 = eVar2;
                eVar7 = eVar3;
                eVar8 = eVar4;
                i6 = i4;
                j6 = j4;
                j7 = j5;
                sVar2 = sVar;
            }
            qVar.o();
            boolean zD = qVar.d(sVar2);
            Object objJ2 = qVar.J();
            if (zD || objJ2 == v.k.f3242a) {
                objJ2 = new t.b(sVar2);
                qVar.b0(objJ2);
            }
            t.b bVar2 = (t.b) objJ2;
            boolean zD2 = qVar.d(bVar2) | qVar.d(sVar2);
            Object objJ3 = qVar.J();
            if (zD2 || objJ3 == v.k.f3242a) {
                objJ3 = new p0(8, bVar2, sVar2);
                qVar.b0(objJ3);
            }
            a1.d dVar = m.w.f2130a;
            mVar2 = mVar;
            h0.m mVarC = mVar2.c(new h0.h(new m.v((o3.c) objJ3)));
            d0.f fVarD = d0.k.d(-1979205334, new o(i6, eVar5, eVar7, eVar8, bVar2, eVar6), qVar);
            i0 i0Var = z.f2837a;
            n0.u uVar = n0.v.f2279a;
            float f4 = 0;
            o3.e eVar13 = eVar5;
            o1 o1Var2 = z.f2837a;
            o3.e eVar14 = eVar6;
            float f5 = ((w1.f) qVar.h(o1Var2)).f3634d + f4;
            v.y.b(new p1[]{h.f2762a.a(new n0.l(j7)), o1Var2.a(new w1.f(f5))}, d0.k.d(-70914509, new y(mVarC, uVar, j6, f5, f4, fVarD), qVar), qVar, 56);
            eVar9 = eVar13;
            eVar10 = eVar14;
            eVar11 = eVar8;
            sVar3 = sVar2;
            j8 = j6;
            j9 = j7;
            i7 = i6;
            eVar12 = eVar7;
        }
        r1 r1VarQ = qVar.q();
        if (r1VarQ != null) {
            r1VarQ.f3339d = new p(mVar2, eVar9, eVar10, eVar12, eVar11, i7, j8, j9, sVar3, i5);
        }
    }

    public static final void b(int i4, o3.e eVar, o3.e eVar2, o3.e eVar3, m.s sVar, o3.e eVar4, v.q qVar, int i5) {
        int i6;
        m.s sVar2;
        o3.e eVar5;
        d0.f fVar = b3.c.f584a;
        qVar.U(-975511942);
        if ((i5 & 6) == 0) {
            i6 = (qVar.c(i4) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i5 & 48) == 0) {
            i6 |= qVar.f(eVar) ? 32 : 16;
        }
        if ((i5 & 384) == 0) {
            i6 |= qVar.f(fVar) ? 256 : 128;
        }
        if ((i5 & 3072) == 0) {
            i6 |= qVar.f(eVar2) ? 2048 : 1024;
        }
        if ((i5 & 24576) == 0) {
            i6 |= qVar.f(eVar3) ? 16384 : 8192;
        }
        if ((196608 & i5) == 0) {
            sVar2 = sVar;
            i6 |= qVar.d(sVar2) ? 131072 : 65536;
        } else {
            sVar2 = sVar;
        }
        if ((1572864 & i5) == 0) {
            eVar5 = eVar4;
            i6 |= qVar.f(eVar5) ? 1048576 : 524288;
        } else {
            eVar5 = eVar4;
        }
        if ((i6 & 599187) == 599186 && qVar.y()) {
            qVar.P();
        } else {
            boolean z4 = ((i6 & 14) == 4) | ((i6 & 7168) == 2048) | ((i6 & 112) == 32) | ((458752 & i6) == 131072) | ((57344 & i6) == 16384) | ((3670016 & i6) == 1048576) | ((i6 & 896) == 256);
            Object objJ = qVar.J();
            if (z4 || objJ == v.k.f3242a) {
                o oVar = new o(eVar, eVar2, eVar3, i4, sVar2, eVar5);
                qVar.b0(oVar);
                objJ = oVar;
            }
            z0.i0.a(null, (o3.e) objJ, qVar, 0);
        }
        r1 r1VarQ = qVar.q();
        if (r1VarQ != null) {
            r1VarQ.f3339d = new r(i4, eVar, eVar2, eVar3, sVar, eVar4, i5);
        }
    }
}
