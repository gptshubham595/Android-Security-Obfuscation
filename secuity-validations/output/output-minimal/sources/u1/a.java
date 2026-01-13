package u1;

import android.graphics.Typeface;
import android.os.Build;
import android.text.SpannableString;
import android.text.style.ScaleXSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import java.util.List;
import n1.d;
import n1.f2;
import n1.i;
import n1.q2;
import n1.r2;
import q1.h;
import x1.j;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class a {
    private static final void a(SpannableString spannableString, f2 f2Var, int i5, int i6, y1.d dVar, h.b bVar) {
        v1.d.m(spannableString, f2Var.g(), i5, i6);
        v1.d.r(spannableString, f2Var.k(), dVar, i5, i6);
        if (f2Var.n() != null || f2Var.l() != null) {
            q1.r rVarN = f2Var.n();
            if (rVarN == null) {
                rVarN = q1.r.f4314n.c();
            }
            q1.p pVarL = f2Var.l();
            spannableString.setSpan(new StyleSpan(q1.d.c(rVarN, pVarL != null ? pVarL.i() : q1.p.f4304b.b())), i5, i6, 33);
        }
        if (f2Var.i() != null) {
            if (f2Var.i() instanceof q1.u) {
                spannableString.setSpan(new TypefaceSpan(((q1.u) f2Var.i()).c()), i5, i6, 33);
            } else if (Build.VERSION.SDK_INT >= 28) {
                q1.h hVarI = f2Var.i();
                q1.q qVarM = f2Var.m();
                Object value = h.b.a(bVar, hVarI, null, 0, qVarM != null ? qVarM.h() : q1.q.f4308b.a(), 6, null).getValue();
                v3.n.c(value, "null cannot be cast to non-null type android.graphics.Typeface");
                spannableString.setSpan(k.f5119a.a((Typeface) value), i5, i6, 33);
            }
        }
        if (f2Var.s() != null) {
            x1.j jVarS = f2Var.s();
            j.a aVar = x1.j.f6057b;
            if (jVarS.d(aVar.c())) {
                spannableString.setSpan(new UnderlineSpan(), i5, i6, 33);
            }
            if (f2Var.s().d(aVar.a())) {
                spannableString.setSpan(new StrikethroughSpan(), i5, i6, 33);
            }
        }
        if (f2Var.u() != null) {
            spannableString.setSpan(new ScaleXSpan(f2Var.u().b()), i5, i6, 33);
        }
        v1.d.v(spannableString, f2Var.p(), i5, i6);
        v1.d.i(spannableString, f2Var.d(), i5, i6);
    }

    public static final SpannableString b(n1.d dVar, y1.d dVar2, h.b bVar, u uVar) {
        SpannableString spannableString = new SpannableString(dVar.i());
        List listH = dVar.h();
        if (listH != null) {
            int size = listH.size();
            for (int i5 = 0; i5 < size; i5++) {
                d.c cVar = (d.c) listH.get(i5);
                a(spannableString, f2.b((f2) cVar.a(), 0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 65503, null), cVar.b(), cVar.c(), dVar2, bVar);
            }
        }
        List listJ = dVar.j(0, dVar.length());
        int size2 = listJ.size();
        for (int i6 = 0; i6 < size2; i6++) {
            d.c cVar2 = (d.c) listJ.get(i6);
            spannableString.setSpan(v1.f.a((q2) cVar2.a()), cVar2.b(), cVar2.c(), 33);
        }
        List listK = dVar.k(0, dVar.length());
        int size3 = listK.size();
        for (int i7 = 0; i7 < size3; i7++) {
            d.c cVar3 = (d.c) listK.get(i7);
            spannableString.setSpan(uVar.c((r2) cVar3.a()), cVar3.b(), cVar3.c(), 33);
        }
        List listD = dVar.d(0, dVar.length());
        int size4 = listD.size();
        for (int i8 = 0; i8 < size4; i8++) {
            d.c cVar4 = (d.c) listD.get(i8);
            if (cVar4.h() != cVar4.f()) {
                n1.i iVar = (n1.i) cVar4.g();
                if (iVar instanceof i.b) {
                    ((i.b) iVar).a();
                    spannableString.setSpan(uVar.b(c(cVar4)), cVar4.h(), cVar4.f(), 33);
                } else {
                    spannableString.setSpan(uVar.a(cVar4), cVar4.h(), cVar4.f(), 33);
                }
            }
        }
        return spannableString;
    }

    private static final d.c c(d.c cVar) {
        Object objG = cVar.g();
        v3.n.c(objG, "null cannot be cast to non-null type androidx.compose.ui.text.LinkAnnotation.Url");
        return new d.c((i.b) objG, cVar.h(), cVar.f());
    }
}
