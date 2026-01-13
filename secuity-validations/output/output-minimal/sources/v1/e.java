package v1;

import android.graphics.Typeface;
import n1.f2;
import o0.k;
import p0.x0;
import q1.h;
import q1.p;
import q1.q;
import u1.i;
import u3.r;
import v3.n;
import x1.r;
import y1.u;
import y1.w;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class e {
    public static final f2 a(i iVar, f2 f2Var, r rVar, y1.d dVar, boolean z4) {
        long jG = u.g(f2Var.k());
        w.a aVar = w.f6153b;
        if (w.g(jG, aVar.b())) {
            iVar.setTextSize(dVar.x0(f2Var.k()));
        } else if (w.g(jG, aVar.a())) {
            iVar.setTextSize(iVar.getTextSize() * u.h(f2Var.k()));
        }
        if (d(f2Var)) {
            h hVarI = f2Var.i();
            q1.r rVarN = f2Var.n();
            if (rVarN == null) {
                rVarN = q1.r.f4314n.c();
            }
            p pVarL = f2Var.l();
            p pVarC = p.c(pVarL != null ? pVarL.i() : p.f4304b.b());
            q qVarM = f2Var.m();
            iVar.setTypeface((Typeface) rVar.m(hVarI, rVarN, pVarC, q.b(qVarM != null ? qVarM.h() : q.f4308b.a())));
        }
        if (f2Var.p() != null && !n.a(f2Var.p(), t1.e.f4892o.a())) {
            a.f5586a.b(iVar, f2Var.p());
        }
        if (f2Var.j() != null && !n.a(f2Var.j(), "")) {
            iVar.setFontFeatureSettings(f2Var.j());
        }
        if (f2Var.u() != null && !n.a(f2Var.u(), x1.p.f6075c.a())) {
            iVar.setTextScaleX(iVar.getTextScaleX() * f2Var.u().b());
            iVar.setTextSkewX(iVar.getTextSkewX() + f2Var.u().c());
        }
        iVar.h(f2Var.g());
        iVar.f(f2Var.f(), k.f3837b.a(), f2Var.c());
        iVar.j(f2Var.r());
        iVar.k(f2Var.s());
        iVar.i(f2Var.h());
        if (w.g(u.g(f2Var.o()), aVar.b()) && u.h(f2Var.o()) != 0.0f) {
            float textSize = iVar.getTextSize() * iVar.getTextScaleX();
            float fX0 = dVar.x0(f2Var.o());
            if (textSize != 0.0f) {
                iVar.setLetterSpacing(fX0 / textSize);
            }
        } else if (w.g(u.g(f2Var.o()), aVar.a())) {
            iVar.setLetterSpacing(u.h(f2Var.o()));
        }
        return c(f2Var.o(), z4, f2Var.d(), f2Var.e());
    }

    public static final float b(float f5) {
        if (f5 == 0.0f) {
            return Float.MIN_VALUE;
        }
        return f5;
    }

    private static final f2 c(long j5, boolean z4, long j6, x1.a aVar) {
        long jE = j6;
        boolean z5 = false;
        boolean z6 = z4 && w.g(u.g(j5), w.f6153b.b()) && u.h(j5) != 0.0f;
        x0.a aVar2 = x0.f4075b;
        boolean z7 = (x0.l(jE, aVar2.e()) || x0.l(jE, aVar2.d())) ? false : true;
        if (aVar != null) {
            if (!x1.a.e(aVar.h(), x1.a.f5989b.a())) {
                z5 = true;
            }
        }
        if (!z6 && !z7 && !z5) {
            return null;
        }
        long jA = z6 ? j5 : u.f6149b.a();
        if (!z7) {
            jE = aVar2.e();
        }
        return new f2(0L, 0L, null, null, null, null, null, jA, z5 ? aVar : null, null, null, jE, null, null, null, null, 63103, null);
    }

    public static final boolean d(f2 f2Var) {
        return (f2Var.i() == null && f2Var.l() == null && f2Var.n() == null) ? false : true;
    }

    public static final void e(i iVar, x1.r rVar) {
        if (rVar == null) {
            rVar = x1.r.f6083c.a();
        }
        iVar.setFlags(rVar.c() ? iVar.getFlags() | 128 : iVar.getFlags() & (-129));
        int iB = rVar.b();
        r.b.a aVar = r.b.f6088b;
        if (r.b.g(iB, aVar.b())) {
            iVar.setFlags(iVar.getFlags() | 64);
            iVar.setHinting(0);
        } else if (r.b.g(iB, aVar.a())) {
            iVar.getFlags();
            iVar.setHinting(1);
        } else if (!r.b.g(iB, aVar.c())) {
            iVar.getFlags();
        } else {
            iVar.getFlags();
            iVar.setHinting(0);
        }
    }
}
