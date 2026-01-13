package v1;

import android.graphics.Typeface;
import android.text.Spannable;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.LeadingMarginSpan;
import android.text.style.MetricAffectingSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.ScaleXSpan;
import i3.l;
import i3.x;
import j3.k;
import java.util.ArrayList;
import java.util.List;
import n1.d;
import n1.f2;
import n1.o2;
import p0.o0;
import p0.t1;
import p0.u1;
import p0.z0;
import p1.m;
import p1.n;
import p1.o;
import q1.h;
import q1.p;
import r0.g;
import u3.r;
import x1.g;
import x1.j;
import x1.q;
import y1.u;
import y1.v;
import y1.w;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class d {
    public static final void A(Spannable spannable, j jVar, int i5, int i6) {
        if (jVar != null) {
            j.a aVar = j.f6057b;
            x(spannable, new n(jVar.d(aVar.c()), jVar.d(aVar.a())), i5, i6);
        }
    }

    public static final void B(Spannable spannable, q qVar, float f5, y1.d dVar) {
        if (qVar != null) {
            if ((u.e(qVar.b(), v.e(0)) && u.e(qVar.c(), v.e(0))) || u.f(qVar.b()) == 0 || u.f(qVar.c()) == 0) {
                return;
            }
            long jG = u.g(qVar.b());
            w.a aVar = w.f6153b;
            float fH = 0.0f;
            float fX0 = w.g(jG, aVar.b()) ? dVar.x0(qVar.b()) : w.g(jG, aVar.a()) ? u.h(qVar.b()) * f5 : 0.0f;
            long jG2 = u.g(qVar.c());
            if (w.g(jG2, aVar.b())) {
                fH = dVar.x0(qVar.c());
            } else if (w.g(jG2, aVar.a())) {
                fH = u.h(qVar.c()) * f5;
            }
            x(spannable, new LeadingMarginSpan.Standard((int) Math.ceil(fX0), (int) Math.ceil(fH)), 0, spannable.length());
        }
    }

    private static final MetricAffectingSpan b(long j5, y1.d dVar) {
        long jG = u.g(j5);
        w.a aVar = w.f6153b;
        if (w.g(jG, aVar.b())) {
            return new p1.f(dVar.x0(j5));
        }
        if (w.g(jG, aVar.a())) {
            return new p1.e(u.h(j5));
        }
        return null;
    }

    public static final void c(f2 f2Var, List list, u3.q qVar) {
        if (list.size() <= 1) {
            if (list.isEmpty()) {
                return;
            }
            qVar.e(g(f2Var, (f2) ((d.c) list.get(0)).g()), Integer.valueOf(((d.c) list.get(0)).h()), Integer.valueOf(((d.c) list.get(0)).f()));
            return;
        }
        int size = list.size();
        int i5 = size * 2;
        int[] iArr = new int[i5];
        int size2 = list.size();
        for (int i6 = 0; i6 < size2; i6++) {
            d.c cVar = (d.c) list.get(i6);
            iArr[i6] = cVar.h();
            iArr[i6 + size] = cVar.f();
        }
        k.u(iArr);
        int iY = k.y(iArr);
        for (int i7 = 0; i7 < i5; i7++) {
            int i8 = iArr[i7];
            if (i8 != iY) {
                int size3 = list.size();
                f2 f2VarG = f2Var;
                for (int i9 = 0; i9 < size3; i9++) {
                    d.c cVar2 = (d.c) list.get(i9);
                    if (cVar2.h() != cVar2.f() && n1.f.h(iY, i8, cVar2.h(), cVar2.f())) {
                        f2VarG = g(f2VarG, (f2) cVar2.g());
                    }
                }
                if (f2VarG != null) {
                    qVar.e(f2VarG, Integer.valueOf(iY), Integer.valueOf(i8));
                }
                iY = i8;
            }
        }
    }

    private static final boolean d(f2 f2Var) {
        long jG = u.g(f2Var.o());
        w.a aVar = w.f6153b;
        return w.g(jG, aVar.b()) || w.g(u.g(f2Var.o()), aVar.a());
    }

    private static final boolean e(o2 o2Var) {
        return e.d(o2Var.M()) || o2Var.n() != null;
    }

    private static final boolean f(y1.d dVar) {
        return ((double) dVar.J()) > 1.05d;
    }

    private static final f2 g(f2 f2Var, f2 f2Var2) {
        return f2Var == null ? f2Var2 : f2Var.x(f2Var2);
    }

    private static final float h(long j5, float f5, y1.d dVar) {
        float fH;
        long jG = u.g(j5);
        w.a aVar = w.f6153b;
        if (w.g(jG, aVar.b())) {
            if (!f(dVar)) {
                return dVar.x0(j5);
            }
            fH = u.h(j5) / u.h(dVar.F0(f5));
        } else {
            if (!w.g(jG, aVar.a())) {
                return Float.NaN;
            }
            fH = u.h(j5);
        }
        return fH * f5;
    }

    public static final void i(Spannable spannable, long j5, int i5, int i6) {
        if (j5 != 16) {
            x(spannable, new BackgroundColorSpan(z0.i(j5)), i5, i6);
        }
    }

    private static final void j(Spannable spannable, x1.a aVar, int i5, int i6) {
        if (aVar != null) {
            x(spannable, new p1.a(aVar.h()), i5, i6);
        }
    }

    private static final void k(Spannable spannable, o0 o0Var, float f5, int i5, int i6) {
        if (o0Var != null) {
            if (!(o0Var instanceof t1)) {
                throw new l();
            }
            x(spannable, new w1.d((t1) o0Var, f5), i5, i6);
        }
    }

    public static final void l(Spannable spannable, List list, float f5, y1.d dVar, q qVar) {
        if (qVar != null) {
            long jG = u.g(qVar.b());
            w.a aVar = w.f6153b;
            if (w.g(jG, aVar.b())) {
                dVar.x0(qVar.b());
            } else if (w.g(jG, aVar.a())) {
                u.h(qVar.b());
            }
        }
        int size = list.size();
        for (int i5 = 0; i5 < size; i5++) {
            ((d.c) list.get(i5)).g();
        }
    }

    public static final void m(Spannable spannable, long j5, int i5, int i6) {
        if (j5 != 16) {
            x(spannable, new ForegroundColorSpan(z0.i(j5)), i5, i6);
        }
    }

    private static final void n(Spannable spannable, g gVar, int i5, int i6) {
        if (gVar != null) {
            x(spannable, new w1.a(gVar), i5, i6);
        }
    }

    private static final void o(final Spannable spannable, o2 o2Var, List list, final r rVar) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i5 = 0; i5 < size; i5++) {
            d.c cVar = (d.c) list.get(i5);
            if ((cVar.g() instanceof f2) && (e.d((f2) cVar.g()) || ((f2) cVar.g()).m() != null)) {
                v3.n.c(cVar, "null cannot be cast to non-null type androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.SpanStyle>");
                arrayList.add(cVar);
            }
        }
        c(e(o2Var) ? new f2(0L, 0L, o2Var.o(), o2Var.m(), o2Var.n(), o2Var.j(), null, 0L, null, null, null, 0L, null, null, null, null, 65475, null) : null, arrayList, new u3.q() { // from class: v1.c
            @Override // u3.q
            public final Object e(Object obj, Object obj2, Object obj3) {
                return d.p(spannable, rVar, (f2) obj, ((Integer) obj2).intValue(), ((Integer) obj3).intValue());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final x p(Spannable spannable, r rVar, f2 f2Var, int i5, int i6) {
        h hVarI = f2Var.i();
        q1.r rVarN = f2Var.n();
        if (rVarN == null) {
            rVarN = q1.r.f4314n.c();
        }
        p pVarL = f2Var.l();
        p pVarC = p.c(pVarL != null ? pVarL.i() : p.f4304b.b());
        q1.q qVarM = f2Var.m();
        spannable.setSpan(new o((Typeface) rVar.m(hVarI, rVarN, pVarC, q1.q.b(qVarM != null ? qVarM.h() : q1.q.f4308b.a()))), i5, i6, 33);
        return x.f2830a;
    }

    private static final void q(Spannable spannable, String str, int i5, int i6) {
        if (str != null) {
            x(spannable, new p1.b(str), i5, i6);
        }
    }

    public static final void r(Spannable spannable, long j5, y1.d dVar, int i5, int i6) {
        long jG = u.g(j5);
        w.a aVar = w.f6153b;
        if (w.g(jG, aVar.b())) {
            x(spannable, new AbsoluteSizeSpan(x3.a.b(dVar.x0(j5)), false), i5, i6);
        } else if (w.g(jG, aVar.a())) {
            x(spannable, new RelativeSizeSpan(u.h(j5)), i5, i6);
        }
    }

    private static final void s(Spannable spannable, x1.p pVar, int i5, int i6) {
        if (pVar != null) {
            x(spannable, new ScaleXSpan(pVar.b()), i5, i6);
            x(spannable, new m(pVar.c()), i5, i6);
        }
    }

    public static final void t(Spannable spannable, long j5, float f5, y1.d dVar, x1.g gVar) {
        float fH = h(j5, f5, dVar);
        if (Float.isNaN(fH)) {
            return;
        }
        x(spannable, new p1.h(fH, 0, (spannable.length() == 0 || b4.e.f0(spannable) == '\n') ? spannable.length() + 1 : spannable.length(), g.d.h(gVar.d()), g.d.i(gVar.d()), gVar.b(), g.c.f(gVar.c(), g.c.f6034b.b())), 0, spannable.length());
    }

    public static final void u(Spannable spannable, long j5, float f5, y1.d dVar) {
        float fH = h(j5, f5, dVar);
        if (Float.isNaN(fH)) {
            return;
        }
        x(spannable, new p1.g(fH), 0, spannable.length());
    }

    public static final void v(Spannable spannable, t1.e eVar, int i5, int i6) {
        if (eVar != null) {
            x(spannable, a.f5586a.a(eVar), i5, i6);
        }
    }

    private static final void w(Spannable spannable, u1 u1Var, int i5, int i6) {
        if (u1Var != null) {
            x(spannable, new p1.l(z0.i(u1Var.c()), Float.intBitsToFloat((int) (u1Var.d() >> 32)), Float.intBitsToFloat((int) (u1Var.d() & 4294967295L)), e.b(u1Var.b())), i5, i6);
        }
    }

    public static final void x(Spannable spannable, Object obj, int i5, int i6) {
        spannable.setSpan(obj, i5, i6, 33);
    }

    private static final void y(Spannable spannable, f2 f2Var, int i5, int i6, y1.d dVar) {
        j(spannable, f2Var.e(), i5, i6);
        m(spannable, f2Var.g(), i5, i6);
        k(spannable, f2Var.f(), f2Var.c(), i5, i6);
        A(spannable, f2Var.s(), i5, i6);
        r(spannable, f2Var.k(), dVar, i5, i6);
        q(spannable, f2Var.j(), i5, i6);
        s(spannable, f2Var.u(), i5, i6);
        v(spannable, f2Var.p(), i5, i6);
        i(spannable, f2Var.d(), i5, i6);
        w(spannable, f2Var.r(), i5, i6);
        n(spannable, f2Var.h(), i5, i6);
    }

    public static final void z(Spannable spannable, o2 o2Var, List list, y1.d dVar, r rVar) {
        MetricAffectingSpan metricAffectingSpanB;
        o(spannable, o2Var, list, rVar);
        int size = list.size();
        boolean z4 = false;
        for (int i5 = 0; i5 < size; i5++) {
            d.c cVar = (d.c) list.get(i5);
            if (cVar.g() instanceof f2) {
                int iH = cVar.h();
                int iF = cVar.f();
                if (iH >= 0 && iH < spannable.length() && iF > iH && iF <= spannable.length()) {
                    y(spannable, (f2) cVar.g(), iH, iF, dVar);
                    if (d((f2) cVar.g())) {
                        z4 = true;
                    }
                }
            }
        }
        if (z4) {
            int size2 = list.size();
            for (int i6 = 0; i6 < size2; i6++) {
                d.c cVar2 = (d.c) list.get(i6);
                d.a aVar = (d.a) cVar2.g();
                if (aVar instanceof f2) {
                    int iH2 = cVar2.h();
                    int iF2 = cVar2.f();
                    if (iH2 >= 0 && iH2 < spannable.length() && iF2 > iH2 && iF2 <= spannable.length() && (metricAffectingSpanB = b(((f2) aVar).o(), dVar)) != null) {
                        x(spannable, metricAffectingSpanB, iH2, iF2);
                    }
                }
            }
        }
    }
}
